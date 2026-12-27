// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class we8 extends ve8 {
    public final /* synthetic */ xe8 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we8(xe8 xe8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = xe8Var;
    }

    @Override // ve8
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        ux3 ux3Var = launchActivity.B0;
        ux3Var.setScaleX(an.V1(1.0f, 1.25f, f));
        ux3Var.setScaleY(an.V1(1.0f, 1.25f, f));
    }

    @Override // ve8
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        ux3 ux3Var = launchActivity.B0;
        ux3Var.setScaleX(1.0f);
        ux3Var.setScaleY(1.0f);
    }
}
