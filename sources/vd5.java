// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vd5 extends n29 {
    public final /* synthetic */ xf5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd5(xf5 xf5Var, LaunchActivity launchActivity, re5 re5Var, gf5 gf5Var, ud5 ud5Var) {
        super(launchActivity, re5Var, gf5Var, ud5Var);
        this.t1 = xf5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
