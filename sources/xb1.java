// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xb1 extends cc1 {
    public final /* synthetic */ yb1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(yb1 yb1Var, int i) {
        super(i);
        this.l0 = yb1Var;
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
