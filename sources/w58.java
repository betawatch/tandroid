// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w58 extends v58 {
    public final /* synthetic */ x58 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w58(x58 x58Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = x58Var;
    }

    @Override // v58
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        kt3 kt3Var = launchActivity.y0;
        kt3Var.setScaleX(ul.T1(1.0f, 1.25f, f));
        kt3Var.setScaleY(ul.T1(1.0f, 1.25f, f));
    }

    @Override // v58
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        kt3 kt3Var = launchActivity.y0;
        kt3Var.setScaleX(1.0f);
        kt3Var.setScaleY(1.0f);
    }
}
