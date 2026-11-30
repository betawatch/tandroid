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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class w24 extends da9 {
    public final byte a;
    public boolean b;
    public final /* synthetic */ x24 c;

    /* JADX WARN: Multi-variable type inference failed */
    public w24(x24 x24Var, int i) {
        this.c = x24Var;
        this.a = i;
    }

    @Override // da9
    public void a(RecyclerView recyclerView, int i) {
        ObjectAnimator objectAnimator;
        l24 l24Var;
        int i2;
        final x24 x24Var = this.c;
        ObjectAnimator[] objectAnimatorArr = x24Var.S0;
        ja9 ja9Var = recyclerView.getLayoutManager().e;
        if (ja9Var != null && ja9Var.e) {
            this.b = true;
            return;
        }
        final byte b = this.a;
        if (i != 0) {
            if (i == 1) {
                if (x24Var.K0) {
                    x24Var.K0 = false;
                }
                if (b == 0) {
                    l24Var = x24Var.H0;
                } else if (b == 1) {
                    l24Var = x24Var.W;
                } else {
                    if (b != 2) {
                        kr5.i(ck9.k(b, "Unexpected argument: "));
                        return;
                    }
                    l24Var = x24Var.p0;
                }
                if (l24Var != null) {
                    l24Var.a();
                }
                this.b = false;
            }
            if (!this.b && (objectAnimator = objectAnimatorArr[b]) != null && objectAnimator.isRunning()) {
                objectAnimatorArr[b].cancel();
            }
            if (b == 0) {
                if (x24Var.U0 == null) {
                    q04 q04Var = new q04(x24Var, x24Var.d1, x24Var.u1.a(), x24Var.u1.f(), (byte) 0);
                    x24Var.U0 = q04Var;
                    q04Var.a();
                }
                x24Var.U0.b();
                return;
            }
            return;
        }
        if (!this.b) {
            int[] iArr = x24Var.R0;
            y14 y14Var = x24Var.u1;
            if ((y14Var == null || !y14Var.z()) && b != 0) {
                float O = gl.O(b == 1 ? 36.0f : 48.0f);
                float f = iArr[b] / (-O);
                if (f <= 0.0f || f >= 1.0f) {
                    l99 w = x24Var.w(b);
                    int M = gl.M(b == 1 ? 38.0f : 48.0f);
                    na9 L = w.L(0);
                    if (L != null) {
                        int bottom = L.a.getBottom();
                        int i3 = iArr[b];
                        float f2 = (bottom - (M + i3)) / x24Var.c1;
                        if (f2 > 0.0f || f2 < 1.0f) {
                            x24Var.e(b, i3, f2 > 0.5f);
                        }
                    }
                } else {
                    HorizontalScrollView x = x24Var.x(b);
                    if (f > 0.5f) {
                        i2 = (int) (-Math.ceil(O));
                        x24Var.e(b, i2, false);
                    } else {
                        i2 = 0;
                    }
                    if (b == 1) {
                        x24Var.i(i2);
                    }
                    ObjectAnimator objectAnimator2 = objectAnimatorArr[b];
                    if (objectAnimator2 == null) {
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x, (Property<HorizontalScrollView, Float>) View.TRANSLATION_Y, x.getTranslationY(), i2);
                        objectAnimatorArr[b] = ofFloat;
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uz3
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                x24.this.R0[b] = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
        if (x24Var.K0) {
            x24Var.K0 = false;
        }
        this.b = false;
    }

    @Override // da9
    public void b(RecyclerView recyclerView, int i, int i2) {
        x24 x24Var = this.c;
        byte b = this.a;
        x24Var.m(b);
        x24Var.o(b, i2);
        if (b == 0) {
            x24Var.n(false);
        } else if (b == 1) {
            x24Var.h(false);
        } else if (b == 2) {
            x24Var.k(false);
        }
        if (this.b) {
            return;
        }
        float f = i2;
        FrameLayout frameLayout = x24Var.n;
        if (SystemClock.elapsedRealtime() - x24Var.D2 >= ViewConfiguration.getTapTimeout()) {
            x24Var.I += f;
            int M = x24Var.h.getCurrentItem() == 0 ? gl.M(38.0f) : gl.M(48.0f);
            float f2 = x24Var.I;
            if (f2 >= M) {
                x24Var.L(false);
                return;
            }
            if (f2 <= (-M)) {
                x24Var.L(true);
            } else {
                if ((frameLayout.getTag() != null || x24Var.I >= 0.0f) && (frameLayout.getTag() == null || x24Var.I <= 0.0f)) {
                    return;
                }
                x24Var.I = 0.0f;
            }
        }
    }
}
