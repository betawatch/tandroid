// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xea extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final Context getContext() {
        return gl.X(LaunchActivity.H1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.ui.ActionBar.e, yr5
    public final Activity getParentActivity() {
        Activity X = gl.X(a.b);
        return X == null ? LaunchActivity.H1 : X;
    }
}
