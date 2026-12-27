// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm3 implements fs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ xm3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // fs7
    public final void a(int i) {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                yp3Var.Z1 = i != 0;
                wp7.h1().edit().putBoolean("askAboutContacts", yp3Var.Z1).apply();
                yp3Var.J2(false);
                break;
            default:
                yp3Var.Z1 = i != 0;
                wp7.h1().edit().putBoolean("askAboutContacts", yp3Var.Z1).commit();
                yp3Var.J2(false);
                break;
        }
    }
}
