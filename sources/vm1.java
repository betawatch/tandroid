// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements v7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ vm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // v7f
    public final Object run() {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                return yv1Var.getSimpleMenuOverlay();
            default:
                if (crh.e(65536) && jie.c()) {
                    jie jieVar = yv1Var.C0;
                    if (jieVar == null || jieVar.e) {
                        if (yv1Var.getParentActivity() != null && jie.c() && yv1Var.E0 != null && yv1Var.q1 != null) {
                            jie jieVar2 = yv1Var.C0;
                            if (jieVar2 != null) {
                                nm.F2(jieVar2);
                            }
                            jie jieVar3 = new jie(yv1Var.getParentActivity(), new nj1(yv1Var, r1, (byte) 5));
                            yv1Var.C0 = jieVar3;
                            jie[] jieVarArr = {jieVar3};
                            pu1 pu1Var = yv1Var.q1;
                            pu1Var.addView(jieVar3, pu1Var.indexOfChild(yv1Var.E0) + 1, nqh.c(-1.0f, -1));
                        }
                    }
                    return yv1Var.C0;
                }
                return null;
        }
    }
}
