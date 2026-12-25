// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class wcf {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, q26 q26Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new o26(inputConnection, q26Var) : t14.a(editorInfo).length == 0 ? inputConnection : new p26(inputConnection, q26Var);
        }
        pod.j("editorInfo must be non-null");
        return null;
    }
}
