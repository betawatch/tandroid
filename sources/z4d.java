// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z4d implements View.OnApplyWindowInsetsListener {
    public final r4d a;
    public t5d b;

    public z4d(FrameLayout frameLayout, r4d r4dVar) {
        t5d t5dVar;
        this.a = r4dVar;
        WeakHashMap weakHashMap = lkc.a;
        t5d a = ekc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            t5dVar = (i >= 34 ? new i5d(a) : i >= 30 ? new h5d(a) : i >= 29 ? new g5d(a) : new f5d(a)).b();
        } else {
            t5dVar = null;
        }
        this.b = t5dVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = t5d.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        t5d h = t5d.h(view, windowInsets);
        q5d q5dVar = h.a;
        t5d t5dVar = this.b;
        if (t5dVar == null) {
            WeakHashMap weakHashMap = lkc.a;
            t5dVar = ekc.a(view);
            this.b = t5dVar;
        }
        if (t5dVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            r4d i = a5d.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                t5d t5dVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    gs5 f = q5dVar.f(i2);
                    gs5 f2 = t5dVar2.a.f(i2);
                    int i3 = f.a;
                    int i4 = f.d;
                    int i5 = f.c;
                    int i6 = f.b;
                    int i7 = f2.a;
                    int i8 = f2.d;
                    int i9 = f2.c;
                    int i10 = f2.b;
                    if (i3 > i7 || i6 > i10 || i5 > i9 || i4 > i8) {
                        iArr = iArr2;
                        z = true;
                    } else {
                        iArr = iArr2;
                        z = false;
                    }
                    if (z != (i3 < i7 || i6 < i10 || i5 < i9 || i4 < i8)) {
                        if (z) {
                            iArr[0] = iArr[0] | i2;
                        } else {
                            iArr3[0] = iArr3[0] | i2;
                        }
                    }
                    i2 <<= 1;
                    iArr2 = iArr;
                }
                boolean z2 = false;
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = h;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    t5d t5dVar3 = this.b;
                    e5d e5dVar = new e5d(i13, (i11 & 8) != 0 ? a5d.e : (i12 & 8) != 0 ? a5d.f : (i11 & 519) != 0 ? a5d.g : (i12 & 519) != 0 ? a5d.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    e5dVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(e5dVar.a.a());
                    gs5 f3 = q5dVar.f(i13);
                    gs5 f4 = t5dVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    ufb ufbVar = new ufb(gs5.b(min, min2, min3, Math.min(i18, i19)), gs5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), z2, (byte) 7);
                    a5d.f(view, h, false);
                    duration.addUpdateListener(new y4d(e5dVar, h, t5dVar3, i13, view));
                    duration.addListener(new gg8((Object) e5dVar, view, (byte) 25));
                    uz1 uz1Var = new uz1(view, e5dVar, ufbVar, duration);
                    if (view != null) {
                        vv7 vv7Var = new vv7(view, uz1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(vv7Var);
                        view.addOnAttachStateChangeListener(vv7Var);
                    } else {
                        w3d.j("view == null");
                    }
                    this.b = h;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
