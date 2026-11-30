// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wp3 extends y1 {
    public final /* synthetic */ byte a;
    public final hk0 b;

    public wp3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new grb();
                break;
            default:
                this.b = new vp3();
                break;
        }
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // y1
    public final boolean b(hk0 hk0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hk0Var);
        }
    }

    @Override // y1
    public final hk0 e() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                return (vp3) hk0Var;
            default:
                return (grb) hk0Var;
        }
    }

    @Override // y1
    public final boolean f() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.f();
        }
    }

    @Override // y1
    public final al2 h(zp3 zp3Var) {
        switch (this.a) {
            case 0:
                return al2.a(zp3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
