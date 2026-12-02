// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
