// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww0 implements aua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ww0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // aua
    public final void M(int i, boolean z) {
        sl6 sl6Var;
        t48 t48Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mx0 mx0Var = ((vx0) obj).x;
                if (i > pl.M(20.0f)) {
                    mx0Var.d(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                dm6 dm6Var = (dm6) obj;
                if (i > pl.M(20.0f) && dm6Var.s1()) {
                    pl.v1(dm6Var.fragmentView);
                }
                if (i <= pl.M(20.0f) && (sl6Var = dm6Var.U) != null) {
                    sl6Var.run();
                    dm6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= pl.M(20.0f) && (t48Var = passcodeActivity.U) != null) {
                    t48Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                u2d u2dVar = (u2d) obj;
                if (i <= pl.M(20.0f)) {
                    i = 0;
                }
                u2dVar.n = i;
                u2dVar.onInsets(u2dVar.r, u2dVar.s, u2dVar.w, u2dVar.x);
                break;
        }
    }
}
