// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class z9d implements View.OnApplyWindowInsetsListener {
    public final r9d a;
    public tad b;

    public z9d(FrameLayout frameLayout, r9d r9dVar) {
        tad tadVar;
        this.a = r9dVar;
        WeakHashMap weakHashMap = zoc.a;
        tad a = soc.a(frameLayout);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            tadVar = (i >= 34 ? new iad(a) : i >= 30 ? new had(a) : i >= 29 ? new gad(a) : new fad(a)).b();
        } else {
            tadVar = null;
        }
        this.b = tadVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = tad.h(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        tad h = tad.h(view, windowInsets);
        qad qadVar = h.a;
        tad tadVar = this.b;
        if (tadVar == null) {
            WeakHashMap weakHashMap = zoc.a;
            tadVar = soc.a(view);
            this.b = tadVar;
        }
        if (tadVar == null) {
            this.b = h;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            r9d i = aad.i(view);
            if (i == null || !Objects.equals(i.a, h)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                tad tadVar2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    nu5 f = qadVar.f(i2);
                    nu5 f2 = tadVar2.a.f(i2);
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
                    tad tadVar3 = this.b;
                    ead eadVar = new ead(i13, (i11 & 8) != 0 ? aad.e : (i12 & 8) != 0 ? aad.f : (i11 & 519) != 0 ? aad.g : (i12 & 519) != 0 ? aad.h : null, (i13 & 8) != 0 ? 160L : 250L);
                    eadVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(eadVar.a.a());
                    nu5 f3 = qadVar.f(i13);
                    nu5 f4 = tadVar3.a.f(i13);
                    int min = Math.min(f3.a, f4.a);
                    int i14 = f3.b;
                    int i15 = f4.b;
                    int min2 = Math.min(i14, i15);
                    int i16 = f3.c;
                    int i17 = f4.c;
                    int min3 = Math.min(i16, i17);
                    int i18 = f3.d;
                    int i19 = f4.d;
                    wqb wqbVar = new wqb(nu5.b(min, min2, min3, Math.min(i18, i19)), nu5.b(Math.max(f3.a, f4.a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)), z2, (byte) 5);
                    aad.f(view, eadVar, h, false);
                    duration.addUpdateListener(new y9d(eadVar, h, tadVar3, i13, view));
                    duration.addListener(new ik8((Object) eadVar, view, (byte) 25));
                    ee1 ee1Var = new ee1(view, eadVar, wqbVar, duration, (byte) 1);
                    if (view != null) {
                        wz7 wz7Var = new wz7(view, ee1Var);
                        view.getViewTreeObserver().addOnPreDrawListener(wz7Var);
                        view.addOnAttachStateChangeListener(wz7Var);
                    } else {
                        b8d.i("view == null");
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
