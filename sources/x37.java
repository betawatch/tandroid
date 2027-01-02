// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x37 extends a96 implements i37 {
    public static final Method X;
    public yhg W;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // i37
    public final void L(f37 f37Var, j37 j37Var) {
        yhg yhgVar = this.W;
        if (yhgVar != null) {
            yhgVar.L(f37Var, j37Var);
        }
    }

    @Override // i37
    public final void h(f37 f37Var, j37 j37Var) {
        yhg yhgVar = this.W;
        if (yhgVar != null) {
            yhgVar.h(f37Var, j37Var);
        }
    }

    @Override // a96
    public final ls3 p(Context context, boolean z) {
        w37 w37Var = new w37(context, z);
        w37Var.setHoverListener(this);
        return w37Var;
    }
}
