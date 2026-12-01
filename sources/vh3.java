// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh3 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ vh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // pi7
    public final void a(int i) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.W1 = i != 0;
                fg7.f1().edit().putBoolean("askAboutContacts", yk3Var.W1).apply();
                yk3Var.B2(false);
                break;
            default:
                yk3Var.W1 = i != 0;
                fg7.f1().edit().putBoolean("askAboutContacts", yk3Var.W1).commit();
                yk3Var.B2(false);
                break;
        }
    }
}
