// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wm0 implements fa4 {
    public final /* synthetic */ byte a;
    public final bsa b;

    public wm0(byte b) {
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
    public final int b(ga4 ga4Var, t21 t21Var) {
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
        }
        return bsaVar.b(ga4Var, t21Var);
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
        hs5 hs5Var = js5.b;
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
