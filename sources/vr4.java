// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vr4 extends tub {
    public wr4 n;
    public q01 o;

    @Override // tub
    public final boolean c(jd8 jd8Var, long j, iga igaVar) {
        byte[] bArr = jd8Var.a;
        wr4 wr4Var = this.n;
        if (wr4Var == null) {
            wr4 wr4Var2 = new wr4(17, bArr);
            this.n = wr4Var2;
            dw4 a = wr4Var2.c(Arrays.copyOfRange(bArr, 9, jd8Var.c), null).a();
            a.r = ns7.n("audio/ogg");
            igaVar.b = new ew4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            q01 q01Var = this.o;
            if (q01Var != null) {
                q01Var.a = j;
                igaVar.c = q01Var;
            }
            ((ew4) igaVar.b).getClass();
            return false;
        }
        o97 b2 = p8f.b(jd8Var);
        wr4 wr4Var3 = new wr4(wr4Var.a, wr4Var.b, wr4Var.c, wr4Var.d, wr4Var.e, wr4Var.g, wr4Var.h, wr4Var.j, b2, wr4Var.l);
        this.n = wr4Var3;
        q01 q01Var2 = new q01();
        q01Var2.c = wr4Var3;
        q01Var2.d = b2;
        q01Var2.a = -1L;
        q01Var2.b = -1L;
        this.o = q01Var2;
        return true;
    }

    @Override // tub
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
