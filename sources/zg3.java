// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg3 implements lg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ zg3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // lg7
    public final void a(int i) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.W1 = i != 0;
                ce7.f1().edit().putBoolean("askAboutContacts", dk3Var.W1).apply();
                dk3Var.B2(false);
                break;
            default:
                dk3Var.W1 = i != 0;
                ce7.f1().edit().putBoolean("askAboutContacts", dk3Var.W1).commit();
                dk3Var.B2(false);
                break;
        }
    }
}
