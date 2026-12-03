// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xt5 extends InputConnectionWrapper {
    public final /* synthetic */ zt5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt5(InputConnection inputConnection, zt5 zt5Var) {
        super(inputConnection, false);
        this.a = zt5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        bo4 bo4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            bo4Var = new bo4((Object) new au5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(bo4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
