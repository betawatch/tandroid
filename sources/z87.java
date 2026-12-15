// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z87 extends ge6 implements k87 {
    public static final Method U;
    public vv9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // k87
    public final void j(h87 h87Var, l87 l87Var) {
        vv9 vv9Var = this.T;
        if (vv9Var != null) {
            vv9Var.j(h87Var, l87Var);
        }
    }

    @Override // ge6
    public final su3 p(Context context, boolean z) {
        y87 y87Var = new y87(context, z);
        y87Var.setHoverListener(this);
        return y87Var;
    }

    @Override // k87
    public final void t(h87 h87Var, l87 l87Var) {
        vv9 vv9Var = this.T;
        if (vv9Var != null) {
            vv9Var.t(h87Var, l87Var);
        }
    }
}
