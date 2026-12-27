// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw6 implements eo9, ve {
    public final /* synthetic */ jx6 a;

    public /* synthetic */ xw6(jx6 jx6Var) {
        this.a = jx6Var;
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        jx6 jx6Var = this.a;
        if ((i < jx6Var.H || i >= jx6Var.I) && (i < jx6Var.L || i >= jx6Var.M)) {
            return false;
        }
        ((gx6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        m4d m4dVar = new m4d();
        jx6 jx6Var = this.a;
        m4dVar.peer = jx6Var.getMessagesController().n1(-jx6Var.n);
        long j = jx6Var.f;
        if (j == jx6Var.getUserConfig().e()) {
            m4dVar.admin_id = jx6Var.getMessagesController().u1(jx6Var.getUserConfig().f());
        } else {
            m4dVar.admin_id = jx6Var.getMessagesController().s1(j);
        }
        jx6Var.g0 = true;
        jx6Var.getConnectionsManager().sendRequest(m4dVar, new uw6(jx6Var, (byte) 0));
    }
}
