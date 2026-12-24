// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x34(Object obj, float f, int i, byte b) {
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
                n54 n54Var = ((y34) obj).G;
                try {
                    ec6 ec6Var = new ec6(n54Var.Q.getContext(), 0, f);
                    ec6Var.a = i;
                    n54Var.R.v0(ec6Var);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                jca jcaVar = (jca) obj;
                try {
                    ec6 ec6Var2 = new ec6(jcaVar.i0.getContext(), 0, f);
                    ec6Var2.a = i;
                    jcaVar.s0.v0(ec6Var2);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
        }
    }
}
