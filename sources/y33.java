// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class y33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a43 b;

    public /* synthetic */ y33(a43 a43Var, byte b) {
        this.a = b;
        this.b = a43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a43 a43Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = a43Var.f;
                if (l33Var != null) {
                    l33Var.a(new y13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = a43Var.f;
                if (l33Var2 != null) {
                    l33Var2.a(new w23(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
        }
    }
}
