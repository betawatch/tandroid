// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wpf implements View.OnApplyWindowInsetsListener {
    public qbg a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ lx7 c;

    public wpf(View view, lx7 lx7Var) {
        this.b = view;
        this.c = lx7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        qbg h = qbg.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        lx7 lx7Var = this.c;
        if (i < 30) {
            xpf.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return lx7Var.V0(view, h).g();
            }
        }
        this.a = h;
        qbg V0 = lx7Var.V0(view, h);
        if (i >= 30) {
            return V0.g();
        }
        WeakHashMap weakHashMap = fqf.a;
        vpf.c(view);
        return V0.g();
    }
}
