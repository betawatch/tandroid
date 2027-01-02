// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vpf implements View.OnApplyWindowInsetsListener {
    public mbg a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ vu7 c;

    public vpf(View view, vu7 vu7Var) {
        this.b = view;
        this.c = vu7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        mbg h = mbg.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        vu7 vu7Var = this.c;
        if (i < 30) {
            wpf.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return vu7Var.r2(view, h).g();
            }
        }
        this.a = h;
        mbg r2 = vu7Var.r2(view, h);
        if (i >= 30) {
            return r2.g();
        }
        WeakHashMap weakHashMap = eqf.a;
        upf.c(view);
        return r2.g();
    }
}
