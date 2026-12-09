// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya8 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bc8 b;

    public /* synthetic */ ya8(bc8 bc8Var, byte b) {
        this.a = b;
        this.b = bc8Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        bc8 bc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ts1 ts1Var = bc8Var.J;
                if (ts1Var != null) {
                    ts1Var.E(num.intValue());
                    break;
                }
                break;
            default:
                bc8Var.r = false;
                bc8Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    bc8Var.A0();
                    bc8Var.finishFragment();
                    bc8Var.I0();
                    break;
                }
                break;
        }
    }
}
