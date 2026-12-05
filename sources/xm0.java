// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xm0 implements ea4 {
    public final /* synthetic */ byte a;
    public final nta b;

    public xm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new nta(35152, 2, "image/png");
                break;
            default:
                this.b = new nta(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // ea4
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override // ea4
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
        }
        return ntaVar.b(fa4Var, u21Var);
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
        }
        return ntaVar.c(fa4Var);
    }

    @Override // ea4
    public final void d(long j, long j2) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                ntaVar.d(j, j2);
                break;
            default:
                ntaVar.d(j, j2);
                break;
        }
    }

    @Override // ea4
    public final List e() {
        byte b = this.a;
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                ntaVar.f(ga4Var);
                break;
            default:
                ntaVar.f(ga4Var);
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
