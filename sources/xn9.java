// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xn9 extends View {
    public final zs9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final ji7 e;
    public final /* synthetic */ ao9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn9(ao9 ao9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = ao9Var;
        this.b = i;
        int i2 = ao9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        yxb yxbVar = ao9Var.r;
        i49 i49Var = new i49(this, (byte) 21);
        cu9 cu9Var = new cu9(i2, d, yxbVar);
        SpannableStringBuilder l = cu9Var.l(pageButton.text, cu9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        zs9 zs9Var = new zs9(cu9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, i49Var);
        this.a = zs9Var;
        this.e = new ji7(this, i, (byte) 18);
        zs9Var.e = zs9Var.i();
        setContentDescription(hv9.l(pageButton.text));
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
        zs9 zs9Var = this.a;
        canvas.translate(0.0f, (height - zs9Var.d()) / 2.0f);
        zs9Var.b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        zs9 zs9Var = this.a;
        setMeasuredDimension(zs9Var.e, bm.M(8.0f) + zs9Var.d());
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
        ao9 ao9Var;
        yn9 yn9Var;
        wl0 wl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        ji7 ji7Var = this.e;
        zs9 zs9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            zs9Var.n(true);
            bm.g3(ji7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            zs9Var.n(false);
            bm.r(ji7Var);
            if (z && (yn9Var = (ao9Var = this.f).F) != null && (wl0Var = ao9Var.a) != null) {
                jr9 jr9Var = ((br9) yn9Var).a;
                TL_iv.PageBlock pageBlock = wl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        xp9 xp9Var = jr9Var.S3;
                        if (xp9Var != null) {
                            xp9Var.d();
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
                        jr9Var.h3.O(false);
                        xp9 xp9Var2 = jr9Var.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.h();
                        }
                        jr9Var.q3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                zs9Var.n(false);
                bm.r(ji7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                zs9Var.n(false);
                bm.r(ji7Var);
                return true;
            }
        }
        return true;
    }
}
