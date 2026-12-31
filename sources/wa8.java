// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.TextPaint;
import android.view.Menu;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wa8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final /* synthetic */ xb8 E9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa8(xb8 xb8Var, Activity activity, xb8 xb8Var2, vv0 vv0Var) {
        super(activity, xb8Var2, null, true, vv0Var);
        this.E9 = xb8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C3() {
        boolean z;
        rw1 rw1Var;
        xb8 xb8Var = this.E9;
        boolean z2 = xb8Var.k2;
        if (!xb8Var.F1.d1()) {
            wa8 wa8Var = xb8Var.F1;
            if ((wa8Var.c3 || wa8Var.g5 <= 0.0f) && ((rw1Var = this.i1) == null || rw1Var.getVisibility() != 0)) {
                z = false;
                xb8Var.k2 = z;
                if (z2 == z) {
                    if (xb8Var.o1) {
                        efb efbVar = ((web) xb8Var.u1).d;
                        efbVar.L0 = z;
                        efbVar.U();
                    }
                    invalidate();
                    xb8Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        xb8Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        wu1.M6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean L1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            v1();
            return false;
        }
        xb8 xb8Var = this.E9;
        if (!xb8Var.s1.f) {
            return super.L1();
        }
        long j = xb8Var.o3;
        messageMinPrice = xb8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence k0 = z77.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = gg7.w1(xb8Var.g2).Z3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                pm.F3(3.5f, numberTextView, null);
                try {
                    this.f0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!xb8Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((pn[]) spannable.getSpans(0, k0.length(), pn.class)).length + ((tx3[]) spannable.getSpans(0, k0.length(), tx3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > pj5.b(xb8Var.g2, i2, 2) || k0.length() > pj5.b(xb8Var.g2, i2, 1)) {
                xb8Var.B0();
                return false;
            }
        }
        xb8Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        pm.x1(this);
        xb8Var.o3 = 0L;
        xb8Var.b0(true);
        R(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void L2(int i, boolean z) {
        super.L2(i, z);
        C3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean M1(boolean z, int i, int i2, long j, boolean z2) {
        xb8 xb8Var = this.E9;
        if (!gg7.w1(xb8Var.g2).B2()) {
            return super.M1(z, i, i2, j, z2);
        }
        rzg.b(xb8Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Q2(boolean z) {
        xb8 xb8Var = this.E9;
        R2(xb8Var.j1 || xb8Var.k1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Z1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.E9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.Z1(f, f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = pm.P;
        float width = getWidth();
        xb8 xb8Var = this.E9;
        rectF.set(0.0f, 0.0f, width + (xb8Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = xb8Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = xb8Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    xb8Var.S0();
                }
                xb8Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = xb8Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = xb8Var.M1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1() {
        C3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.E9.s1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        xb8 xb8Var = this.E9;
        if (!xb8Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = xb8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, xb8Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean n2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void o1(int i, int i2) {
        xb8 xb8Var = this.E9;
        if (xb8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            xb8Var.invalidate();
            this.B9 = xb8Var.F1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean x() {
        return this.E9.p0(true);
    }
}
