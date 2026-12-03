// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xha extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return ol.X(LaunchActivity.H1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, tu5
    public final Activity getParentActivity() {
        Activity X = ol.X(a.b);
        return X == null ? LaunchActivity.H1 : X;
    }
}
