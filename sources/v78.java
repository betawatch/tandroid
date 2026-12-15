// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v78 extends u78 {
    public final /* synthetic */ w78 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v78(w78 w78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = w78Var;
    }

    @Override // u78
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        du3 du3Var = launchActivity.y0;
        du3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        du3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override // u78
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
