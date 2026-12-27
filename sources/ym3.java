// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym3 implements ts7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ ym3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override // ts7
    public final void a(int i) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.Z1 = i != 0;
                kq7.h1().edit().putBoolean("askAboutContacts", zp3Var.Z1).apply();
                zp3Var.J2(false);
                break;
            default:
                zp3Var.Z1 = i != 0;
                kq7.h1().edit().putBoolean("askAboutContacts", zp3Var.Z1).commit();
                zp3Var.J2(false);
                break;
        }
    }
}
