// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yn0 {
    public FloatBuffer e;
    public FloatBuffer f;
    public FloatBuffer g;
    public boolean h;
    public int l;
    public int m;
    public ByteBuffer o;
    public Bitmap p;
    public boolean q;
    public tn0 t;
    public int a = 1;
    public int b = 1;
    public boolean c = false;
    public final un0[] d = new un0[2];
    public final float[] i = new float[9];
    public final float[] j = new float[16];
    public final Object k = new Object();
    public final Object n = new Object();
    public final int[] r = new int[3];
    public final int[] s = new int[3];
    public final a00 u = new a00(this, 13);
    public final Matrix v = new Matrix();

    public final void a(int i, int i2, int i3, float[] fArr) {
        char c = fArr != null ? (char) 1 : (char) 0;
        un0 un0Var = this.d[c];
        if (un0Var != null) {
            GLES20.glBindFramebuffer(36160, this.r[0]);
            GLES20.glViewport(0, 0, this.a, this.b);
            GLES20.glClear(TLObject.FLAG_14);
            GLES20.glUseProgram(un0Var.a);
            GLES20.glUniform1i(un0Var.e, 0);
            GLES20.glActiveTexture(33984);
            if (c != 0) {
                GLES20.glBindTexture(36197, i);
            } else {
                GLES20.glBindTexture(3553, i);
            }
            GLES20.glEnableVertexAttribArray(un0Var.c);
            GLES20.glVertexAttribPointer(un0Var.c, 2, 5126, false, 8, (Buffer) this.g);
            GLES20.glEnableVertexAttribArray(un0Var.b);
            GLES20.glVertexAttribPointer(un0Var.b, 2, 5126, false, 8, (Buffer) this.e);
            GLES20.glUniform2f(un0Var.f, this.a, this.b);
            float f = i2;
            float f2 = i3;
            GLES20.glUniform2f(un0Var.g, f, f2);
            GLES20.glUniform1i(un0Var.j, 0);
            GLES20.glUniform1f(un0Var.k, c != 0 ? 1.0f : 0.0f);
            if (c != 0) {
                GLES20.glUniformMatrix4fv(un0Var.l, 1, false, fArr, 0);
            }
            GLES20.glUniform1f(un0Var.m, c == 0 ? 0.0f : 1.0f);
            xta.a(un0Var.h, this.l);
            xta.a(un0Var.i, this.m);
            synchronized (this.k) {
                GLES20.glUniformMatrix4fv(un0Var.d, 1, false, this.j, 0);
            }
            GLES20.glDrawArrays(5, 0, 4);
            if (c != 0) {
                un0Var = this.d[0];
                if (un0Var == null) {
                    return;
                }
                GLES20.glUseProgram(un0Var.a);
                GLES20.glEnableVertexAttribArray(un0Var.c);
                GLES20.glVertexAttribPointer(un0Var.c, 2, 5126, false, 8, (Buffer) this.g);
                GLES20.glEnableVertexAttribArray(un0Var.b);
                GLES20.glVertexAttribPointer(un0Var.b, 2, 5126, false, 8, (Buffer) this.e);
                GLES20.glUniform2f(un0Var.f, this.a, this.b);
                GLES20.glUniform2f(un0Var.g, f, f2);
                GLES20.glUniform1i(un0Var.j, 0);
                xta.a(un0Var.h, this.l);
                xta.a(un0Var.i, this.m);
                GLES20.glUniform1f(un0Var.k, 0.0f);
                synchronized (this.k) {
                    GLES20.glUniformMatrix4fv(un0Var.d, 1, false, this.j, 0);
                }
            }
            GLES20.glBindFramebuffer(36160, this.r[1]);
            GLES20.glUniform1i(un0Var.j, 1);
            GLES20.glUniform1i(un0Var.e, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.s[0]);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glBindFramebuffer(36160, this.r[2]);
            int i4 = this.a;
            int i5 = (this.c ? 1 : 0) << 1;
            GLES20.glViewport(0, 0, i4 + i5, this.b + i5);
            GLES20.glClear(TLObject.FLAG_14);
            GLES20.glEnableVertexAttribArray(un0Var.b);
            GLES20.glVertexAttribPointer(un0Var.b, 2, 5126, false, 8, (Buffer) this.f);
            GLES20.glUniform1i(un0Var.j, 2);
            GLES20.glUniform1i(un0Var.e, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.s[1]);
            tn0 tn0Var = this.t;
            Object obj = tn0Var != null ? tn0Var.h : null;
            if (obj != null) {
                synchronized (obj) {
                    GLES20.glDrawArrays(5, 0, 4);
                }
            } else {
                GLES20.glDrawArrays(5, 0, 4);
            }
            ByteBuffer byteBuffer = this.o;
            if (byteBuffer != null) {
                byteBuffer.rewind();
                int i6 = this.a;
                int i7 = (this.c ? 1 : 0) << 1;
                GLES20.glReadPixels(0, 0, i6 + i7, this.b + i7, 6408, 5121, this.o);
                synchronized (this.n) {
                    this.p.copyPixelsFromBuffer(this.o);
                    this.q = true;
                }
                GLES20.glBindFramebuffer(36160, 0);
            }
            cm.r(this.u);
            cm.f3(this.u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(float f, int i) {
        this.a = (int) Math.round(Math.sqrt(f * 324.0f));
        this.b = (int) Math.round(Math.sqrt(324.0f / f));
        this.c = i;
        if (!this.h) {
            Matrix matrix = new Matrix();
            Matrix matrix2 = this.v;
            matrix.invert(matrix2);
            matrix2.preScale(1.0f, 1.0f);
            matrix2.postScale(1.0f, 1.0f);
            c(matrix2);
        }
        float[] fArr = new float[8];
        fArr[0] = -1.0f;
        fArr[1] = 1.0f;
        fArr[2] = 1.0f;
        fArr[3] = 1.0f;
        fArr[4] = -1.0f;
        fArr[5] = -1.0f;
        fArr[6] = 1.0f;
        fArr[7] = -1.0f;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        this.e = asFloatBuffer;
        asFloatBuffer.put(fArr);
        this.e.position(0);
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 << 1;
            fArr[i3] = ((r13 - i) / this.a) * fArr[i3];
            int i4 = i3 + 1;
            fArr[i4] = ((r13 - i) / this.b) * fArr[i4];
        }
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        this.f = asFloatBuffer2;
        asFloatBuffer2.put(fArr);
        this.f.position(0);
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(32);
        allocateDirect3.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer3 = allocateDirect3.asFloatBuffer();
        this.g = asFloatBuffer3;
        asFloatBuffer3.put(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.g.position(0);
        String y2 = cm.y2(null, R.raw.blur_vrt);
        String y22 = cm.y2(null, R.raw.blur_frg);
        if (y2 != null && y22 != null) {
            int i5 = 0;
            while (true) {
                if (i5 >= 2) {
                    int[] iArr = this.r;
                    GLES20.glGenFramebuffers(3, iArr, 0);
                    int[] iArr2 = this.s;
                    GLES20.glGenTextures(3, iArr2, 0);
                    int i6 = 0;
                    while (i6 < 3) {
                        GLES20.glBindTexture(3553, iArr2[i6]);
                        GLES20.glTexImage2D(3553, 0, 6408, this.a + (i6 == 2 ? i << 1 : 0), this.b + (i6 == 2 ? i << 1 : 0), 0, 6408, 5121, null);
                        GLES20.glTexParameteri(3553, 10242, 33071);
                        GLES20.glTexParameteri(3553, 10243, 33071);
                        GLES20.glTexParameteri(3553, 10241, 9729);
                        GLES20.glTexParameteri(3553, 10240, 9729);
                        GLES20.glBindFramebuffer(36160, iArr[i6]);
                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[i6], 0);
                        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                            i6++;
                        }
                    }
                    GLES20.glBindFramebuffer(36160, 0);
                    int i7 = i << 1;
                    this.p = Bitmap.createBitmap(this.a + i7, this.b + i7, Bitmap.Config.ARGB_8888);
                    this.o = ByteBuffer.allocateDirect(((i7 + this.b) * (this.a + i7)) << 2);
                    return true;
                }
                if (i5 == 1) {
                    y22 = "#extension GL_OES_EGL_image_external : require\n" + y22.replace("sampler2D tex", "samplerExternalOES tex");
                }
                int h = ln4.h(35633, y2);
                int h2 = ln4.h(35632, y22);
                if (h == 0 || h2 == 0) {
                    break;
                }
                int glCreateProgram = GLES20.glCreateProgram();
                GLES20.glAttachShader(glCreateProgram, h);
                GLES20.glAttachShader(glCreateProgram, h2);
                GLES20.glBindAttribLocation(glCreateProgram, 0, "p");
                GLES20.glBindAttribLocation(glCreateProgram, 1, "inputuv");
                GLES20.glLinkProgram(glCreateProgram);
                int[] iArr3 = new int[1];
                GLES20.glGetProgramiv(glCreateProgram, 35714, iArr3, 0);
                if (iArr3[0] == 0) {
                    GLES20.glDeleteProgram(glCreateProgram);
                    return false;
                }
                un0 un0Var = new un0();
                un0Var.a = glCreateProgram;
                un0Var.b = GLES20.glGetAttribLocation(glCreateProgram, "p");
                un0Var.c = GLES20.glGetAttribLocation(glCreateProgram, "inputuv");
                un0Var.d = GLES20.glGetUniformLocation(glCreateProgram, "matrix");
                un0Var.e = GLES20.glGetUniformLocation(glCreateProgram, "tex");
                un0Var.f = GLES20.glGetUniformLocation(glCreateProgram, "sz");
                un0Var.g = GLES20.glGetUniformLocation(glCreateProgram, "texSz");
                un0Var.h = GLES20.glGetUniformLocation(glCreateProgram, "gtop");
                un0Var.i = GLES20.glGetUniformLocation(glCreateProgram, "gbottom");
                un0Var.j = GLES20.glGetUniformLocation(glCreateProgram, "step");
                un0Var.l = GLES20.glGetUniformLocation(glCreateProgram, "videoMatrix");
                un0Var.m = GLES20.glGetUniformLocation(glCreateProgram, "hasVideoMatrix");
                un0Var.k = GLES20.glGetUniformLocation(glCreateProgram, "flipy");
                this.d[i5] = un0Var;
                i5++;
            }
        }
        return false;
    }

    public final void c(Matrix matrix) {
        this.h = true;
        matrix.getValues(this.i);
        synchronized (this.k) {
            float[] fArr = this.j;
            float[] fArr2 = this.i;
            fArr[0] = fArr2[0];
            fArr[1] = fArr2[3];
            fArr[2] = 0.0f;
            fArr[3] = fArr2[6];
            fArr[4] = fArr2[1];
            fArr[5] = fArr2[4];
            fArr[6] = 0.0f;
            fArr[7] = fArr2[7];
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 1.0f;
            fArr[11] = 0.0f;
            fArr[12] = fArr2[2];
            fArr[13] = fArr2[5];
            fArr[14] = 0.0f;
            fArr[15] = fArr2[8];
        }
    }
}
