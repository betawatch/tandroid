// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vla extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return bm.X(LaunchActivity.I1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, kx5
    public final Activity getParentActivity() {
        Activity X = bm.X(a.b);
        return X == null ? LaunchActivity.I1 : X;
    }
}
