// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
