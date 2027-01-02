// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class y13 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a23 b;

    public /* synthetic */ y13(a23 a23Var, byte b) {
        this.a = b;
        this.b = a23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a23 a23Var = this.b;
        switch (b) {
            case 0:
                l13 l13Var = a23Var.f;
                if (l13Var != null) {
                    l13Var.B(new b03("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
            default:
                l13 l13Var2 = a23Var.f;
                if (l13Var2 != null) {
                    l13Var2.B(new x03(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    mt5.e("callback");
                    throw null;
                }
        }
    }
}
