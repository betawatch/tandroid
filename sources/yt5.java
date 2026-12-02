// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yt5 extends InputConnectionWrapper {
    public final /* synthetic */ au5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt5(InputConnection inputConnection, au5 au5Var) {
        super(inputConnection, false);
        this.a = au5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        co4 co4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            co4Var = new co4((Object) new bu5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(co4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
