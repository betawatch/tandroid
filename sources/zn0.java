// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zn0 implements xb4 {
    public final /* synthetic */ byte a;
    public final jwa b;

    public zn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new jwa(35152, 2, "image/png");
                break;
            default:
                this.b = new jwa(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // xb4
    public final xb4 a() {
        byte b = this.a;
        return this;
    }

    @Override // xb4
    public final int b(yb4 yb4Var, p31 p31Var) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
        }
        return jwaVar.b(yb4Var, p31Var);
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
        }
        return jwaVar.c(yb4Var);
    }

    @Override // xb4
    public final void d(long j, long j2) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.d(j, j2);
                break;
            default:
                jwaVar.d(j, j2);
                break;
        }
    }

    @Override // xb4
    public final List e() {
        byte b = this.a;
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                jwaVar.f(zb4Var);
                break;
            default:
                jwaVar.f(zb4Var);
                break;
        }
    }

    @Override // xb4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
