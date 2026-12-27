// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wf8 extends vf8 {
    public final /* synthetic */ xf8 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf8(xf8 xf8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = xf8Var;
    }

    @Override // vf8
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vx3 vx3Var = launchActivity.B0;
        vx3Var.setScaleX(an.V1(1.0f, 1.25f, f));
        vx3Var.setScaleY(an.V1(1.0f, 1.25f, f));
    }

    @Override // vf8
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vx3 vx3Var = launchActivity.B0;
        vx3Var.setScaleX(1.0f);
        vx3Var.setScaleY(1.0f);
    }
}
