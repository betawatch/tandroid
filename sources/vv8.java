// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv8 b;

    public /* synthetic */ vv8(wv8 wv8Var, byte b) {
        this.a = b;
        this.b = wv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv8 wv8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = wv8Var.t0;
                jv8 jv8Var = profileActivity.T5;
                if (jv8Var != null) {
                    jv8Var.dismiss();
                    profileActivity.T5 = null;
                    break;
                }
                break;
            default:
                try {
                    tb9 currentListView = wv8Var.n0.O.getCurrentListView();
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
