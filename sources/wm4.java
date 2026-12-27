// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm4 implements ve, fn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn4 b;

    public /* synthetic */ wm4(yn4 yn4Var, byte b) {
        this.a = b;
        this.b = yn4Var;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        yn4 yn4Var = this.b;
        qn4 qn4Var = (qn4) yn4Var.T.get(i);
        if (qn4Var == null || !(view instanceof xde)) {
            return false;
        }
        xde xdeVar = (xde) view;
        yn4Var.J0(qn4Var, xdeVar.getName(), xdeVar.getCurrentObject(), qn4Var.g);
        return true;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                yn4Var.E0();
                break;
            case 1:
            default:
                yn4Var.finishFragment();
                break;
            case 2:
                byte b2 = 3;
                df dfVar2 = null;
                if (yn4Var.getParentActivity() != null) {
                    df dfVar3 = new df(3, null, yn4Var.getParentActivity());
                    dfVar3.m0 = false;
                    dfVar3.show();
                    dfVar2 = dfVar3;
                }
                xad xadVar = new xad();
                xadVar.id = yn4Var.r.a;
                yn4Var.getConnectionsManager().sendRequest(xadVar, new k34(yn4Var, dfVar2, b2));
                break;
            case 3:
                yn4Var.E0();
                break;
        }
    }
}
