// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yv3 extends x1 {
    public final /* synthetic */ byte a;
    public final en0 b;

    public yv3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ppd();
                break;
            default:
                this.b = new xv3();
                break;
        }
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // x1
    public final boolean b(en0 en0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(en0Var);
        }
    }

    @Override // x1
    public final en0 e() {
        byte b = this.a;
        en0 en0Var = this.b;
        switch (b) {
            case 0:
                return (xv3) en0Var;
            default:
                return (ppd) en0Var;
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
    public final yo2 h(bw3 bw3Var) {
        switch (this.a) {
            case 0:
                return yo2.a(bw3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
