// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm4 implements ve, eo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn4 b;

    public /* synthetic */ xm4(zn4 zn4Var, byte b) {
        this.a = b;
        this.b = zn4Var;
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        zn4 zn4Var = this.b;
        rn4 rn4Var = (rn4) zn4Var.T.get(i);
        if (rn4Var == null || !(view instanceof jfe)) {
            return false;
        }
        jfe jfeVar = (jfe) view;
        zn4Var.J0(rn4Var, jfeVar.getName(), jfeVar.getCurrentObject(), rn4Var.g);
        return true;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        zn4 zn4Var = this.b;
        switch (b) {
            case 0:
                zn4Var.E0();
                break;
            case 1:
            default:
                zn4Var.finishFragment();
                break;
            case 2:
                byte b2 = 3;
                df dfVar2 = null;
                if (zn4Var.getParentActivity() != null) {
                    df dfVar3 = new df(3, null, zn4Var.getParentActivity());
                    dfVar3.m0 = false;
                    dfVar3.show();
                    dfVar2 = dfVar3;
                }
                hcd hcdVar = new hcd();
                hcdVar.id = zn4Var.r.a;
                zn4Var.getConnectionsManager().sendRequest(hcdVar, new l34(zn4Var, dfVar2, b2));
                break;
            case 3:
                zn4Var.E0();
                break;
        }
    }
}
