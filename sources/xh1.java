// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti1 b;

    public /* synthetic */ xh1(ti1 ti1Var, byte b) {
        this.a = b;
        this.b = ti1Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        ti1 ti1Var = this.b;
        switch (b) {
            case 0:
                ti1Var.f1((vh1) obj);
                break;
            case 1:
                ti1Var.l1((osd) obj);
                break;
            default:
                ibd ibdVar = (ibd) obj;
                ti1Var.I = ibdVar;
                ti1Var.J = ibdVar;
                ti1Var.K = ibdVar;
                ti1Var.m1(false);
                ti1Var.p1(false);
                pm.i3(new yh1(ti1Var, (byte) 0), 350L);
                break;
        }
    }
}
