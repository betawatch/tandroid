// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zt5 extends InputConnectionWrapper {
    public final /* synthetic */ bu5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt5(InputConnection inputConnection, bu5 bu5Var) {
        super(inputConnection, false);
        this.a = bu5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        do4 do4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            do4Var = new do4((Object) new cu5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(do4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
