// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb8 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad8 b;

    public /* synthetic */ xb8(ad8 ad8Var, byte b) {
        this.a = b;
        this.b = ad8Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        ad8 ad8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rs1 rs1Var = ad8Var.J;
                if (rs1Var != null) {
                    rs1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                ad8Var.r = false;
                ad8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    ad8Var.B0();
                    ad8Var.finishFragment();
                    ad8Var.J0();
                    break;
                }
                break;
        }
    }
}
