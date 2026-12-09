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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class z44 extends yf9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ a54 c;

    /* JADX WARN: Multi-variable type inference failed */
    public z44(a54 a54Var, int i) {
        this.c = a54Var;
        this.a = i;
    }

    @Override // yf9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        o44 o44Var;
        int i2;
        final a54 a54Var = this.c;
        ObjectAnimator[] objectAnimatorArr = a54Var.S0;
        eg9 eg9Var = recyclerView.getLayoutManager().e;
        if (eg9Var != null && eg9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (a54Var.K0) {
                    a54Var.K0 = false;
                }
                if (b == 0) {
                    o44Var = a54Var.H0;
                } else if (b == 1) {
                    o44Var = a54Var.W;
                } else {
                    if (b != 2) {
                        jh6.j(op9.k(b, "Unexpected argument: "));
                        return;
                    }
                    o44Var = a54Var.p0;
                }
                if (o44Var != null) {
                    o44Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (a54Var.U0 == null) {
                    t24 t24Var = new t24(a54Var, a54Var.d1, a54Var.u1.a(), a54Var.u1.f(), (byte) 0);
                    a54Var.U0 = t24Var;
                    t24Var.a();
                }
                a54Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = a54Var.R0;
            b44 b44Var = a54Var.u1;
            if ((b44Var == null || !b44Var.z()) && b != 0) {
                float O = bm.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    hf9 w = a54Var.w(b);
                    int M = bm.M(b == 1 ? 38.0f : 48.0f);
                    ig9 L = w.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / a54Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            a54Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = a54Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        a54Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        a54Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: y14
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                a54.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (a54Var.K0) {
            a54Var.K0 = false;
        }
        this.b = false;
    }

    @Override // yf9
    public void b(RecyclerView recyclerView, int i, int i2) {
        a54 a54Var = this.c;
        byte b = this.a;
        a54Var.m(b);
        a54Var.o(b, i2);
        if (b == 0) {
            a54Var.n(false);
        } else if (b == 1) {
            a54Var.h(false);
        } else if (b == 2) {
            a54Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = a54Var.n;
        if (SystemClock.elapsedRealtime() - a54Var.D2 >= ViewConfiguration.getTapTimeout()) {
            a54Var.I += f;
            int M = a54Var.h.getCurrentItem() == 0 ? bm.M(38.0f) : bm.M(48.0f);
            float f2 = a54Var.I;
            if (f2 >= M) {
                a54Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                a54Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || a54Var.I >= 0.0f) && (frameLayout.getTag() == null || a54Var.I <= 0.0f)) {
                    return;
                }
                a54Var.I = 0.0f;
            }
        }
    }
}
