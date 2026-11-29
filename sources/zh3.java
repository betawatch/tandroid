// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh3 implements hh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;

    public /* synthetic */ zh3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override // hh7
    public final void a(int i) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.W1 = i != 0;
                ye7.g1().edit().putBoolean("askAboutContacts", bl3Var.W1).apply();
                bl3Var.C2(false);
                break;
            default:
                bl3Var.W1 = i != 0;
                ye7.g1().edit().putBoolean("askAboutContacts", bl3Var.W1).commit();
                bl3Var.C2(false);
                break;
        }
    }
}
