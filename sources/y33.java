// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                    uu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = a43Var.f;
                if (l33Var2 != null) {
                    l33Var2.a(new w23(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
        }
    }
}
