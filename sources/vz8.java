// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vz8(yz8 yz8Var, int i, byte b) {
        this.a = b;
        this.b = yz8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yz8 yz8Var = this.b;
        switch (b) {
            case 0:
                yz8Var.b.e(i, yz8Var.d.i(i));
                break;
            default:
                yz8Var.b.e(i, yz8Var.d.i(i));
                break;
        }
    }
}
