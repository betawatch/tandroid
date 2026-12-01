// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci8 b;

    public /* synthetic */ yh8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 0:
                ci8Var.d();
                break;
            default:
                ci8Var.f();
                break;
        }
    }
}
