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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class x44 extends pf9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ y44 c;

    /* JADX WARN: Multi-variable type inference failed */
    public x44(y44 y44Var, int i) {
        this.c = y44Var;
        this.a = i;
    }

    @Override // pf9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        m44 m44Var;
        int i2;
        final y44 y44Var = this.c;
        ObjectAnimator[] objectAnimatorArr = y44Var.S0;
        vf9 vf9Var = recyclerView.getLayoutManager().e;
        if (vf9Var != null && vf9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (y44Var.K0) {
                    y44Var.K0 = false;
                }
                if (b == 0) {
                    m44Var = y44Var.H0;
                } else if (b == 1) {
                    m44Var = y44Var.W;
                } else {
                    if (b != 2) {
                        ih6.i(gp9.k(b, "Unexpected argument: "));
                        return;
                    }
                    m44Var = y44Var.p0;
                }
                if (m44Var != null) {
                    m44Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (y44Var.U0 == null) {
                    r24 r24Var = new r24(y44Var, y44Var.d1, y44Var.u1.a(), y44Var.u1.f(), (byte) 0);
                    y44Var.U0 = r24Var;
                    r24Var.a();
                }
                y44Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = y44Var.R0;
            z34 z34Var = y44Var.u1;
            if ((z34Var == null || !z34Var.z()) && b != 0) {
                float O = am.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    ye9 w = y44Var.w(b);
                    int M = am.M(b == 1 ? 38.0f : 48.0f);
                    zf9 L = w.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / y44Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            y44Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = y44Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        y44Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        y44Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w14
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                y44.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            }
                        });
                        objectAnimatorArr[b].setDuration(200L);
                    } else {
                        objectAnimator2.setFloatValues(x.getTranslationY(), i2);
                    }
                    objectAnimatorArr[b].start();
                }
            }
        }
        if (y44Var.K0) {
            y44Var.K0 = false;
        }
        this.b = false;
    }

    @Override // pf9
    public void b(RecyclerView recyclerView, int i, int i2) {
        y44 y44Var = this.c;
        byte b = this.a;
        y44Var.m(b);
        y44Var.o(b, i2);
        if (b == 0) {
            y44Var.n(false);
        } else if (b == 1) {
            y44Var.h(false);
        } else if (b == 2) {
            y44Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = y44Var.n;
        if (SystemClock.elapsedRealtime() - y44Var.D2 >= ViewConfiguration.getTapTimeout()) {
            y44Var.I += f;
            int M = y44Var.h.getCurrentItem() == 0 ? am.M(38.0f) : am.M(48.0f);
            float f2 = y44Var.I;
            if (f2 >= M) {
                y44Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                y44Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || y44Var.I >= 0.0f) && (frameLayout.getTag() == null || y44Var.I <= 0.0f)) {
                    return;
                }
                y44Var.I = 0.0f;
            }
        }
    }
}
