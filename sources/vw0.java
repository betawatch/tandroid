// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw0 implements osa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // osa
    public final void M(int i, boolean z) {
        gl6 gl6Var;
        l38 l38Var;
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
                sl6 sl6Var = (sl6) obj;
                if (i > ol.M(20.0f) && sl6Var.s1()) {
                    ol.u1(sl6Var.fragmentView);
                }
                if (i <= ol.M(20.0f) && (gl6Var = sl6Var.U) != null) {
                    gl6Var.run();
                    sl6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= ol.M(20.0f) && (l38Var = passcodeActivity.U) != null) {
                    l38Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                f1d f1dVar = (f1d) obj;
                if (i <= ol.M(20.0f)) {
                    i = 0;
                }
                f1dVar.n = i;
                f1dVar.onInsets(f1dVar.r, f1dVar.s, f1dVar.w, f1dVar.x);
                break;
        }
    }
}
