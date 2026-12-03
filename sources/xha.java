// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
