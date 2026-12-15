// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                    sb6 sb6Var = new sb6(p54Var.Q.getContext(), 0, f);
                    sb6Var.a = i;
                    p54Var.R.v0(sb6Var);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            default:
                paa paaVar = (paa) obj;
                try {
                    sb6 sb6Var2 = new sb6(paaVar.i0.getContext(), 0, f);
                    sb6Var2.a = i;
                    paaVar.s0.v0(sb6Var2);
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
        }
    }
}
