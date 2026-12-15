// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ w68(PasscodeActivity passcodeActivity, byte b) {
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
                pi4 pi4Var = passcodeActivity.W;
                if (pi4Var != null) {
                    bm.f3(pi4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                lc6 lc6Var = passcodeActivity.V;
                if (lc6Var != null) {
                    bm.f3(lc6Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                bm.g3(new w68(passcodeActivity, (byte) 4), passcodeActivity.r0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.r0()) {
                    for (zm2 zm2Var : passcodeActivity.n.f) {
                        zm2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                bm.U3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.y0();
                break;
        }
    }
}
