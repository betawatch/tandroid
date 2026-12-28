// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xo4 extends zkb {
    public yo4 n;
    public j01 o;

    @Override // zkb
    public final boolean c(z68 z68Var, long j, ck9 ck9Var) {
        byte[] bArr = z68Var.a;
        yo4 yo4Var = this.n;
        if (yo4Var == null) {
            yo4 yo4Var2 = new yo4(17, bArr);
            this.n = yo4Var2;
            ct4 a = yo4Var2.c(Arrays.copyOfRange(bArr, 9, z68Var.c), null).a();
            a.r = sm7.n("audio/ogg");
            ck9Var.b = new dt4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            j01 j01Var = this.o;
            if (j01Var != null) {
                j01Var.a = j;
                ck9Var.c = j01Var;
            }
            ((dt4) ck9Var.b).getClass();
            return false;
        }
        jf4 b2 = clh.b(z68Var);
        yo4 yo4Var3 = new yo4(yo4Var.a, yo4Var.b, yo4Var.c, yo4Var.d, yo4Var.e, yo4Var.g, yo4Var.h, yo4Var.j, b2, yo4Var.l);
        this.n = yo4Var3;
        j01 j01Var2 = new j01();
        j01Var2.c = yo4Var3;
        j01Var2.d = b2;
        j01Var2.a = -1L;
        j01Var2.b = -1L;
        this.o = j01Var2;
        return true;
    }

    @Override // zkb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
