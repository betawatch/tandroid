// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y34(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                p54 p54Var = ((z34) obj).G;
                try {
                    qb6 qb6Var = new qb6(p54Var.Q.getContext(), 0, f);
                    qb6Var.a = i;
                    p54Var.R.v0(qb6Var);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                naa naaVar = (naa) obj;
                try {
                    qb6 qb6Var2 = new qb6(naaVar.i0.getContext(), 0, f);
                    qb6Var2.a = i;
                    naaVar.s0.v0(qb6Var2);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
        }
    }
}
