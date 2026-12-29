// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ww5 extends InputConnectionWrapper {
    public final /* synthetic */ yw5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww5(InputConnection inputConnection, yw5 yw5Var) {
        super(inputConnection, false);
        this.a = yw5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        nk4 nk4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            nk4Var = new nk4(new zw5(inputContentInfo));
        }
        if (this.a.b(nk4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
