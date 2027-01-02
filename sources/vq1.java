// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq1 implements ag7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vq1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // ag7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) ((wq1) obj).c;
                if (i > 0 && ku1Var.getParentActivity() != null) {
                    d41.b0(ku1Var).m(this.b ? c41.K : c41.M, i, 0, 0, ku1Var.Na).j();
                    break;
                }
                break;
            default:
                n41 n41Var = (n41) obj;
                ku1 ku1Var2 = (ku1) ((wq1) n41Var.c).c;
                if (i < 50) {
                    ku1Var2.Sa(ku1Var2.w4, true);
                    break;
                } else {
                    jlb jlbVar = ku1Var2.e;
                    w8d w8dVar = ku1Var2.f;
                    boolean z = this.b;
                    sk.r(ku1Var2, true, jlbVar, w8dVar, false, false, false, z, new rc1(n41Var, z));
                    break;
                }
        }
    }
}
