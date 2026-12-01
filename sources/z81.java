// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;

    public /* synthetic */ z81(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w91 w91Var = this.b;
        switch (b) {
            case 0:
                w91Var.k0(false);
                break;
            default:
                w91Var.b0();
                break;
        }
    }
}
