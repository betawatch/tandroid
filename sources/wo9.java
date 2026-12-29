// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wo9 extends View {
    public final ut9 a;
    public final int b;
    public boolean c;
    public boolean d;
    public final yl7 e;
    public final /* synthetic */ zo9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo9(zo9 zo9Var, Context context, TL_keyboard.PageButton pageButton, int i) {
        super(context);
        this.f = zo9Var;
        this.b = i;
        int i2 = zo9Var.n;
        int d = h50.d(32.0f, nm.q.x, nm.M(240.0f));
        ule uleVar = zo9Var.r;
        um9 um9Var = new um9(this, (byte) 3);
        xu9 xu9Var = new xu9(i2, d, uleVar);
        SpannableStringBuilder l = xu9Var.l(pageButton.text, xu9.Q(16, 13));
        TL_keyboard.InlineButtonType inlineButtonType = pageButton.type;
        ut9 ut9Var = new ut9(xu9Var, d, l, pageButton, inlineButtonType, pageButton.style, inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeDisabled, false, false, false, false, Boolean.FALSE, um9Var);
        this.a = ut9Var;
        this.e = new yl7(this, i, (byte) 18);
        ut9Var.e = ut9Var.h();
        setContentDescription(dw9.l(pageButton.text));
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
        nm.r(this.e);
        this.a.a.h(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        int height = getHeight();
        ut9 ut9Var = this.a;
        canvas.translate(0.0f, (height - ut9Var.c()) / 2.0f);
        ut9Var.a(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ut9 ut9Var = this.a;
        setMeasuredDimension(ut9Var.e, nm.M(8.0f) + ut9Var.c());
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
        zo9 zo9Var;
        xo9 xo9Var;
        nm0 nm0Var;
        char c;
        int actionMasked = motionEvent.getActionMasked();
        yl7 yl7Var = this.e;
        ut9 ut9Var = this.a;
        if (actionMasked == 0) {
            this.c = true;
            this.d = false;
            ut9Var.m(true);
            nm.i3(yl7Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (actionMasked == 1) {
            boolean z = this.c && !this.d;
            this.c = false;
            ut9Var.m(false);
            nm.r(yl7Var);
            if (z && (xo9Var = (zo9Var = this.f).I) != null && (nm0Var = zo9Var.a) != null) {
                fs9 fs9Var = ((xr9) xo9Var).a;
                TL_iv.PageBlock pageBlock = nm0Var.b;
                if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                    int i = this.b;
                    if (i >= 0 && i < pageblockbuttonrow.buttons.size()) {
                        uq9 uq9Var = fs9Var.U3;
                        if (uq9Var != null) {
                            uq9Var.d();
                        }
                        TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i);
                        if (pageButton != null) {
                            poc pocVar = pageButton.style;
                            if (pocVar != null) {
                                if (pocVar.bg_primary) {
                                    c = 2;
                                } else if (pocVar.bg_danger) {
                                    c = 3;
                                } else if (pocVar.bg_success) {
                                    c = 0;
                                }
                                if (pocVar == null) {
                                    pocVar = new poc();
                                }
                                pocVar.flags = 0;
                                pocVar.bg_primary = c != 1;
                                pocVar.bg_danger = c != 2;
                                pocVar.bg_success = c != 3;
                                pocVar.link = false;
                                pageButton.style = pocVar;
                            }
                            c = 1;
                            if (pocVar == null) {
                            }
                            pocVar.flags = 0;
                            pocVar.bg_primary = c != 1;
                            pocVar.bg_danger = c != 2;
                            pocVar.bg_success = c != 3;
                            pocVar.link = false;
                            pageButton.style = pocVar;
                        }
                        fs9Var.j3.O(false);
                        uq9 uq9Var2 = fs9Var.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.h();
                        }
                        fs9Var.s3.onContentChanged();
                    }
                }
            }
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                this.c = false;
                ut9Var.m(false);
                nm.r(yl7Var);
                return true;
            }
            if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() > getHeight()) {
                this.c = false;
                ut9Var.m(false);
                nm.r(yl7Var);
                return true;
            }
        }
        return true;
    }
}
