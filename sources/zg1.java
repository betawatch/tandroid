// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zg1 extends m8 {
    public final /* synthetic */ kh1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg1(kh1 kh1Var, yg1 yg1Var) {
        super(yg1Var, -2, -2);
        this.p = kh1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        kh1 kh1Var = this.p;
        if (kh1Var.K0 != this) {
            return;
        }
        o41.e();
        kh1Var.K0 = null;
    }
}
