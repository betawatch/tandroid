// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xh8 extends kva {
    public final hsb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public km c0;
    public boolean d0;
    public ue6 e0;
    public Layout f0;
    private Path g0;

    public xh8(Context context, vh8 vh8Var, hsb hsbVar, final iic iicVar, final kic kicVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new la6(this) { // from class: wh8
            public final /* synthetic */ xh8 b;

            {
                this.b = this;
            }

            @Override // la6
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = iicVar;
                xh8 xh8Var = this.b;
                switch (b2) {
                    case 0:
                        ((iic) obj).a(clickableSpan, xh8Var);
                        break;
                    default:
                        ((kic) obj).a(clickableSpan, xh8Var, new u58(xh8Var, (byte) 22));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new la6(this) { // from class: wh8
            public final /* synthetic */ xh8 b;

            {
                this.b = this;
            }

            @Override // la6
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = kicVar;
                xh8 xh8Var = this.b;
                switch (b22) {
                    case 0:
                        ((iic) obj).a(clickableSpan, xh8Var);
                        break;
                    default:
                        ((kic) obj).a(clickableSpan, xh8Var, new u58(xh8Var, (byte) 22));
                        break;
                }
            }
        };
        this.V = hsbVar;
        i9f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(sye.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new nv7(vh8Var, (byte) 15));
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
                    ue6 ue6Var = new ue6();
                    this.e0 = ue6Var;
                    ue6Var.l(this.g0);
                    this.e0.j(4.0f);
                    this.e0.g(wtb.p1(0.3f, -1), wtb.p1(0.1f, -1), wtb.p1(0.2f, -1), wtb.p1(0.7f, -1));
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ds7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                w69 w69Var = (w69) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? ol.M(32.0f) : 0;
                getPaint();
                w69Var.a(canvas, width + M3, -1);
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
        this.W = a79.g(null, this.W);
    }

    @Override // kva, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        hsb hsbVar = this.V;
        if (hsbVar != null && hsbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && hsbVar.p0 == this) {
                hsbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = om.update(0, this, this.c0, getLayout());
            this.W = a79.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((z69[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), z69.class)).length > 0;
            this.a0 = z;
            i9f.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // kva, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = om.update(0, this, this.c0, getLayout());
        this.W = a79.g(getLayout(), this.W);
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
