// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi8 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck8 b;

    public /* synthetic */ zi8(ck8 ck8Var, byte b) {
        this.a = b;
        this.b = ck8Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        ck8 ck8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                eu1 eu1Var = ck8Var.M;
                if (eu1Var != null) {
                    eu1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                ck8Var.r = false;
                ck8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    ck8Var.I0();
                    ck8Var.finishFragment();
                    ck8Var.Q0();
                    break;
                }
                break;
        }
    }
}
