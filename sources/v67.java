// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class v67 extends qb6 implements g67 {
    public static final Method U;
    public ls9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // g67
    public final void g(d67 d67Var, h67 h67Var) {
        ls9 ls9Var = this.T;
        if (ls9Var != null) {
            ls9Var.g(d67Var, h67Var);
        }
    }

    @Override // g67
    public final void o(d67 d67Var, h67 h67Var) {
        ls9 ls9Var = this.T;
        if (ls9Var != null) {
            ls9Var.o(d67Var, h67Var);
        }
    }

    @Override // qb6
    public final wt3 q(Context context, boolean z) {
        u67 u67Var = new u67(context, z);
        u67Var.setHoverListener(this);
        return u67Var;
    }
}
