// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ys3 extends x1 {
    public final /* synthetic */ byte a;
    public final im0 b;

    public ys3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new kie();
                break;
            default:
                this.b = new xs3();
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
                return (xs3) im0Var;
            default:
                return (kie) im0Var;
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
    public final km2 h(bt3 bt3Var) {
        switch (this.a) {
            case 0:
                return km2.a(bt3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
