// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ww4 implements GLSurfaceView.Renderer {
    public final boolean D;
    public final byte E;
    public boolean F;
    public float G;
    public int a;
    public int b;
    public xr5 c;
    public float l;
    public final Context q;
    public Bitmap r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public int x;
    public int y;
    public float d = 0.0f;
    public float e = 0.0f;
    public volatile float f = 0.0f;
    public volatile float g = 0.0f;
    public volatile float h = 1.0f;
    public float i = 0.0f;
    public volatile float j = 0.0f;
    public float k = 0.0f;
    public final float[] m = new float[16];
    public final float[] n = new float[16];
    public final float[] o = new float[16];
    public final float[] p = new float[16];
    public int z = cyb.Ek;
    public int A = cyb.Fk;
    public final int B = cyb.Ok;
    public final int C = cyb.Pk;

    /* JADX WARN: Multi-variable type inference failed */
    public ww4(Context context, int i, int i2) {
        this.l = 0.0f;
        this.q = context;
        this.D = i;
        this.E = i2;
        if (i2 == 2) {
            this.l = 1.0f;
        }
        b();
    }

    public static int a(int i, String str) {
        int[] iArr = new int[1];
        int glCreateShader = GLES20.glCreateShader(i);
        if (glCreateShader == 0) {
            return 0;
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        throw new RuntimeException("Could not compile program: " + GLES20.glGetShaderInfoLog(glCreateShader) + " " + str);
    }

    public final void b() {
        int i = cyb.b5;
        boolean z = false;
        this.w = hp2.h(cyb.v0(null, i, false)) < 0.5d;
        this.x = hp2.f(this.l, cyb.v0(null, this.z, false), cyb.v0(null, this.B, false));
        this.y = hp2.f(this.l, cyb.v0(null, this.A, false), cyb.v0(null, this.C, false));
        if (this.D && hp2.h(cyb.v0(null, i, false)) < 0.5d) {
            z = true;
        }
        this.F = z;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        GLES20.glClear(16640);
        GLES20.glEnable(2929);
        Matrix.setLookAtM(this.o, 0, 0.0f, this.E == 4 ? 40.0f : 0.0f, 100.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.setIdentityM(this.p, 0);
        Matrix.translateM(this.p, 0, 0.0f, this.e, 0.0f);
        Matrix.rotateM(this.p, 0, (-this.i) - this.j, 1.0f, 0.0f, 0.0f);
        Matrix.rotateM(this.p, 0, (-this.d) - this.f, 0.0f, 1.0f, 0.0f);
        Matrix.multiplyMM(this.m, 0, this.o, 0, this.p, 0);
        float[] fArr = this.m;
        Matrix.multiplyMM(fArr, 0, this.n, 0, fArr, 0);
        xr5 xr5Var = this.c;
        if (xr5Var != null) {
            xr5Var.b = (float) Math.toRadians(this.d + this.f);
            this.c.c = (float) Math.toRadians(this.i + this.j);
            this.c.d = (float) Math.toRadians(this.g);
            this.c.e = this.h;
            xr5 xr5Var2 = this.c;
            xr5Var2.getClass();
            xr5Var2.J = this.w;
            xr5Var2.E = this.x;
            xr5Var2.F = this.y;
            float[] fArr2 = this.m;
            float[] fArr3 = this.p;
            int i = this.a;
            int i2 = this.b;
            float f = this.s;
            float f2 = this.u;
            float f3 = this.t;
            float f4 = this.v;
            float f5 = this.k;
            float f6 = this.l;
            float f7 = this.G;
            if (xr5Var2.a != null) {
                float min = Math.min(1.0f, (Math.max(0.0f, Math.min(f7, 0.1f)) / 0.22f) + xr5Var2.z);
                xr5Var2.z = min;
                mo3 mo3Var = xr5Var2.a;
                mo3Var.B = xr5Var2.e;
                mo3Var.C = (byte) 0;
                mo3Var.c(i, i2, xr5Var2.b, xr5Var2.c, xr5Var2.d, f7, min * xr5Var2.A, f5, false);
                return;
            }
            if (xr5Var2.Z != null) {
                GLES20.glBindTexture(3553, xr5Var2.o);
                GLUtils.texImage2D(3553, 0, xr5Var2.Z, 0);
                xr5Var2.Z = null;
            }
            GLES20.glUniform1i(xr5Var2.l, 0);
            GLES20.glUniform1f(xr5Var2.s, xr5Var2.x);
            GLES20.glUniform1f(xr5Var2.t, xr5Var2.z);
            GLES20.glUniform1f(xr5Var2.v, f5);
            GLES20.glUniform1f(xr5Var2.w, f6);
            GLES20.glUniformMatrix4fv(xr5Var2.g, 1, false, fArr2, 0);
            GLES20.glUniformMatrix4fv(xr5Var2.h, 1, false, fArr3, 0);
            GLES20.glUniform1f(xr5Var2.K, xr5Var2.B);
            GLES20.glUniform1f(xr5Var2.L, xr5Var2.C);
            GLES20.glUniform1f(xr5Var2.M, xr5Var2.D);
            GLES20.glUniform1f(xr5Var2.P, xr5Var2.G);
            GLES20.glUniform3f(xr5Var2.N, Color.red(xr5Var2.E) / 255.0f, Color.green(xr5Var2.E) / 255.0f, Color.blue(xr5Var2.E) / 255.0f);
            GLES20.glUniform3f(xr5Var2.O, Color.red(xr5Var2.F) / 255.0f, Color.green(xr5Var2.F) / 255.0f, Color.blue(xr5Var2.F) / 255.0f);
            GLES20.glUniform3f(xr5Var2.Q, Color.red(xr5Var2.H) / 255.0f, Color.green(xr5Var2.H) / 255.0f, Color.blue(xr5Var2.H) / 255.0f);
            GLES20.glUniform3f(xr5Var2.R, Color.red(xr5Var2.I) / 255.0f, Color.green(xr5Var2.I) / 255.0f, Color.blue(xr5Var2.I) / 255.0f);
            GLES20.glUniform2f(xr5Var2.S, i, i2);
            GLES20.glUniform4f(xr5Var2.T, f, f2, f3, f4);
            GLES20.glUniform1i(xr5Var2.W, xr5Var2.J ? 1 : 0);
            float f8 = xr5Var2.d0 + f7;
            xr5Var2.d0 = f8;
            GLES20.glUniform1f(xr5Var2.X, f8);
            for (int i3 = 0; i3 < xr5Var2.a0; i3++) {
                int i4 = i3 * 3;
                GLES20.glBindBuffer(34962, xr5Var2.c0[i4]);
                GLES20.glVertexAttribPointer(xr5Var2.q, 2, 5126, false, 0, 0);
                GLES20.glBindBuffer(34962, xr5Var2.c0[i4 + 1]);
                GLES20.glVertexAttribPointer(xr5Var2.r, 3, 5126, false, 0, 0);
                GLES20.glBindBuffer(34962, xr5Var2.c0[i4 + 2]);
                GLES20.glVertexAttribPointer(xr5Var2.p, 3, 5126, false, 0, 0);
                GLES20.glUniform1i(xr5Var2.U, i3);
                GLES20.glUniform1i(xr5Var2.V, xr5Var2.b0);
                GLES20.glDrawArrays(4, 0, xr5Var2.y[i3] / 3);
            }
            float f9 = xr5Var2.z;
            if (f9 < 1.0f) {
                float f10 = f9 + 0.07272727f;
                xr5Var2.z = f10;
                if (f10 > 1.0f) {
                    xr5Var2.z = 1.0f;
                }
            }
            float f11 = xr5Var2.x + 5.0E-4f;
            xr5Var2.x = f11;
            if (f11 > 1.0f) {
                xr5Var2.x = f11 - 1.0f;
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.a = i;
        this.b = i2;
        GLES20.glViewport(0, 0, i, i2);
        Matrix.perspectiveM(this.n, 0, this.E == 4 ? 12.0f : 53.13f, i / i2, 1.0f, 200.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        xr5 xr5Var = this.c;
        if (xr5Var != null) {
            mo3 mo3Var = xr5Var.a;
            if (mo3Var != null) {
                mo3Var.b();
                xr5Var.a = null;
            } else {
                GLES20.glDeleteProgram(xr5Var.f);
            }
        }
        xr5 xr5Var2 = new xr5(this.q, this.E);
        this.c = xr5Var2;
        Bitmap bitmap = this.r;
        if (bitmap != null && xr5Var2.a == null) {
            xr5Var2.Z = bitmap;
        }
        if (this.F) {
            xr5Var2.B = 1.0f;
            xr5Var2.C = 0.2f;
        }
    }
}
