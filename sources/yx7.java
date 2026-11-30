// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yx7 implements zs3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az7 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ yx7(az7 az7Var, boolean z, byte b) {
        this.a = b;
        this.b = az7Var;
        this.c = z;
    }

    @Override // zs3
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                ky7 ky7Var = az7Var.g1;
                if (hsaVar == az7Var.m1) {
                    az7Var.m1 = null;
                    if (!z2) {
                        ky7Var.setVisibility(8);
                        y88.e(az7Var.p1).g();
                        ky7Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                ux7 ux7Var = az7Var.W0;
                if (hsaVar == az7Var.f1) {
                    az7Var.f1 = null;
                    if (!z2) {
                        ux7Var.setVisibility(8);
                    }
                    ux7Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
