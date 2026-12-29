// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class y82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx3 b;

    public /* synthetic */ y82(qx3 qx3Var, byte b) {
        this.a = b;
        this.b = qx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qx3 qx3Var = this.b;
        switch (b) {
            case 0:
                px3 px3Var = qx3Var.d;
                px3Var.requestFocus();
                nm.J3(px3Var);
                break;
            default:
                nm.x1(qx3Var.d);
                break;
        }
    }
}
