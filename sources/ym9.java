// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ym9 extends View {
    public final yr9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final xh7 e;
    public final /* synthetic */ bn9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym9(bn9 bn9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = bn9Var;
        this.b = i;
        int i2 = bn9Var.n;
        int d = k10.d(32.0f, bm.q.x, bm.M(240.0f));
        iwb iwbVar = bn9Var.r;
        o39 o39Var = new o39(this, (byte) 20);
        bt9 bt9Var = new bt9(i2, d, iwbVar);
        SpannableStringBuilder l = bt9Var.l(pageButton.text, bt9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        yr9 yr9Var = new yr9(bt9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, o39Var);
        this.a = yr9Var;
        this.e = new xh7(this, i, (byte) 18);
        yr9Var.e = yr9Var.i();
        setContentDescription(hu9.l(pageButton.text));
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
        yr9 yr9Var = this.a;
        canvas.translate(0.0f, (height - yr9Var.d()) / 2.0f);
        yr9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        yr9 yr9Var = this.a;
        setMeasuredDimension(yr9Var.e, bm.M(8.0f) + yr9Var.d());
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
        bn9 bn9Var;
        zm9 zm9Var;
        vl0 vl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        xh7 xh7Var = this.e;
        yr9 yr9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            yr9Var.n(true);
            bm.g3(xh7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            yr9Var.n(false);
            bm.r(xh7Var);
            if (z && (zm9Var = (bn9Var = this.f).F) != null && (vl0Var = bn9Var.a) != null) {
                jq9 jq9Var = ((bq9) zm9Var).a;
                TL_iv.PageBlock pageBlock = vl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        wo9 wo9Var = jq9Var.S3;
                        if (wo9Var != null) {
                            wo9Var.d();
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
                        jq9Var.h3.O(false);
                        wo9 wo9Var2 = jq9Var.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.h();
                        }
                        jq9Var.q3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                yr9Var.n(false);
                bm.r(xh7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                yr9Var.n(false);
                bm.r(xh7Var);
                return true;
            }
        }
        return true;
    }
}
