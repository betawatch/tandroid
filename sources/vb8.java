// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb8 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc8 b;

    public /* synthetic */ vb8(yc8 yc8Var, byte b) {
        this.a = b;
        this.b = yc8Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        yc8 yc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = yc8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                yc8Var.r = false;
                yc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    yc8Var.B0();
                    yc8Var.finishFragment();
                    yc8Var.J0();
                    break;
                }
                break;
        }
    }
}
