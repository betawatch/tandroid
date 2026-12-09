// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vc5 extends p19 {
    public final /* synthetic */ xe5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc5(xe5 xe5Var, LaunchActivity launchActivity, rd5 rd5Var, ge5 ge5Var, uc5 uc5Var) {
        super(launchActivity, rd5Var, ge5Var, uc5Var);
        this.t1 = xe5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
