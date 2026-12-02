// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv8 b;

    public /* synthetic */ wv8(xv8 xv8Var, byte b) {
        this.a = b;
        this.b = xv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xv8 xv8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = xv8Var.t0;
                kv8 kv8Var = profileActivity.T5;
                if (kv8Var != null) {
                    kv8Var.dismiss();
                    profileActivity.T5 = null;
                    break;
                }
                break;
            default:
                try {
                    ub9 currentListView = xv8Var.n0.O.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
        }
    }
}
