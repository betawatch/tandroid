// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww0 implements osa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ww0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // osa
    public final void M(int i, boolean z) {
        hl6 hl6Var;
        l38 l38Var;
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
                tl6 tl6Var = (tl6) obj;
                if (i > pl.M(20.0f) && tl6Var.s1()) {
                    pl.v1(tl6Var.fragmentView);
                }
                if (i <= pl.M(20.0f) && (hl6Var = tl6Var.U) != null) {
                    hl6Var.run();
                    tl6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= pl.M(20.0f) && (l38Var = passcodeActivity.U) != null) {
                    l38Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                f1d f1dVar = (f1d) obj;
                if (i <= pl.M(20.0f)) {
                    i = 0;
                }
                f1dVar.n = i;
                f1dVar.onInsets(f1dVar.r, f1dVar.s, f1dVar.w, f1dVar.x);
                break;
        }
    }
}
