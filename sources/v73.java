// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class v73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x73 b;

    public /* synthetic */ v73(x73 x73Var, byte b) {
        this.a = b;
        this.b = x73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x73 x73Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = x73Var.f;
                if (i73Var != null) {
                    i73Var.b(new u53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var2 = x73Var.f;
                if (i73Var2 != null) {
                    i73Var2.b(new s63(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
        }
    }
}
