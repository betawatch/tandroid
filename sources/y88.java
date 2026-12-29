// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class y88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ y88(PasscodeActivity passcodeActivity, byte b) {
        this.a = b;
        this.b = passcodeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.n.postDelayed(passcodeActivity.W, 3000L);
                passcodeActivity.V = true;
                break;
            case 1:
                nj4 nj4Var = passcodeActivity.Z;
                if (nj4Var != null) {
                    nm.h3(nj4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                xc6 xc6Var = passcodeActivity.Y;
                if (xc6Var != null) {
                    nm.h3(xc6Var);
                    passcodeActivity.Y = null;
                    break;
                }
                break;
            case 3:
                nm.i3(new y88(passcodeActivity, (byte) 4), passcodeActivity.y0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.y0()) {
                    for (im2 im2Var : passcodeActivity.n.f) {
                        im2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.V = false;
                nm.W3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.F0();
                break;
        }
    }
}
