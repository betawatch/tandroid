// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw0 implements nsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nsa
    public final void M(int i, boolean z) {
        fl6 fl6Var;
        k38 k38Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lx0 lx0Var = ((ux0) obj).x;
                if (i > ol.M(20.0f)) {
                    lx0Var.d(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                rl6 rl6Var = (rl6) obj;
                if (i > ol.M(20.0f) && rl6Var.s1()) {
                    ol.u1(rl6Var.fragmentView);
                }
                if (i <= ol.M(20.0f) && (fl6Var = rl6Var.U) != null) {
                    fl6Var.run();
                    rl6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= ol.M(20.0f) && (k38Var = passcodeActivity.U) != null) {
                    k38Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                e1d e1dVar = (e1d) obj;
                if (i <= ol.M(20.0f)) {
                    i = 0;
                }
                e1dVar.n = i;
                e1dVar.onInsets(e1dVar.r, e1dVar.s, e1dVar.w, e1dVar.x);
                break;
        }
    }
}
