// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ qzc c;

    public /* synthetic */ zd7(gj7 gj7Var, qzc qzcVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.m1.remove(Long.valueOf(qzcVar.id));
                break;
            case 1:
                gj7Var.k3(qzcVar, gj7Var.p1, true, null);
                break;
            default:
                gj7Var.getContactsController().a(qzcVar);
                break;
        }
    }
}
