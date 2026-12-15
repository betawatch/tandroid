// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ws1 extends ChatActivityEnterView {
    public int V7;
    public int W7;
    public int X7;
    public final /* synthetic */ gw1 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws1(gw1 gw1Var, Activity activity, mwa mwaVar, gw1 gw1Var2, boolean z, yxb yxbVar) {
        super(activity, mwaVar, gw1Var2, z, yxbVar);
        this.Y7 = gw1Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Q0(boolean z) {
        super.Q0(z);
        gw1 gw1Var = this.Y7;
        on1 on1Var = gw1Var.oc;
        if (on1Var != null) {
            bm.f3(on1Var);
            gw1Var.oc = null;
        }
    }

    public final void V2() {
        a aVar;
        f73 f73Var;
        f73 f73Var2;
        gw1 gw1Var = this.Y7;
        aVar = ((e) gw1Var).actionBar;
        final byte b = 0;
        if (aVar.C() || gw1Var.Y7()) {
            ValueAnimator valueAnimator = gw1Var.P9;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = gw1Var.O9;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            gw1Var.d0 = 0;
            this.c4 = false;
            return;
        }
        int backgroundTop = getBackgroundTop();
        int i = gw1Var.d0;
        final byte b2 = 1;
        if (i != 0 && backgroundTop != i && this.V7 == gw1Var.m1.getMeasuredHeight()) {
            int i2 = (this.I2 + gw1Var.d0) - backgroundTop;
            setAnimatedTop(i2);
            this.n2.invalidate();
            ValueAnimator valueAnimator3 = gw1Var.O9;
            if (valueAnimator3 != null) {
                valueAnimator3.removeAllListeners();
                gw1Var.O9.cancel();
            }
            View view = this.v2;
            if (view != null && view.getVisibility() == 0) {
                this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
            gw1Var.O9 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vs1
                public final /* synthetic */ ws1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    byte b3 = b;
                    ws1 ws1Var = this.b;
                    switch (b3) {
                        case 0:
                            gw1 gw1Var2 = ws1Var.Y7;
                            float floatValue = ((Float) valueAnimator4.getAnimatedValue()).floatValue();
                            ws1Var.setAnimatedTop((int) floatValue);
                            View view2 = ws1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                gw1Var2.K7();
                                gw1Var2.M7();
                            } else {
                                ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            ws1Var.n2.invalidate();
                            ws1Var.invalidate();
                            break;
                        default:
                            ws1Var.F0.setOffsetY(((Float) valueAnimator4.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            gw1Var.O9.addListener(new o91((Object) this, (byte) 8));
            gw1Var.O9.setDuration(G0());
            ValueAnimator valueAnimator4 = gw1Var.O9;
            f73 f73Var3 = cd2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (f73Var2 = this.G1) != null) {
                f73Var3 = f73Var2;
            }
            valueAnimator4.setInterpolator(f73Var3);
            gw1Var.O9.setStartDelay(getLineAnimationDelay());
            if (!gw1Var.N9) {
                gw1Var.O9.start();
            }
            gw1Var.K7();
            gw1Var.M7();
            gw1Var.d0 = 0;
        } else if (this.V7 != gw1Var.m1.getMeasuredHeight()) {
            gw1Var.d0 = 0;
        }
        if (this.c4) {
            float scrollY = (this.X7 - this.F0.getScrollY()) + (this.W7 - this.F0.getMeasuredHeight());
            az1 az1Var = this.F0;
            az1Var.setOffsetY(az1Var.getOffsetY() - scrollY);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vs1
                public final /* synthetic */ ws1 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator42) {
                    byte b3 = b2;
                    ws1 ws1Var = this.b;
                    switch (b3) {
                        case 0:
                            gw1 gw1Var2 = ws1Var.Y7;
                            float floatValue = ((Float) valueAnimator42.getAnimatedValue()).floatValue();
                            ws1Var.setAnimatedTop((int) floatValue);
                            View view2 = ws1Var.v2;
                            if (view2 == null || view2.getVisibility() != 0) {
                                gw1Var2.K7();
                                gw1Var2.M7();
                            } else {
                                ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + floatValue);
                            }
                            ws1Var.n2.invalidate();
                            ws1Var.invalidate();
                            break;
                        default:
                            ws1Var.F0.setOffsetY(((Float) valueAnimator42.getAnimatedValue()).floatValue());
                            break;
                    }
                }
            });
            ValueAnimator valueAnimator5 = gw1Var.P9;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            gw1Var.P9 = ofFloat2;
            ofFloat2.setDuration(G0());
            f73 f73Var4 = cd2.V;
            if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (f73Var = this.G1) != null) {
                f73Var4 = f73Var;
            }
            ofFloat2.setInterpolator(f73Var4);
            ofFloat2.setStartDelay(getLineAnimationDelay());
            ofFloat2.start();
            this.c4 = false;
        }
        this.V7 = gw1Var.m1.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        this.Y7.B5();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void g1(int i, int i2) {
        a aVar;
        a aVar2;
        gw1 gw1Var = this.Y7;
        if (gw1Var.a0 != null) {
            if (gw1Var.A0 != null) {
                if (gw1Var.gb > 0.0f) {
                    return;
                }
                aVar = ((e) gw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) gw1Var).actionBar;
                    if (aVar2.C()) {
                        return;
                    }
                }
            }
            this.c4 = true;
            this.W7 = this.F0.getMeasuredHeight();
            this.X7 = this.F0.getScrollY();
            gw1Var.m1.invalidate();
            gw1Var.d0 = gw1Var.a0.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1() {
        if (this.Y7.hb != null) {
            return;
        }
        super.n1();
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
        this.Y7.Rc();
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
        gw1 gw1Var = this.Y7;
        yvf yvfVar = gw1Var.Jd;
        boolean z = false;
        boolean z2 = i == 0;
        if (getMeasuredWidth() > 0 && !gw1Var.zd) {
            z = true;
        }
        yvfVar.s(1, z2, z);
        gw1Var.Rc();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean t1() {
        return this.Y7.f6;
    }
}
