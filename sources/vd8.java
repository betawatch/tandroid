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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class vd8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final /* synthetic */ bf8 E9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd8(bf8 bf8Var, Activity activity, bf8 bf8Var2, gw0 gw0Var) {
        super(activity, bf8Var2, null, true, gw0Var);
        this.E9 = bf8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A3() {
        boolean z;
        sx1 sx1Var;
        bf8 bf8Var = this.E9;
        boolean z2 = bf8Var.k2;
        if (!bf8Var.F1.c1()) {
            vd8 vd8Var = bf8Var.F1;
            if ((vd8Var.c3 || vd8Var.g5 <= 0.0f) && ((sx1Var = this.i1) == null || sx1Var.getVisibility() != 0)) {
                z = false;
                bf8Var.k2 = z;
                if (z2 == z) {
                    if (bf8Var.o1) {
                        qkb qkbVar = ((hkb) bf8Var.u1).d;
                        qkbVar.L0 = z;
                        qkbVar.U();
                    }
                    invalidate();
                    bf8Var.G0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        bf8Var.k2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void H0(Menu menu) {
        yv1.M6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean K1() {
        long messageMinPrice;
        int i;
        if (this.s2.getAlpha() < 0.5f) {
            u1();
            return false;
        }
        bf8 bf8Var = this.E9;
        if (!bf8Var.s1.f) {
            return super.K1();
        }
        long j = bf8Var.o3;
        messageMinPrice = bf8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence k0 = xa7.k0(textWithEntities, false, false, new TextPaint());
        int length = k0.length();
        int[] iArr = gj7.w1(bf8Var.g2).Z3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.f0;
            if (numberTextView != null) {
                nm.F3(3.5f, numberTextView, null);
                try {
                    this.f0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!bf8Var.p0(true)) {
            if (k0 instanceof Spannable) {
                Spannable spannable = (Spannable) k0;
                i = ((nn[]) spannable.getSpans(0, k0.length(), nn.class)).length + ((kz3[]) spannable.getSpans(0, k0.length(), kz3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > rm5.b(bf8Var.g2, i2, 2) || k0.length() > rm5.b(bf8Var.g2, i2, 1)) {
                bf8Var.B0();
                return false;
            }
        }
        bf8Var.p0.n(textWithEntities, max);
        this.I0.setText("");
        nm.x1(this);
        bf8Var.o3 = 0L;
        bf8Var.b0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void K2(int i, boolean z) {
        super.K2(i, z);
        A3();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean L1(boolean z, int i, int i2, long j, boolean z2) {
        bf8 bf8Var = this.E9;
        if (!gj7.w1(bf8Var.g2).B2()) {
            return super.L1(z, i, i2, j, z2);
        }
        jog.b(bf8Var.g2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void O2(boolean z) {
        bf8 bf8Var = this.E9;
        P2(bf8Var.j1 || bf8Var.k1, z);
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
        RectF rectF = nm.P;
        float width = getWidth();
        bf8 bf8Var = this.E9;
        rectF.set(0.0f, 0.0f, width + (bf8Var.M1 != null ? this.H * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = bf8Var.M1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = bf8Var.M1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    bf8Var.S0();
                }
                bf8Var.M1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = bf8Var.M1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = bf8Var.M1;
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
        bf8 bf8Var = this.E9;
        if (!bf8Var.s1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = bf8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, bf8Var.o3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean m2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void n1(int i, int i2) {
        bf8 bf8Var = this.E9;
        if (bf8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            bf8Var.invalidate();
            this.B9 = bf8Var.F1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean x() {
        return this.E9.p0(true);
    }
}
