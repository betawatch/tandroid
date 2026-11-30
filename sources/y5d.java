// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class y5d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public a7d a;
    public final FrameLayout b;
    public int c;
    public final gc9 d = new gc9(0, false);

    public y5d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = hlc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            j6d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = h6d.e;
        View.OnApplyWindowInsetsListener g6dVar = new g6d(frameLayout, this);
        frameLayout.setTag(R.id.tag_window_insets_animation_callback, g6dVar);
        if (frameLayout.getTag(R.id.tag_compat_insets_dispatch) == null && frameLayout.getTag(R.id.tag_on_apply_window_listener) == null) {
            frameLayout.setOnApplyWindowInsetsListener(g6dVar);
        }
    }

    public static a7d a(a7d a7dVar, View view, View view2) {
        if (view == null || view2 == null || a7dVar == null) {
            return null;
        }
        RectF rectF = e;
        if (!xmc.c(view, view2, rectF)) {
            return null;
        }
        Rect rect = f;
        rectF.round(rect);
        int i = rect.left;
        int i2 = rect.top;
        int width = view2.getWidth() - rect.right;
        int height = view2.getHeight() - rect.bottom;
        if (i == 0 && i2 == 0 && width == 0 && height == 0) {
            return a7dVar;
        }
        return a7dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
    }

    public final void b() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((x5d) it.next()).O();
            }
        }
    }

    public final void c(a7d a7dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((l6d) it.next()).a.c();
        }
        if (uxd.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                x5d x5dVar = (x5d) it2.next();
                a7d a = a(a7dVar, x5dVar.Q(), this.b);
                if (a != null) {
                    x5dVar.o(a);
                }
            }
        }
    }
}
