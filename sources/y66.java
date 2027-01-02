// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f76 b;

    public /* synthetic */ y66(f76 f76Var, byte b) {
        this.a = b;
        this.b = f76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f76 f76Var = this.b;
        switch (b) {
            case 0:
                i4h.u(f76Var.getParentActivity(), md6.M0(2131745685, null));
                break;
            case 1:
                f76Var.r.d.requestFocus();
                pm.J3(f76Var.r.d);
                break;
            default:
                f76Var.r.d.clearFocus();
                pm.x1(f76Var.r.d);
                break;
        }
    }
}
