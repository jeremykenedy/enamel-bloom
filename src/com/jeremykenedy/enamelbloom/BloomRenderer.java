package com.jeremykenedy.enamelbloom;

import static android.opengl.GLES20.*;

import android.content.Context;
import android.opengl.GLSurfaceView;
import java.io.*;
import java.nio.*;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

final class BloomRenderer implements GLSurfaceView.Renderer {
  private final Context context;
  private final BloomOptions options;
  volatile float seconds;
  private int program, timeLocation;
  private FloatBuffer vertices;

  BloomRenderer(Context context, BloomOptions options) {
    this.context = context;
    this.options = options;
  }

  private int shader(int type, String file) {
    try (InputStream stream = context.getAssets().open(file)) {
      ByteArrayOutputStream bytes = new ByteArrayOutputStream();
      byte[] chunk = new byte[4096];
      for (int n; (n = stream.read(chunk)) != -1; ) bytes.write(chunk, 0, n);
      int shader = glCreateShader(type);
      glShaderSource(shader, bytes.toString("UTF-8"));
      glCompileShader(shader);
      int[] status = new int[1];
      glGetShaderiv(shader, GL_COMPILE_STATUS, status, 0);
      if (status[0] == 0) throw new IllegalStateException(file + " " + glGetShaderInfoLog(shader));
      return shader;
    } catch (IOException e) {
      throw new IllegalStateException(file, e);
    }
  }

  private int link(String fragment) {
    int p = glCreateProgram();
    int vs = shader(GL_VERTEX_SHADER, "scene.vert"), fs = shader(GL_FRAGMENT_SHADER, fragment);
    glAttachShader(p, vs);
    glAttachShader(p, fs);
    glBindAttribLocation(p, 0, "path");

    glLinkProgram(p);
    glDeleteShader(vs);
    glDeleteShader(fs);
    int[] status = new int[1];
    glGetProgramiv(p, GL_LINK_STATUS, status, 0);
    if (status[0] == 0) throw new IllegalStateException(glGetProgramInfoLog(p));
    glUseProgram(p);
    glUniform1f(glGetUniformLocation(p, "brightness"), options.brightness);
    glUniform1f(glGetUniformLocation(p, "density"), options.density);
    glUniform1f(glGetUniformLocation(p, "palette"), options.palette);
    return p;
  }

  private ShortBuffer indices;

  private void geometry() {
    int cols = 160, rows = 90;
    vertices =
        ByteBuffer.allocateDirect((cols + 1) * (rows + 1) * 8)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer();
    indices =
        ByteBuffer.allocateDirect(cols * rows * 12).order(ByteOrder.nativeOrder()).asShortBuffer();
    for (int y = 0; y <= rows; y++)
      for (int x = 0; x <= cols; x++) {
        vertices.put(2f * x / cols - 1f).put(2f * y / rows - 1f);
        if (x == cols || y == rows) continue;
        int a = y * (cols + 1) + x, b = a + cols + 1;
        indices.put((short) a).put((short) b).put((short) (a + 1));
        indices.put((short) (a + 1)).put((short) b).put((short) (b + 1));
      }
    indices.position(0);
    vertices.position(0);
  }

  @Override
  public void onSurfaceCreated(GL10 gl, EGLConfig config) {
    program = link("scene.frag");
    geometry();
    glEnableVertexAttribArray(0);

    glUniform1f(glGetUniformLocation(program, "flow"), options.curl ? 1 : 0);
    timeLocation = glGetUniformLocation(program, "t");
    glUniform1f(glGetUniformLocation(program, "gilding"), options.gilding ? 1 : 0);
  }

  @Override
  public void onSurfaceChanged(GL10 gl, int width, int height) {
    glViewport(0, 0, width, height);
    glUniform2f(glGetUniformLocation(program, "resolution"), width, height);
  }

  @Override
  public void onDrawFrame(GL10 gl) {
    glUniform1f(timeLocation, seconds * options.speed);
    glVertexAttribPointer(0, 2, GL_FLOAT, false, 0, vertices);
    glDrawElements(GL_TRIANGLES, indices.limit(), GL_UNSIGNED_SHORT, indices);
  }
}
