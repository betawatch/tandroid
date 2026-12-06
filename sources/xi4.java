// default package

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Looper;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi4 b;

    public /* synthetic */ xi4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bj4 bj4Var;
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                zi4Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 1:
                if (zi4Var.f) {
                    zi4Var.a();
                    if (zi4Var.y) {
                        zi4Var.x.updateTexImage();
                        zi4Var.x.getTransformMatrix(zi4Var.E);
                        zi4Var.d();
                        zi4Var.y = false;
                        cj4 cj4Var = zi4Var.K;
                        cj4Var.P0 = zi4Var.E;
                        cj4Var.W0 = false;
                        zi4Var.G = true;
                    }
                    if (zi4Var.a0) {
                        if (!zi4Var.h || ((bj4Var = zi4Var.K.f1) != null && !bj4Var.D())) {
                            if (zi4Var.c0 == null || zi4Var.G) {
                                GLES20.glViewport(0, 0, zi4Var.V, zi4Var.W);
                                zi4Var.K.f();
                                zi4Var.K.d();
                                if (zi4Var.c0 == null) {
                                    zi4Var.K.e();
                                }
                                zi4Var.K.c();
                                zi4Var.U = zi4Var.K.b();
                                zi4Var.d0 = true;
                            }
                            if (zi4Var.d0) {
                                GLES20.glViewport(0, 0, zi4Var.n, zi4Var.r);
                                GLES20.glBindFramebuffer(36160, 0);
                                int g = zi4Var.K.g(!zi4Var.U ? 1 : 0);
                                GLES20.glUseProgram(zi4Var.L);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, g);
                                GLES20.glUniform1i(zi4Var.O, 0);
                                GLES20.glEnableVertexAttribArray(zi4Var.N);
                                int i = zi4Var.N;
                                FloatBuffer floatBuffer = zi4Var.Z;
                                if (floatBuffer == null) {
                                    floatBuffer = zi4Var.K.a1;
                                }
                                GLES20.glVertexAttribPointer(i, 2, 5126, false, 8, (Buffer) floatBuffer);
                                GLES20.glEnableVertexAttribArray(zi4Var.M);
                                GLES20.glVertexAttribPointer(zi4Var.M, 2, 5126, false, 8, (Buffer) zi4Var.K.Z0);
                                GLES20.glDrawArrays(5, 0, 4);
                                zi4Var.b.eglSwapBuffers(zi4Var.c, zi4Var.e);
                                bn0 bn0Var = zi4Var.J;
                                if (bn0Var != null) {
                                    bn0Var.a(g, zi4Var.V, zi4Var.W, null);
                                    break;
                                }
                            }
                        } else {
                            GLES20.glViewport(0, 0, zi4Var.n, zi4Var.r);
                            GLES20.glBindFramebuffer(36160, 0);
                            GLES20.glUseProgram(zi4Var.P);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(36197, zi4Var.F[0]);
                            GLES20.glUniform1i(zi4Var.T, 0);
                            GLES20.glEnableVertexAttribArray(zi4Var.S);
                            int i2 = zi4Var.S;
                            FloatBuffer floatBuffer2 = zi4Var.Z;
                            if (floatBuffer2 == null) {
                                floatBuffer2 = zi4Var.K.a1;
                            }
                            GLES20.glVertexAttribPointer(i2, 2, 5126, false, 8, (Buffer) floatBuffer2);
                            GLES20.glEnableVertexAttribArray(zi4Var.Q);
                            GLES20.glVertexAttribPointer(zi4Var.Q, 2, 5126, false, 8, (Buffer) zi4Var.K.b1);
                            GLES20.glUniformMatrix4fv(zi4Var.R, 1, false, zi4Var.E, 0);
                            GLES20.glDrawArrays(5, 0, 4);
                            zi4Var.b.eglSwapBuffers(zi4Var.c, zi4Var.e);
                            bn0 bn0Var2 = zi4Var.J;
                            if (bn0Var2 != null) {
                                bn0Var2.a(zi4Var.F[0], zi4Var.X, zi4Var.Y, zi4Var.E);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                a1c a1cVar = zi4Var.c0;
                SurfaceTexture surfaceTexture = zi4Var.x;
                hmc hmcVar = (hmc) a1cVar.b;
                if (hmcVar.a != null) {
                    hmcVar.a.x0(new Surface(surfaceTexture));
                    break;
                }
                break;
        }
    }
}
