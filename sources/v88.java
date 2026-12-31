// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v88 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w98 b;

    public /* synthetic */ v88(w98 w98Var, byte b) {
        this.a = b;
        this.b = w98Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        w98 w98Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                tr1 tr1Var = w98Var.M;
                if (tr1Var != null) {
                    tr1Var.C(num.intValue());
                    break;
                }
                break;
            default:
                w98Var.r = false;
                w98Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    w98Var.I0();
                    w98Var.finishFragment();
                    w98Var.Q0();
                    break;
                }
                break;
        }
    }
}
