// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yo4 extends umb {
    public zo4 n;
    public j01 o;

    @Override // umb
    public final boolean c(r88 r88Var, long j, ul9 ul9Var) {
        byte[] bArr = r88Var.a;
        zo4 zo4Var = this.n;
        if (zo4Var == null) {
            zo4 zo4Var2 = new zo4(17, bArr);
            this.n = zo4Var2;
            dt4 a = zo4Var2.c(Arrays.copyOfRange(bArr, 9, r88Var.c), null).a();
            a.r = xn7.n("audio/ogg");
            ul9Var.b = new et4(a);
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
                ul9Var.c = j01Var;
            }
            ((et4) ul9Var.b).getClass();
            return false;
        }
        kf4 b2 = voh.b(r88Var);
        zo4 zo4Var3 = new zo4(zo4Var.a, zo4Var.b, zo4Var.c, zo4Var.d, zo4Var.e, zo4Var.g, zo4Var.h, zo4Var.j, b2, zo4Var.l);
        this.n = zo4Var3;
        j01 j01Var2 = new j01();
        j01Var2.c = zo4Var3;
        j01Var2.d = b2;
        j01Var2.a = -1L;
        j01Var2.b = -1L;
        this.o = j01Var2;
        return true;
    }

    @Override // umb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
