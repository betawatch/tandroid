// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
