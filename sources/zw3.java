// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zw3 extends ywa {
    public final va6 V;
    public za6 W;
    public boolean a0;
    public boolean b0;
    public boolean c0;

    public zw3(Context context) {
        super(null, context, true);
        this.V = new va6(this);
    }

    @Override // ywa
    public final ClickableSpan a(int i, int i2) {
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        int paddingLeft = i - getPaddingLeft();
        int paddingTop = i2 - getPaddingTop();
        int lineForVertical = layout.getLineForVertical(paddingTop);
        float f = paddingLeft;
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
        float lineLeft = getLayout().getLineLeft(lineForVertical);
        if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && paddingTop >= 0 && paddingTop <= layout.getHeight()) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && !pl.C1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    @Override // ywa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        if (!this.a0) {
            canvas.translate(this.b0 ? 0.0f : getPaddingLeft(), this.c0 ? 0.0f : getPaddingTop());
        }
        if (this.V.g(canvas)) {
            invalidate();
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        va6 va6Var = this.V;
        if (va6Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                za6 za6Var = new za6(a, null, motionEvent.getX(), motionEvent.getY(), 0);
                this.W = za6Var;
                va6Var.a(za6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.W.i);
                int spanEnd = spannableString.getSpanEnd(this.W.i);
                oa6 b = this.W.b();
                b.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b);
                pl.f3(new ho3(this, za6Var, a, (byte) 3), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                va6Var.e(true);
                za6 za6Var2 = this.W;
                if (za6Var2 != null && (characterStyle = za6Var2.i) == a) {
                    if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.W = null;
                    return true;
                }
                this.W = null;
            }
            if (motionEvent.getAction() == 3) {
                va6Var.e(true);
                this.W = null;
            }
        }
        return this.W != null || super.onTouchEvent(motionEvent);
    }

    @Override // ywa
    public void setDisablePaddingsOffset(boolean z) {
        this.a0 = z;
    }

    @Override // ywa
    public void setDisablePaddingsOffsetX(boolean z) {
        this.b0 = z;
    }

    @Override // ywa
    public void setDisablePaddingsOffsetY(boolean z) {
        this.c0 = z;
    }

    @Override // ywa, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(ux3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}
