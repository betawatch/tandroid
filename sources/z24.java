// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class z24 extends kb9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ a34 c;

    /* JADX WARN: Multi-variable type inference failed */
    public z24(a34 a34Var, int i) {
        this.c = a34Var;
        this.a = i;
    }

    @Override // kb9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        o24 o24Var;
        int i2;
        final a34 a34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = a34Var.S0;
        qb9 qb9Var = recyclerView.getLayoutManager().e;
        if (qb9Var != null && qb9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (a34Var.K0) {
                    a34Var.K0 = false;
                }
                if (b == 0) {
                    o24Var = a34Var.H0;
                } else if (b == 1) {
                    o24Var = a34Var.W;
                } else {
                    if (b != 2) {
                        wd6.i(jl9.j(b, "Unexpected argument: "));
                        return;
                    }
                    o24Var = a34Var.p0;
                }
                if (o24Var != null) {
                    o24Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (a34Var.U0 == null) {
                    t04 t04Var = new t04(a34Var, a34Var.d1, a34Var.u1.a(), a34Var.u1.f(), (byte) 0);
                    a34Var.U0 = t04Var;
                    t04Var.a();
                }
                a34Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = a34Var.R0;
            b24 b24Var = a34Var.u1;
            if ((b24Var == null || !b24Var.z()) && b != 0) {
                float O = hl.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    ra9 v = a34Var.v(b);
                    int M = hl.M(b == 1 ? 38.0f : 48.0f);
                    ub9 L = v.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / a34Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            a34Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView w = a34Var.w(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        a34Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        a34Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, w.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xz3
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                a34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            }
                        });
                        objectAnimatorArr[b].setDuration(200L);
                    } else {
                        objectAnimator2.setFloatValues(w.getTranslationY(), i2);
                    }
                    objectAnimatorArr[b].start();
                }
            }
        }
        if (a34Var.K0) {
            a34Var.K0 = false;
        }
        this.b = false;
    }

    @Override // kb9
    public void b(RecyclerView recyclerView, int i, int i2) {
        a34 a34Var = this.c;
        byte b = this.a;
        a34Var.m(b);
        a34Var.o(b, i2);
        if (b == 0) {
            a34Var.n(false);
        } else if (b == 1) {
            a34Var.h(false);
        } else if (b == 2) {
            a34Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = a34Var.n;
        if (SystemClock.elapsedRealtime() - a34Var.D2 >= ViewConfiguration.getTapTimeout()) {
            a34Var.I += f;
            int M = a34Var.h.getCurrentItem() == 0 ? hl.M(38.0f) : hl.M(48.0f);
            float f2 = a34Var.I;
            if (f2 >= M) {
                a34Var.L(false);
                return;
            }
            if (f2 <= (-M)) {
                a34Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || a34Var.I >= 0.0f) && (frameLayout.getTag() == null || a34Var.I <= 0.0f)) {
                    return;
                }
                a34Var.I = 0.0f;
            }
        }
    }
}
