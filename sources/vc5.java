// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vc5 extends e19 {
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
