// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vp9 extends View {
    public final xu9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final cm7 e;
    public final /* synthetic */ yp9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp9(yp9 yp9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = yp9Var;
        this.b = i;
        int i2 = yp9Var.n;
        int d = o40.d(32.0f, bm.q.x, bm.M(240.0f));
        k0c k0cVar = yp9Var.r;
        j69 j69Var = new j69(this, (byte) 21);
        aw9 aw9Var = new aw9(i2, d, k0cVar);
        SpannableStringBuilder l = aw9Var.l(pageButton.text, aw9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        xu9 xu9Var = new xu9(aw9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, j69Var);
        this.a = xu9Var;
        this.e = new cm7(this, i, (byte) 18);
        xu9Var.e = xu9Var.h();
        setContentDescription(fx9.l(pageButton.text));
        setClickable(true);
        setLongClickable(true);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a.k(this);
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
        xu9 xu9Var = this.a;
        canvas.translate(0.0f, (height - xu9Var.c()) / 2.0f);
        xu9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        xu9 xu9Var = this.a;
        setMeasuredDimension(xu9Var.e, bm.M(8.0f) + xu9Var.c());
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
        yp9 yp9Var;
        wp9 wp9Var;
        vl0 vl0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        cm7 cm7Var = this.e;
        xu9 xu9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            xu9Var.m(true);
            bm.h3(cm7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            xu9Var.m(false);
            bm.r(cm7Var);
            if (z && (wp9Var = (yp9Var = this.f).F) != null && (vl0Var = yp9Var.a) != null) {
                ht9 ht9Var = ((zs9) wp9Var).a;
                TL_iv.PageBlock pageBlock = vl0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        wr9 wr9Var = ht9Var.R3;
                        if (wr9Var != null) {
                            wr9Var.d();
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
                        ht9Var.g3.O(false);
                        wr9 wr9Var2 = ht9Var.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.h();
                        }
                        ht9Var.p3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                xu9Var.m(false);
                bm.r(cm7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                xu9Var.m(false);
                bm.r(cm7Var);
                return true;
            }
        }
        return true;
    }
}
