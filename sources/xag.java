// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xag extends abg {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final pa4 f = new pa4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, bbg bbgVar) {
        oag i = i(view);
        if (i != null) {
            i.b(bbgVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), bbgVar);
            }
        }
    }

    public static void f(View view, bbg bbgVar, qbg qbgVar, boolean z) {
        oag i = i(view);
        if (i != null) {
            i.a = qbgVar;
            if (!z) {
                i.c(bbgVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), bbgVar, qbgVar, z);
            }
        }
    }

    public static void g(View view, qbg qbgVar, List list) {
        oag i = i(view);
        if (i != null) {
            i.d(qbgVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), qbgVar, list);
            }
        }
    }

    public static void h(View view, bbg bbgVar, xc9 xc9Var) {
        oag i = i(view);
        if (i != null) {
            i.e(bbgVar, xc9Var);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), bbgVar, xc9Var);
            }
        }
    }

    public static oag i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof wag) {
            return ((wag) tag).a;
        }
        return null;
    }
}
