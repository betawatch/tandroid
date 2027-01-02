// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ z18(PasscodeActivity passcodeActivity, boolean z, byte b) {
        this.a = b;
        this.b = passcodeActivity;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.getMediaDataController().p();
                if (z) {
                    passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                    g76 g76Var = passcodeActivity.Y;
                    if (g76Var != null) {
                        pm.h3(g76Var);
                        passcodeActivity.Y = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                jq7.e().k(53, new Object[0]);
                break;
            default:
                passcodeActivity.x.e(true, z);
                pm.r(passcodeActivity.X);
                break;
        }
    }
}
