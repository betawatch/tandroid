// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zv3 extends x1 {
    public final /* synthetic */ byte a;
    public final en0 b;

    public zv3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new yqd();
                break;
            default:
                this.b = new yv3();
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
                return (yv3) en0Var;
            default:
                return (yqd) en0Var;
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
    public final zo2 h(cw3 cw3Var) {
        switch (this.a) {
            case 0:
                return zo2.a(cw3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
