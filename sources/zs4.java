// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zs4 extends wvb {
    public bt4 n;
    public p11 o;

    @Override // wvb
    public final boolean c(yd8 yd8Var, long j, t7b t7bVar) {
        byte[] bArr = yd8Var.a;
        bt4 bt4Var = this.n;
        if (bt4Var == null) {
            bt4 bt4Var2 = new bt4(17, bArr);
            this.n = bt4Var2;
            fx4 a = bt4Var2.c(Arrays.copyOfRange(bArr, 9, yd8Var.c), null).a();
            a.r = lt7.n("audio/ogg");
            t7bVar.b = new gx4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            p11 p11Var = this.o;
            if (p11Var != null) {
                p11Var.a = j;
                t7bVar.c = p11Var;
            }
            ((gx4) t7bVar.b).getClass();
            return false;
        }
        at4 b2 = u9f.b(yd8Var);
        bt4 bt4Var3 = new bt4(bt4Var.a, bt4Var.b, bt4Var.c, bt4Var.d, bt4Var.e, bt4Var.g, bt4Var.h, bt4Var.j, b2, bt4Var.l);
        this.n = bt4Var3;
        p11 p11Var2 = new p11();
        p11Var2.c = bt4Var3;
        p11Var2.d = b2;
        p11Var2.a = -1L;
        p11Var2.b = -1L;
        this.o = p11Var2;
        return true;
    }

    @Override // wvb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
