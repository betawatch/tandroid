// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x74 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x74(Object obj, float f, int i, byte b) {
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
                n94 n94Var = ((y74) obj).J;
                try {
                    di6 di6Var = new di6(n94Var.T.getContext(), 0, f);
                    di6Var.a = i;
                    n94Var.U.v0(di6Var);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            default:
                xia xiaVar = (xia) obj;
                try {
                    di6 di6Var2 = new di6(xiaVar.l0.getContext(), 0, f);
                    di6Var2.a = i;
                    xiaVar.v0.v0(di6Var2);
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
        }
    }
}
