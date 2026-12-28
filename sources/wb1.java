// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wb1 extends bc1 {
    public final /* synthetic */ xb1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb1(xb1 xb1Var, int i) {
        super(i);
        this.l0 = xb1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        setFinishing(true);
        this.l0.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void removeSelfFromStack() {
        this.l0.dismiss();
    }
}
