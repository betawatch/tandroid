// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                o54 o54Var = ((y34) obj).G;
                try {
                    pb6 pb6Var = new pb6(o54Var.Q.getContext(), 0, f);
                    pb6Var.a = i;
                    o54Var.R.v0(pb6Var);
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            default:
                maa maaVar = (maa) obj;
                try {
                    pb6 pb6Var2 = new pb6(maaVar.i0.getContext(), 0, f);
                    pb6Var2.a = i;
                    maaVar.s0.v0(pb6Var2);
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
        }
    }
}
