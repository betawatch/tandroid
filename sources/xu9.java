// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xu9 extends View {
    public final zz9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final do7 e;
    public final /* synthetic */ av9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu9(av9 av9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = av9Var;
        this.b = i;
        int i2 = av9Var.n;
        int d = y40.d(32.0f, cm.q.x, cm.M(240.0f));
        f6c f6cVar = av9Var.r;
        bb9 bb9Var = new bb9(this, (byte) 23);
        d1a d1aVar = new d1a(i2, d, f6cVar);
        SpannableStringBuilder l = d1aVar.l(pageButton.text, d1a.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        zz9 zz9Var = new zz9(d1aVar, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, bb9Var);
        this.a = zz9Var;
        this.e = new do7(this, i, (byte) 18);
        zz9Var.e = zz9Var.h();
        setContentDescription(i2a.l(pageButton.text));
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
        cm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        zz9 zz9Var = this.a;
        canvas.translate(0.0f, (height - zz9Var.c()) / 2.0f);
        zz9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        zz9 zz9Var = this.a;
        setMeasuredDimension(zz9Var.e, cm.M(8.0f) + zz9Var.c());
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
        av9 av9Var;
        yu9 yu9Var;
        mm0 mm0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        do7 do7Var = this.e;
        zz9 zz9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            zz9Var.m(true);
            cm.g3(do7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            zz9Var.m(false);
            cm.r(do7Var);
            if (z && (yu9Var = (av9Var = this.f).I) != null && (mm0Var = av9Var.a) != null) {
                ky9 ky9Var = ((cy9) yu9Var).a;
                TL_iv.PageBlock pageBlock = mm0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        xw9 xw9Var = ky9Var.V3;
                        if (xw9Var != null) {
                            xw9Var.d();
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
                        ky9Var.k3.O(false);
                        xw9 xw9Var2 = ky9Var.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.h();
                        }
                        ky9Var.t3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                zz9Var.m(false);
                cm.r(do7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                zz9Var.m(false);
                cm.r(do7Var);
                return true;
            }
        }
        return true;
    }
}
