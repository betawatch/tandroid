// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xr1 extends ChatActivityEnterView {
    public int A9;
    public int B9;
    public int C9;
    public final /* synthetic */ wu1 D9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr1(wu1 wu1Var, Activity activity, cqa cqaVar, wu1 wu1Var2, boolean z, wue wueVar) {
        super(activity, cqaVar, wu1Var2, z, wueVar);
        this.D9 = wu1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean B1() {
        return this.D9.k6;
    }

    public final void C3() {
        a aVar;
        t43 t43Var;
        t43 t43Var2;
        wu1 wu1Var = this.D9;
        aVar = ((e) wu1Var).actionBar;
        final byte b = 0;
        if (aVar.D() || wu1Var.m8()) {
            ValueAnimator valueAnimator = wu1Var.W9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = wu1Var.V9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            wu1Var.h0 = 0;
            this.f4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = wu1Var.h0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.A9 == wu1Var.q1.getMeasuredHeight()) {
            int i2 = (this.L2 + wu1Var.h0) - backgroundTop;
            setAnimatedTop(i2);
            this.q2.invalidate();
            ValueAnimator valueAnimator3 = wu1Var.V9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                wu1Var.V9.cancel();
            }
            View view = this.y2;
            if (view != null && view.getVisibility() == 0) {
                this.y2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.y2.getLayoutParams().height) + this.L2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            wu1Var.V9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wr1
                public final /* synthetic */ xr1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    xr1 xr1Var = this.b;
                    switch (b3) {
                        case 0:
                            wu1 wu1Var2 = xr1Var.D9;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            xr1Var.setAnimatedTop((int) floatValue);
                            View view2 = xr1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                wu1Var2.W7();
                                wu1Var2.Y7();
                            } else {
                                xr1Var.y2.setTranslationY(((1.0f - xr1Var.getTopViewEnterProgress()) * xr1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            xr1Var.q2.invalidate();
                            xr1Var.invalidate();
                            break;
                        default:
                            xr1Var.I0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            wu1Var.V9.addListener(new hz0(this, (byte) 9));
            wu1Var.V9.setDuration(J0());
            ValueAnimator valueAnimator4 = wu1Var.V9;
            t43 t43Var3 = jb2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (t43Var2 = this.J1) != null) {
                t43Var3 = t43Var2;
            }
            valueAnimator4.setInterpolator(t43Var3);
            wu1Var.V9.setStartDelay(getLineAnimationDelay());
            if (!wu1Var.U9) {
                wu1Var.V9.start();
            }
            wu1Var.W7();
            wu1Var.Y7();
            wu1Var.h0 = 0;
        } else if (this.A9 != wu1Var.q1.getMeasuredHeight()) {
            wu1Var.h0 = 0;
        }
        if (this.f4) {
            float scrollY = (this.C9 - this.I0.getScrollY()) + (this.B9 - this.I0.getMeasuredHeight());
            ux1 ux1Var = this.I0;
            ux1Var.setOffsetY(ux1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.I0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wr1
                public final /* synthetic */ xr1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    xr1 xr1Var = this.b;
                    switch (b3) {
                        case 0:
                            wu1 wu1Var2 = xr1Var.D9;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            xr1Var.setAnimatedTop((int) floatValue);
                            View view2 = xr1Var.y2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                wu1Var2.W7();
                                wu1Var2.Y7();
                            } else {
                                xr1Var.y2.setTranslationY(((1.0f - xr1Var.getTopViewEnterProgress()) * xr1Var.y2.getLayoutParams().height) + floatValue);
                            }
                            xr1Var.q2.invalidate();
                            xr1Var.invalidate();
                            break;
                        default:
                            xr1Var.I0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = wu1Var.W9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            wu1Var.W9 = ofFloat2;
            ofFloat2.setDuration(J0());
            t43 t43Var4 = jb2.V;
            if (this.I1 > 0 && SystemClock.uptimeMillis() < this.I1 && (t43Var = this.J1) != null) {
                t43Var4 = t43Var;
            }
            ofFloat2.setInterpolator(t43Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.f4 = false;
        }
        this.A9 = wu1Var.q1.getMeasuredHeight();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void V0(boolean z) {
        super.V0(z);
        wu1 wu1Var = this.D9;
        om1 om1Var = wu1Var.vc;
        if (om1Var != null) {
            pm.h3(om1Var);
            wu1Var.vc = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void m1(float f) {
        this.D9.J5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void o1(int i, int i2) {
        a aVar;
        a aVar2;
        wu1 wu1Var = this.D9;
        if (wu1Var.e0 != null) {
            if (wu1Var.E0 != null) {
                if (wu1Var.nb > 0.0f) {
                    return;
                }
                aVar = ((e) wu1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) wu1Var).actionBar;
                    if (aVar2.D()) {
                        return;
                    }
                }
            }
            this.f4 = true;
            this.B9 = this.I0.getMeasuredHeight();
            this.C9 = this.I0.getScrollY();
            wu1Var.q1.invalidate();
            wu1Var.h0 = wu1Var.e0.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.D9.ld();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        wu1 wu1Var = this.D9;
        nti ntiVar = wu1Var.Sd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !wu1Var.Id) {
            z = true;
        }
        ntiVar.s(1, z2, z);
        wu1Var.ld();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void v1() {
        if (this.D9.ob != null) {
            return;
        }
        super.v1();
    }
}
