// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xpd implements View.OnApplyWindowInsetsListener {
    public final ppd a;
    public rqd b;

    public xpd(FrameLayout frameLayout, ppd ppdVar) {
        rqd rqdVar;
        this.a = ppdVar;
        WeakHashMap weakHashMap = m4d.a;
        rqd a = f4d.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            rqdVar = (i >= 34 ? new gqd(a) : i >= 30 ? new fqd(a) : i >= 29 ? new eqd(a) : new dqd(a)).b();
        } else {
            rqdVar = null;
        }
        this.b = rqdVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = rqd.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        rqd h = rqd.h(view, windowInsets);
        oqd oqdVar = h.a;
        rqd rqdVar = this.b;
        if (rqdVar == null) {
            WeakHashMap weakHashMap = m4d.a;
            rqdVar = f4d.a(view);
            this.b = rqdVar;
        }
        if (rqdVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            ppd i = ypd.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                rqd rqdVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    b36 f = oqdVar.f(i2);
                    b36 f2 = rqdVar2.a.f(i2);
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
                int i11 = iArr2[0];
                int i12 = iArr3[0];
                int i13 = i11 | i12;
                if (i13 == 0) {
                    this.b = h;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    rqd rqdVar3 = this.b;
                    cqd cqdVar = new cqd(i13, (i11 & 8) != 0 ? ypd.e : (i12 & 8) != 0 ? ypd.f : (i11 & 519) != 0 ? ypd.g : (i12 & 519) != 0 ? ypd.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    cqdVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(cqdVar.a.a());
                    b36 f3 = oqdVar.f(i13);
                    b36 f4 = rqdVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    e6b e6bVar = new e6b(b36.b(min, min2, min3, Math.min(i18, i19)), b36.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), (byte) 9);
                    ypd.f(view, cqdVar, h, false);
                    duration.addUpdateListener(new wpd(cqdVar, h, rqdVar3, i13, view));
                    duration.addListener(new fh8((Object) cqdVar, view, (byte) 27));
                    ig1 ig1Var = new ig1(view, cqdVar, e6bVar, duration, (byte) 1);
                    if (view != null) {
                        ga8 ga8Var = new ga8(view, ig1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(ga8Var);
                        view.addOnAttachStateChangeListener(ga8Var);
                    } else {
                        uod.j("view == null");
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
