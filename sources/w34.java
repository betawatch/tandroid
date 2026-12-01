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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class w34 extends oc9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ x34 c;

    /* JADX WARN: Multi-variable type inference failed */
    public w34(x34 x34Var, int i) {
        this.c = x34Var;
        this.a = i;
    }

    @Override // oc9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        l34 l34Var;
        int i2;
        final x34 x34Var = this.c;
        ObjectAnimator[] objectAnimatorArr = x34Var.S0;
        uc9 uc9Var = recyclerView.getLayoutManager().e;
        if (uc9Var != null && uc9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (x34Var.K0) {
                    x34Var.K0 = false;
                }
                if (b == 0) {
                    l34Var = x34Var.H0;
                } else if (b == 1) {
                    l34Var = x34Var.W;
                } else {
                    if (b != 2) {
                        ue6.j(mm9.j(b, "Unexpected argument: "));
                        return;
                    }
                    l34Var = x34Var.p0;
                }
                if (l34Var != null) {
                    l34Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (x34Var.U0 == null) {
                    q14 q14Var = new q14(x34Var, x34Var.d1, x34Var.u1.a(), x34Var.u1.f(), (byte) 0);
                    x34Var.U0 = q14Var;
                    q14Var.a();
                }
                x34Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = x34Var.R0;
            y24 y24Var = x34Var.u1;
            if ((y24Var == null || !y24Var.z()) && b != 0) {
                float O = gl.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    tb9 w = x34Var.w(b);
                    int M = gl.M(b == 1 ? 38.0f : 48.0f);
                    yc9 L = w.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / x34Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            x34Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = x34Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        x34Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        x34Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u04
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                x34.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (x34Var.K0) {
            x34Var.K0 = false;
        }
        this.b = false;
    }

    @Override // oc9
    public void b(RecyclerView recyclerView, int i, int i2) {
        x34 x34Var = this.c;
        byte b = this.a;
        x34Var.m(b);
        x34Var.o(b, i2);
        if (b == 0) {
            x34Var.n(false);
        } else if (b == 1) {
            x34Var.h(false);
        } else if (b == 2) {
            x34Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = x34Var.n;
        if (SystemClock.elapsedRealtime() - x34Var.D2 >= ViewConfiguration.getTapTimeout()) {
            x34Var.I += f;
            int M = x34Var.h.getCurrentItem() == 0 ? gl.M(38.0f) : gl.M(48.0f);
            float f2 = x34Var.I;
            if (f2 >= M) {
                x34Var.M(false);
                return;
            }
            if (f2 <= (-M)) {
                x34Var.M(true);
            } else {
                if ((frameLayout.getTag() != null || x34Var.I >= 0.0f) && (frameLayout.getTag() == null || x34Var.I <= 0.0f)) {
                    return;
                }
                x34Var.I = 0.0f;
            }
        }
    }
}
