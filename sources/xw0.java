// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw0 implements qpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qpa
    public final void L(int i, boolean z) {
        hj6 hj6Var;
        v08 v08Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nx0 nx0Var = ((wx0) obj).x;
                if (i > hm.L(20.0f)) {
                    nx0Var.d(nx0Var.getTopActionBarOffsetY() + (-nx0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                rj6 rj6Var = (rj6) obj;
                if (i > hm.L(20.0f) && rj6Var.s1()) {
                    hm.t1(rj6Var.fragmentView);
                }
                if (i <= hm.L(20.0f) && (hj6Var = rj6Var.U) != null) {
                    hj6Var.run();
                    rj6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= hm.L(20.0f) && (v08Var = passcodeActivity.U) != null) {
                    v08Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                yxc yxcVar = (yxc) obj;
                if (i <= hm.L(20.0f)) {
                    i = 0;
                }
                yxcVar.n = i;
                yxcVar.onInsets(yxcVar.r, yxcVar.s, yxcVar.w, yxcVar.x);
                break;
        }
    }
}
