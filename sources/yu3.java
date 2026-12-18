// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yu3 extends x1 {
    public final /* synthetic */ byte a;
    public final hm0 b;

    public yu3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new s5c();
                break;
            default:
                this.b = new xu3();
                break;
        }
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // x1
    public final boolean b(hm0 hm0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hm0Var);
        }
    }

    @Override // x1
    public final hm0 e() {
        byte b = this.a;
        hm0 hm0Var = this.b;
        switch (b) {
            case 0:
                return (xu3) hm0Var;
            default:
                return (s5c) hm0Var;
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
    public final fo2 h(bv3 bv3Var) {
        switch (this.a) {
            case 0:
                return fo2.a(bv3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
