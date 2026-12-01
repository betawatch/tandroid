// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
