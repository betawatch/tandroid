// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en8 b;

    public /* synthetic */ vm8(en8 en8Var, byte b) {
        this.a = b;
        this.b = en8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                jn8 jn8Var = en8Var.x;
                fn8 fn8Var = jn8Var.u1;
                if (fn8Var != null) {
                    lwb lwbVar = ((cwb) fn8Var).d;
                    lwbVar.c1 = false;
                    lwbVar.U();
                }
                jn8Var.W0(false);
                jn8Var.L2 = true;
                jn8Var.o0.E(true);
                break;
            case 1:
                jn8 jn8Var2 = en8Var.x;
                jn8Var2.x3 = true;
                jn8Var2.setActive(false);
                break;
            case 2:
                jn8 jn8Var3 = en8Var.x;
                jn8Var3.x3 = true;
                jn8Var3.setActive(false);
                break;
            default:
                ((cwb) en8Var.x.u1).g(false);
                break;
        }
    }
}
