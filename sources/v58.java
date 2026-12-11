// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ v58(PasscodeActivity passcodeActivity, byte b) {
        this.a = b;
        this.b = passcodeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.n.postDelayed(passcodeActivity.T, 3000L);
                passcodeActivity.S = true;
                break;
            case 1:
                ci4 ci4Var = passcodeActivity.W;
                if (ci4Var != null) {
                    am.f3(ci4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                pb6 pb6Var = passcodeActivity.V;
                if (pb6Var != null) {
                    am.f3(pb6Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                am.g3(new v58(passcodeActivity, (byte) 4), passcodeActivity.r0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.r0()) {
                    for (nm2 nm2Var : passcodeActivity.n.f) {
                        nm2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                am.U3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.y0();
                break;
        }
    }
}
