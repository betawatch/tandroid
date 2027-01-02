// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl1 implements pjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ wl1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // pjf
    public final Object run() {
        byte b = this.a;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                return ku1Var.getSimpleMenuOverlay();
            default:
                if (a3i.e(65536) && nue.c()) {
                    nue nueVar = ku1Var.C0;
                    if (nueVar == null || nueVar.e) {
                        if (ku1Var.getParentActivity() != null && nue.c() && ku1Var.E0 != null && ku1Var.q1 != null) {
                            nue nueVar2 = ku1Var.C0;
                            if (nueVar2 != null) {
                                pm.F2(nueVar2);
                            }
                            nue nueVar3 = new nue(ku1Var.getParentActivity(), new qi1(ku1Var, r1, (byte) 5));
                            ku1Var.C0 = nueVar3;
                            nue[] nueVarArr = {nueVar3};
                            it1 it1Var = ku1Var.q1;
                            it1Var.addView(nueVar3, it1Var.indexOfChild(ku1Var.E0) + 1, f2i.c(-1.0f, -1));
                        }
                    }
                    return ku1Var.C0;
                }
                return null;
        }
    }
}
