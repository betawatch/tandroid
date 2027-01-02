// default package

import android.util.SparseArray;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wz0 implements uz0 {
    public final /* synthetic */ byte a = 1;
    public final int b;
    public final int c;
    public final Object d;

    public wz0(ri7 ri7Var, wo4 wo4Var) {
        r18 r18Var = ri7Var.e;
        this.d = r18Var;
        r18Var.N(12);
        int E = r18Var.E();
        if ("audio/raw".equals(wo4Var.t)) {
            int w = ojf.w(wo4Var.Q) * wo4Var.N;
            if (E % w != 0) {
                dog.g("BoxParsers", "Audio sample size mismatch. stsd sample size: " + w + ", stsz sample size: " + E);
                E = w;
            }
        }
        this.b = E == 0 ? -1 : E;
        this.c = r18Var.E();
    }

    @Override // uz0
    public final int a() {
        return this.b;
    }

    @Override // uz0
    public final int b() {
        return this.c;
    }

    @Override // uz0
    public final int c() {
        int i = this.b;
        return i == -1 ? ((r18) this.d).E() : i;
    }

    public final byte d(int i, int i2) {
        return ((byte[][]) this.d)[i2][i];
    }

    public final void e(int i, int i2, int i3) {
        ((byte[][]) this.d)[i2][i] = (byte) i3;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                int i = this.b;
                int i2 = this.c;
                StringBuilder sb = new StringBuilder(((i << 1) * i2) + 2);
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = ((byte[][]) this.d)[i3];
                    for (int i4 = 0; i4 < i; i4++) {
                        byte b = bArr[i4];
                        if (b == 0) {
                            sb.append(" 0");
                        } else if (b != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public wz0(int i, int i2, SparseArray sparseArray) {
        this.b = i;
        this.c = i2;
        this.d = sparseArray;
    }

    public wz0(int i, int i2) {
        this.d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.b = i;
        this.c = i2;
    }
}
