// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie7 b;

    public /* synthetic */ zd7(ie7 ie7Var, byte b) {
        this.a = b;
        this.b = ie7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie7 ie7Var = this.b;
        switch (b) {
            case 0:
                ie7Var.e();
                break;
            case 1:
                ie7.k(ie7Var.q, true, true);
                break;
            default:
                ie7Var.e();
                break;
        }
    }
}
