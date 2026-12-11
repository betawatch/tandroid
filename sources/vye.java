// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class vye {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, sv5 sv5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new qv5(inputConnection, sv5Var) : ex3.a(editorInfo).length == 0 ? inputConnection : new rv5(inputConnection, sv5Var);
        }
        t8d.i("editorInfo must be non-null");
        return null;
    }
}
