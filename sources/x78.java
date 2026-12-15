// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x78 extends w78 {
    public final /* synthetic */ y78 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x78(y78 y78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = y78Var;
    }

    @Override // w78
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        du3 du3Var = launchActivity.y0;
        du3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        du3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override // w78
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        du3 du3Var = launchActivity.y0;
        du3Var.setScaleX(1.0f);
        du3Var.setScaleY(1.0f);
    }
}
