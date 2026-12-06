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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wb8 extends ChatActivityEnterView {
    public ValueAnimator X7;
    public int Y7;
    public int Z7;
    public int a8;
    public final /* synthetic */ dd8 b8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb8(dd8 dd8Var, Activity activity, dd8 dd8Var2, tv0 tv0Var) {
        super(activity, dd8Var2, null, true, tv0Var);
        this.b8 = dd8Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void B2(int i, boolean z) {
        super.B2(i, z);
        U2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean D1() {
        long messageMinPrice;
        int i;
        if (this.p2.getAlpha() < 0.5f) {
            n1();
            return false;
        }
        dd8 dd8Var = this.b8;
        if (!dd8Var.o1.f) {
            return super.D1();
        }
        long j = dd8Var.k3;
        messageMinPrice = dd8Var.getMessageMinPrice();
        long max = Math.max(j, messageMinPrice);
        TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
        CharSequence j0 = k97.j0(textWithEntities, false, false, new TextPaint());
        int length = j0.length();
        int[] iArr = qh7.s1(dd8Var.c2).W3;
        if (length > ((iArr == null || iArr.length <= 2) ? 400 : iArr[2])) {
            NumberTextView numberTextView = this.c0;
            if (numberTextView != null) {
                ul.C3(3.5f, numberTextView, null);
                try {
                    this.c0.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
            }
            return false;
        }
        if (!dd8Var.p0(true)) {
            if (j0 instanceof Spannable) {
                Spannable spannable = (Spannable) j0;
                i = ((um[]) spannable.getSpans(0, j0.length(), um.class)).length + ((vx3[]) spannable.getSpans(0, j0.length(), vx3.class)).length;
            } else {
                i = 0;
            }
            int i2 = (int) max;
            if (i > nk5.b(dd8Var.c2, i2, 2) || j0.length() > nk5.b(dd8Var.c2, i2, 1)) {
                dd8Var.B0();
                return false;
            }
        }
        dd8Var.l0.n(textWithEntities, max);
        this.F0.setText("");
        ul.v1(this);
        dd8Var.k3 = 0L;
        dd8Var.b0(true);
        Q(true);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        gw1.E6(menu, null, false, !this.b8.o1.f, true, true);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        dd8 dd8Var = this.b8;
        if (!qh7.s1(dd8Var.c2).x2()) {
            return super.E1(z, i, i2, j, z2);
        }
        i5.b(dd8Var.c2);
        return false;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F2(boolean z) {
        dd8 dd8Var = this.b8;
        G2(dd8Var.f1 || dd8Var.g1, z);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void R1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.b8.G1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.R1(f, f2, f3, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U2() {
        boolean z;
        yx1 yx1Var;
        dd8 dd8Var = this.b8;
        boolean z2 = dd8Var.g2;
        if (!dd8Var.B1.W0()) {
            wb8 wb8Var = dd8Var.B1;
            if ((wb8Var.Z2 || wb8Var.d5 <= 0.0f) && ((yx1Var = this.f1) == null || yx1Var.getVisibility() != 0)) {
                z = false;
                dd8Var.g2 = z;
                if (z2 == z) {
                    if (dd8Var.k1) {
                        dkb dkbVar = ((ujb) dd8Var.q1).d;
                        dkbVar.I0 = z;
                        dkbVar.U();
                    }
                    invalidate();
                    dd8Var.C0.invalidate();
                    return;
                }
                return;
            }
        }
        z = true;
        dd8Var.g2 = z;
        if (z2 == z) {
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void X0() {
        U2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TextView textView;
        TextView textView2;
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        RectF rectF = ul.P;
        float width = getWidth();
        dd8 dd8Var = this.b8;
        rectF.set(0.0f, 0.0f, width + (dd8Var.I1 != null ? this.E * 1.5f : 0.0f), getHeight());
        boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() == 0) {
            if (contains && (textView2 = dd8Var.I1) != null) {
                textView2.setPressed(true);
            }
        } else if (motionEvent.getAction() == 1) {
            TextView textView3 = dd8Var.I1;
            if (textView3 != null) {
                if (contains && textView3.isPressed()) {
                    dd8Var.S0();
                }
                dd8Var.I1.setPressed(false);
            }
        } else if (motionEvent.getAction() == 3 && (textView = dd8Var.I1) != null) {
            textView.setPressed(false);
        }
        TextView textView4 = dd8Var.I1;
        return textView4 != null && textView4.isPressed();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean f2(Runnable runnable) {
        this.b8.X(runnable);
        return true;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void g1(int i, int i2) {
        dd8 dd8Var = this.b8;
        if (dd8Var.B1 != null) {
            this.c4 = true;
            this.Z7 = this.F0.getMeasuredHeight();
            this.a8 = this.F0.getScrollY();
            invalidate();
            dd8Var.invalidate();
            this.Y7 = dd8Var.B1.getBackgroundTop();
        }
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        if (this.b8.o1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        long messageMinPrice;
        dd8 dd8Var = this.b8;
        if (!dd8Var.o1.f) {
            return super.getStarsPrice();
        }
        messageMinPrice = dd8Var.getMessageMinPrice();
        return Math.max(messageMinPrice, dd8Var.k3);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final boolean w() {
        return this.b8.p0(true);
    }
}
