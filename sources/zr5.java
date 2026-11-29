// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zr5 extends InputConnectionWrapper {
    public final /* synthetic */ bs5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr5(InputConnection inputConnection, bs5 bs5Var) {
        super(inputConnection, false);
        this.a = bs5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        dj4 dj4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            dj4Var = new dj4((Object) new cs5(inputContentInfo), (byte) 8);
        }
        if (this.a.b(dj4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
