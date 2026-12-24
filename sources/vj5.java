// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vj5 extends pa9 {
    public final /* synthetic */ yl5 w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj5(yl5 yl5Var, LaunchActivity launchActivity, rk5 rk5Var, hl5 hl5Var, uj5 uj5Var) {
        super(launchActivity, rk5Var, hl5Var, uj5Var);
        this.w1 = yl5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.w1.b.invalidate();
    }
}
