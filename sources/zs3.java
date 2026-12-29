// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zs3 extends x1 {
    public final /* synthetic */ byte a;
    public final im0 b;

    public zs3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ile();
                break;
            default:
                this.b = new ys3();
                break;
        }
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // x1
    public final boolean b(im0 im0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(im0Var);
        }
    }

    @Override // x1
    public final im0 e() {
        byte b = this.a;
        im0 im0Var = this.b;
        switch (b) {
            case 0:
                return (ys3) im0Var;
            default:
                return (ile) im0Var;
        }
    }

    @Override // x1
    public final boolean f() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.f();
        }
    }

    @Override // x1
    public final lm2 h(ct3 ct3Var) {
        switch (this.a) {
            case 0:
                return lm2.a(ct3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
