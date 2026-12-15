// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class z0f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, pw5 pw5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new nw5(inputConnection, pw5Var) : ux3.a(editorInfo).length == 0 ? inputConnection : new ow5(inputConnection, pw5Var);
        }
        xad.f("editorInfo must be non-null");
        return null;
    }
}
