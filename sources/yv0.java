// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv0 implements ipa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ipa
    public final void K(int i, boolean z) {
        ki6 ki6Var;
        k08 k08Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ow0 ow0Var = ((xw0) obj).x;
                if (i > gl.M(20.0f)) {
                    ow0Var.d(ow0Var.getTopActionBarOffsetY() + (-ow0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                vi6 vi6Var = (vi6) obj;
                if (i > gl.M(20.0f) && vi6Var.r1()) {
                    gl.u1(vi6Var.fragmentView);
                }
                if (i <= gl.M(20.0f) && (ki6Var = vi6Var.U) != null) {
                    ki6Var.run();
                    vi6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= gl.M(20.0f) && (k08Var = passcodeActivity.U) != null) {
                    k08Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                oxc oxcVar = (oxc) obj;
                if (i <= gl.M(20.0f)) {
                    i = 0;
                }
                oxcVar.n = i;
                oxcVar.onInsets(oxcVar.r, oxcVar.s, oxcVar.w, oxcVar.x);
                break;
        }
    }
}
