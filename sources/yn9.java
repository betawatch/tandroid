// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class yn9 extends View {
    public final at9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ki7 e;
    public final /* synthetic */ bo9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn9(bo9 bo9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = bo9Var;
        this.b = i;
        int i2 = bo9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        ayb aybVar = bo9Var.r;
        j49 j49Var = new j49(this, (byte) 21);
        du9 du9Var = new du9(i2, d, aybVar);
        SpannableStringBuilder l = du9Var.l(pageButton.text, du9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        at9 at9Var = new at9(du9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j49Var);
        this.a = at9Var;
        this.e = new ki7(this, i, (byte) 18);
        at9Var.e = at9Var.i();
        setContentDescription(iv9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        bm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        at9 at9Var = this.a;
        canvas.translate(0.0f, (height - at9Var.d()) / 2.0f);
        at9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        at9 at9Var = this.a;
        setMeasuredDimension(at9Var.e, bm.M(8.0f) + at9Var.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bo9 bo9Var;
        zn9 zn9Var;
        wl0 wl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        ki7 ki7Var = this.e;
        at9 at9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            at9Var.n(true);
            bm.g3(ki7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            at9Var.n(false);
            bm.r(ki7Var);
            if (z && (zn9Var = (bo9Var = this.f).F) != null && (wl0Var = bo9Var.a) != null) {
                kr9 kr9Var = ((cr9) zn9Var).a;
                TL_iv.PageBlock pageBlock = wl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        yp9 yp9Var = kr9Var.S3;
                        if (yp9Var != null) {
                            yp9Var.d();
                        }
                        TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i);
                        if (pageButton != null) {
                            TL_keyboard.RichButtonStyle richButtonStyle = pageButton.style;
                            if (richButtonStyle != null) {
                                if (richButtonStyle.bg_primary) {
                                    c = 2;
                                } else if (richButtonStyle.bg_danger) {
                                    c = 3;
                                } else if (richButtonStyle.bg_success) {
                                    c = 0;
                                }
                                if (richButtonStyle == null) {
                                    richButtonStyle = new TL_keyboard.RichButtonStyle();
                                }
                                richButtonStyle.flags = 0;
                                richButtonStyle.bg_primary = c != 1;
                                richButtonStyle.bg_danger = c != 2;
                                richButtonStyle.bg_success = c != 3;
                                richButtonStyle.link = false;
                                pageButton.style = richButtonStyle;
                            }
                            c = 1;
                            if (richButtonStyle == null) {
                            }
                            richButtonStyle.flags = 0;
                            richButtonStyle.bg_primary = c != 1;
                            richButtonStyle.bg_danger = c != 2;
                            richButtonStyle.bg_success = c != 3;
                            richButtonStyle.link = false;
                            pageButton.style = richButtonStyle;
                        }
                        kr9Var.h3.O(false);
                        yp9 yp9Var2 = kr9Var.S3;
                        if (yp9Var2 != null) {
                            yp9Var2.h();
                        }
                        kr9Var.q3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                at9Var.n(false);
                bm.r(ki7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                at9Var.n(false);
                bm.r(ki7Var);
                return true;
            }
        }
        return true;
    }
}
