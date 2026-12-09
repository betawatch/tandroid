// default package

import android.opengl.GLES20;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class zd0 {
    public int a;
    public int b;
    public int c;

    public zd0(String str, String str2) {
        int l = fw9.l(35633, str);
        this.b = l;
        int l2 = fw9.l(35632, str2);
        this.c = l2;
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, l);
        GLES20.glAttachShader(glCreateProgram, l2);
        GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
        GLES20.glBindAttribLocation(glCreateProgram, 1, "aTextureCoord");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 0) {
            String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
            GLES20.glDeleteProgram(glCreateProgram);
            bqb.d(k10.i("Unable to link program: ", glGetProgramInfoLog));
            throw null;
        }
        this.a = glCreateProgram;
        int glGetUniformLocation = GLES20.glGetUniformLocation(glCreateProgram, "sTexture");
        GLES20.glUseProgram(glCreateProgram);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static zd0 a(int i, byte[] bArr) {
        lj5 lj5Var = new lj5();
        lj5Var.a = bArr;
        lj5Var.b = Math.min(i, bArr.length);
        if (lj5Var.b() != -1590787827) {
            return null;
        }
        lj5Var.c();
        lj5Var.b();
        int b = lj5Var.b();
        if (lj5Var.d || b <= 0) {
            return null;
        }
        int b2 = lj5Var.b();
        lj5Var.c();
        int b3 = lj5Var.b();
        lj5Var.b();
        if (lj5Var.d || b2 < 0) {
            return null;
        }
        long j = lj5Var.c + b2;
        if (j > i) {
            return null;
        }
        int i2 = (int) j;
        return new zd0(b3, i2, i - i2);
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public /* synthetic */ zd0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public zd0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
