// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xha extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return pl.X(LaunchActivity.H1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, uu5
    public final Activity getParentActivity() {
        Activity X = pl.X(a.b);
        return X == null ? LaunchActivity.H1 : X;
    }
}
