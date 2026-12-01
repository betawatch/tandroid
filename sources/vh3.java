// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh3 implements oi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ vh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // oi7
    public final void a(int i) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.W1 = i != 0;
                fg7.f1().edit().putBoolean("askAboutContacts", yk3Var.W1).apply();
                yk3Var.C2(false);
                break;
            default:
                yk3Var.W1 = i != 0;
                fg7.f1().edit().putBoolean("askAboutContacts", yk3Var.W1).commit();
                yk3Var.C2(false);
                break;
        }
    }
}
