// default package

import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xm0 implements fa4 {
    public final /* synthetic */ byte a;
    public final bsa b;

    public xm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new bsa(35152, 2, "image/png");
                break;
            default:
                this.b = new bsa(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // fa4
    public final fa4 a() {
        byte b = this.a;
        return this;
    }

    @Override // fa4
    public final int b(ga4 ga4Var, u21 u21Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
        }
        return bsaVar.b(ga4Var, u21Var);
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
        }
        return bsaVar.c(ga4Var);
    }

    @Override // fa4
    public final void d(long j, long j2) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                bsaVar.d(j, j2);
                break;
            default:
                bsaVar.d(j, j2);
                break;
        }
    }

    @Override // fa4
    public final List e() {
        byte b = this.a;
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                bsaVar.f(ha4Var);
                break;
            default:
                bsaVar.f(ha4Var);
                break;
        }
    }

    @Override // fa4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
