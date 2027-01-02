// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw0 implements fla {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fla
    public final void R(int i, boolean z) {
        fj6 fj6Var;
        z18 z18Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                px0 px0Var = ((xx0) obj).x;
                if (i > pm.M(20.0f)) {
                    px0Var.d(px0Var.getTopActionBarOffsetY() + (-px0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                pj6 pj6Var = (pj6) obj;
                if (i > pm.M(20.0f) && pj6Var.H1()) {
                    pm.x1(pj6Var.fragmentView);
                }
                if (i <= pm.M(20.0f) && (fj6Var = pj6Var.X) != null) {
                    fj6Var.run();
                    pj6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= pm.M(20.0f) && (z18Var = passcodeActivity.X) != null) {
                    z18Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                u3g u3gVar = (u3g) obj;
                if (i <= pm.M(20.0f)) {
                    i = 0;
                }
                u3gVar.n = i;
                u3gVar.onInsets(u3gVar.r, u3gVar.s, u3gVar.w, u3gVar.x);
                break;
        }
    }
}
