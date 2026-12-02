// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yh8 extends lva {
    public final isb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public km c0;
    public boolean d0;
    public ve6 e0;
    public Layout f0;
    private Path g0;

    public yh8(Context context, wh8 wh8Var, isb isbVar, final jic jicVar, final lic licVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new ma6(this) { // from class: xh8
            public final /* synthetic */ yh8 b;

            {
                this.b = this;
            }

            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = jicVar;
                yh8 yh8Var = this.b;
                switch (b2) {
                    case 0:
                        ((jic) obj).a(clickableSpan, yh8Var);
                        break;
                    default:
                        ((lic) obj).a(clickableSpan, yh8Var, new v58(yh8Var, (byte) 22));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new ma6(this) { // from class: xh8
            public final /* synthetic */ yh8 b;

            {
                this.b = this;
            }

            @Override // ma6
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = licVar;
                yh8 yh8Var = this.b;
                switch (b22) {
                    case 0:
                        ((jic) obj).a(clickableSpan, yh8Var);
                        break;
                    default:
                        ((lic) obj).a(clickableSpan, yh8Var, new v58(yh8Var, (byte) 22));
                        break;
                }
            }
        };
        this.V = isbVar;
        j9f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(tye.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new ov7(wh8Var, (byte) 15));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            Layout layout = getLayout();
            Path path = this.g0;
            if (path != null) {
                if (this.f0 != layout) {
                    path.rewind();
                }
                if (this.e0 == null) {
                    ve6 ve6Var = new ve6();
                    this.e0 = ve6Var;
                    ve6Var.l(this.g0);
                    this.e0.j(4.0f);
                    this.e0.g(xtb.p1(0.3f, -1), xtb.p1(0.1f, -1), xtb.p1(0.2f, -1), xtb.p1(0.7f, -1));
                    this.e0.setCallback(this);
                }
                this.e0.setBounds(0, 0, getWidth(), getHeight());
                this.e0.draw(canvas);
            } else {
                this.g0 = new Path();
            }
            if (layout != null) {
                float M = ol.M(16.0f);
                float M2 = ol.M(8.0f);
                float f = 0.0f;
                int i = 0;
                while (i < layout.getLineCount()) {
                    float f2 = M / 3.0f;
                    float lineLeft = layout.getLineLeft(i) - f2;
                    float lineRight = layout.getLineRight(i) + f2;
                    if (i == 0) {
                        f = layout.getLineTop(i) - (M2 / 3.0f);
                    }
                    float lineBottom = layout.getLineBottom(i);
                    float f3 = i >= layout.getLineCount() + (-1) ? (M2 / 3.0f) + lineBottom : lineBottom;
                    this.g0.addRect(getPaddingLeft() + lineLeft, getPaddingTop() + f, getPaddingLeft() + lineRight, getPaddingTop() + f3, Path.Direction.CW);
                    i++;
                    f = f3;
                }
            }
            this.f0 = layout;
            if (this.e0 == null) {
            }
            this.e0.setBounds(0, 0, getWidth(), getHeight());
            this.e0.draw(canvas);
        }
        if (this.d0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                x69 x69Var = (x69) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? ol.M(32.0f) : 0;
                getPaint();
                x69Var.a(canvas, width + M3, -1);
            }
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (this.d0) {
            canvas.restore();
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        canvas.clipRect(0.0f, getScrollY(), getWidth() - getPaddingRight(), (getScrollY() + getHeight()) - (getPaddingBottom() * 0.75f));
        om.drawAnimatedEmojis(canvas, getLayout(), this.c0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om.release(this, this.c0);
        this.W = b79.g(null, this.W);
    }

    @Override // lva, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        isb isbVar = this.V;
        if (isbVar != null && isbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && isbVar.p0 == this) {
                isbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = om.update(0, this, this.c0, getLayout());
            this.W = b79.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((a79[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), a79.class)).length > 0;
            this.a0 = z;
            j9f.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // lva, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = om.update(0, this, this.c0, getLayout());
        this.W = b79.g(getLayout(), this.W);
    }

    public void setLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        invalidate();
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean z2 = z != isPressed();
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e0 || super.verifyDrawable(drawable);
    }
}
