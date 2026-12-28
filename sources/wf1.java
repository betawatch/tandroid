// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wf1 implements paf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l55 b;

    public /* synthetic */ wf1(l55 l55Var, byte b) {
        this.a = b;
        this.b = l55Var;
    }

    @Override // paf
    public final void run() {
        byte b = this.a;
        l55 l55Var = this.b;
        switch (b) {
            case 0:
                l55Var.flush();
                break;
            default:
                l55Var.b();
                break;
        }
    }
}
