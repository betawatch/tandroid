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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yk8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final /* synthetic */ fm8 E9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk8(fm8 fm8Var, Activity activity, fm8 fm8Var2, gx0 gx0Var) {
        super(activity, fm8Var2, null, true, gx0Var);
        this.E9 = fm8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A3() {
        boolean z;
        lz1 lz1Var;
        fm8 fm8Var = this.E9;
        boolean z2 = fm8Var.k2;
        if (!fm8Var.F1.c1()) {
            yk8 yk8Var = fm8Var.F1;
            if ((yk8Var.c3 || yk8Var.g5 <= 0.0f) && ((lz1Var = this.i1) == null || lz1Var.getVisibility() != 0)) {
                z = false;
                fm8Var.k2 = z;
                if (z2 == z) {
                    if (fm8Var.o1) {
                        gvb gvbVar = ((xub) fm8Var.u1).d;
                        gvbVar.L0 = z;
                        gvbVar.U();
                    }
                    invalidate();
                    fm8Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        fm8Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        qx1.M6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean K1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            u1();
            return false;
        }
        fm8 fm8Var = this.E9;
        if (!fm8Var.s1.f) {
            return super.K1();
        }
        long j = fm8Var.o3;
        messageMinPrice = fm8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence k0 = hh7.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = wp7.w1(fm8Var.g2).Z3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                an.F3(3.5f, numberTextView, null);
                try {
                    this.f0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!fm8Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((ao[]) spannable.getSpans(0, k0.length(), ao.class)).length + ((l24[]) spannable.getSpans(0, k0.length(), l24.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > es5.b(fm8Var.g2, i2, 2) || k0.length() > es5.b(fm8Var.g2, i2, 1)) {
                fm8Var.B0();
                return false;
            }
        }
        fm8Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        an.x1(this);
        fm8Var.o3 = 0L;
        fm8Var.b0(true);
        R(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void K2(int i, boolean z) {
        super.K2(i, z);
        A3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean L1(boolean z, int i, int i2, long j, boolean z2) {
        fm8 fm8Var = this.E9;
        if (!wp7.w1(fm8Var.g2).B2()) {
            return super.L1(z, i, i2, j, z2);
        }
        i5.b(fm8Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void O2(boolean z) {
        fm8 fm8Var = this.E9;
        P2(fm8Var.j1 || fm8Var.k1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void Y1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.E9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.Y1(f, f2, f3, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void d1() {
        A3();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = an.P;
        float width = getWidth();
        fm8 fm8Var = this.E9;
        rectF.set(0.0f, 0.0f, width + (fm8Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = fm8Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = fm8Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    fm8Var.S0();
                }
                fm8Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = fm8Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = fm8Var.M1;
        return textView4 != null && textView4.isPressed();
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
        fm8 fm8Var = this.E9;
        if (!fm8Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = fm8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, fm8Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean m2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1(int i, int i2) {
        fm8 fm8Var = this.E9;
        if (fm8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            fm8Var.invalidate();
            this.B9 = fm8Var.F1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean x() {
        return this.E9.p0(true);
    }
}
