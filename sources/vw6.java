// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw6 implements fn9, ve {
    public final /* synthetic */ hx6 a;

    public /* synthetic */ vw6(hx6 hx6Var) {
        this.a = hx6Var;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        hx6 hx6Var = this.a;
        if ((i < hx6Var.H || i >= hx6Var.I) && (i < hx6Var.L || i >= hx6Var.M)) {
            return false;
        }
        ((ex6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        e3d e3dVar = new e3d();
        hx6 hx6Var = this.a;
        e3dVar.peer = hx6Var.getMessagesController().n1(-hx6Var.n);
        long j = hx6Var.f;
        if (j == hx6Var.getUserConfig().e()) {
            e3dVar.admin_id = hx6Var.getMessagesController().u1(hx6Var.getUserConfig().f());
        } else {
            e3dVar.admin_id = hx6Var.getMessagesController().s1(j);
        }
        hx6Var.g0 = true;
        hx6Var.getConnectionsManager().sendRequest(e3dVar, new sw6(hx6Var, (byte) 0));
    }
}
