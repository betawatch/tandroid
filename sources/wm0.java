// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wm0 implements ea4 {
    public final /* synthetic */ byte a;
    public final asa b;

    public wm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new asa(35152, 2, "image/png");
                break;
            default:
                this.b = new asa(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // ea4
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override // ea4
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
        }
        return asaVar.b(fa4Var, t21Var);
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
        }
        return asaVar.c(fa4Var);
    }

    @Override // ea4
    public final void d(long j, long j2) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                asaVar.d(j, j2);
                break;
            default:
                asaVar.d(j, j2);
                break;
        }
    }

    @Override // ea4
    public final List e() {
        byte b = this.a;
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                asaVar.f(ga4Var);
                break;
            default:
                asaVar.f(ga4Var);
                break;
        }
    }

    @Override // ea4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
