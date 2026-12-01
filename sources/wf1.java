// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wf1 extends m8 {
    public final /* synthetic */ kg1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf1(kg1 kg1Var, vf1 vf1Var) {
        super(vf1Var, -2, -2);
        this.o = kg1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        kg1 kg1Var = this.o;
        if (kg1Var.H0 != this) {
            return;
        }
        h31.e();
        kg1Var.H0 = null;
    }
}
