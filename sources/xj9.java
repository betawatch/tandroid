// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xj9 extends View {
    public final yo9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final xh7 e;
    public final /* synthetic */ ak9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj9(ak9 ak9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = ak9Var;
        this.b = i;
        int i2 = ak9Var.n;
        int d = m00.d(32.0f, gl.q.x, gl.M(240.0f));
        atb atbVar = ak9Var.r;
        v89 v89Var = new v89(this, (byte) 10);
        bq9 bq9Var = new bq9(i2, d, atbVar);
        SpannableStringBuilder l = bq9Var.l(pageButton.text, bq9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        yo9 yo9Var = new yo9(bq9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, v89Var);
        this.a = yo9Var;
        this.e = new xh7(this, i, (byte) 14);
        yo9Var.e = yo9Var.i();
        setContentDescription(gr9.l(pageButton.text));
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
        yo9 yo9Var = this.a;
        canvas.translate(0.0f, (height - yo9Var.d()) / 2.0f);
        yo9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        yo9 yo9Var = this.a;
        setMeasuredDimension(yo9Var.e, gl.M(8.0f) + yo9Var.d());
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
        ak9 ak9Var;
        yj9 yj9Var;
        xk0 xk0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        xh7 xh7Var = this.e;
        yo9 yo9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            yo9Var.n(true);
            gl.e3(xh7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            yo9Var.n(false);
            gl.r(xh7Var);
            if (z && (yj9Var = (ak9Var = this.f).F) != null && (xk0Var = ak9Var.a) != null) {
                in9 in9Var = ((an9) yj9Var).a;
                TL_iv.PageBlock pageBlock = xk0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        vl9 vl9Var = in9Var.R3;
                        if (vl9Var != null) {
                            vl9Var.d();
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
                        in9Var.g3.O(false);
                        vl9 vl9Var2 = in9Var.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.h();
                        }
                        in9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                yo9Var.n(false);
                gl.r(xh7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                yo9Var.n(false);
                gl.r(xh7Var);
                return true;
            }
        }
        return true;
    }
}
