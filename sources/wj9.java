// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wj9 extends View {
    public final wo9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final zh7 e;
    public final /* synthetic */ zj9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj9(zj9 zj9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = zj9Var;
        this.b = i;
        int i2 = zj9Var.n;
        int d = m00.d(32.0f, gl.q.x, gl.M(240.0f));
        ysb ysbVar = zj9Var.r;
        ba9 ba9Var = new ba9(this, (byte) 8);
        zp9 zp9Var = new zp9(i2, d, ysbVar);
        SpannableStringBuilder l = zp9Var.l(pageButton.text, zp9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        wo9 wo9Var = new wo9(zp9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, ba9Var);
        this.a = wo9Var;
        this.e = new zh7(this, i, (byte) 14);
        wo9Var.e = wo9Var.i();
        setContentDescription(fr9.l(pageButton.text));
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
        gl.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        wo9 wo9Var = this.a;
        canvas.translate(0.0f, (height - wo9Var.d()) / 2.0f);
        wo9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        wo9 wo9Var = this.a;
        setMeasuredDimension(wo9Var.e, gl.M(8.0f) + wo9Var.d());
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
        zj9 zj9Var;
        xj9 xj9Var;
        xk0 xk0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        zh7 zh7Var = this.e;
        wo9 wo9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            wo9Var.n(true);
            gl.e3(zh7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            wo9Var.n(false);
            gl.r(zh7Var);
            if (z && (xj9Var = (zj9Var = this.f).F) != null && (xk0Var = zj9Var.a) != null) {
                hn9 hn9Var = ((zm9) xj9Var).a;
                TL_iv.PageBlock pageBlock = xk0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        ul9 ul9Var = hn9Var.R3;
                        if (ul9Var != null) {
                            ul9Var.d();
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
                        hn9Var.g3.O(false);
                        ul9 ul9Var2 = hn9Var.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.h();
                        }
                        hn9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                wo9Var.n(false);
                gl.r(zh7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                wo9Var.n(false);
                gl.r(zh7Var);
                return true;
            }
        }
        return true;
    }
}
