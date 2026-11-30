// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ykc implements View.OnApplyWindowInsetsListener {
    public a7d a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ qu7 c;

    public ykc(View view, qu7 qu7Var) {
        this.b = view;
        this.c = qu7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        a7d h = a7d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        qu7 qu7Var = this.c;
        if (i < 30) {
            zkc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return qu7Var.O(view, h).g();
            }
        }
        this.a = h;
        a7d O = qu7Var.O(view, h);
        if (i >= 30) {
            return O.g();
        }
        WeakHashMap weakHashMap = hlc.a;
        xkc.c(view);
        return O.g();
    }
}
