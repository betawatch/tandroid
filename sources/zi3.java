// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi3 implements sk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ zi3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // sk7
    public final void a(int i) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.W1 = i != 0;
                li7.f1().edit().putBoolean("askAboutContacts", am3Var.W1).apply();
                am3Var.C2(false);
                break;
            default:
                am3Var.W1 = i != 0;
                li7.f1().edit().putBoolean("askAboutContacts", am3Var.W1).commit();
                am3Var.C2(false);
                break;
        }
    }
}
