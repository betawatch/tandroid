// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ve8 extends fsa {
    public final zob V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public cm c0;
    public boolean d0;
    public zb6 e0;
    public Layout f0;
    private Path g0;

    public ve8(Context context, te8 te8Var, zob zobVar, final zec zecVar, final bfc bfcVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new r76(this) { // from class: ue8
            public final /* synthetic */ ve8 b;

            {
                this.b = this;
            }

            @Override // r76
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = zecVar;
                ve8 ve8Var = this.b;
                switch (b2) {
                    case 0:
                        ((zec) obj).a(clickableSpan, ve8Var);
                        break;
                    default:
                        ((bfc) obj).a(clickableSpan, ve8Var, new h58(ve8Var, (byte) 18));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new r76(this) { // from class: ue8
            public final /* synthetic */ ve8 b;

            {
                this.b = this;
            }

            @Override // r76
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = bfcVar;
                ve8 ve8Var = this.b;
                switch (b22) {
                    case 0:
                        ((zec) obj).a(clickableSpan, ve8Var);
                        break;
                    default:
                        ((bfc) obj).a(clickableSpan, ve8Var, new h58(ve8Var, (byte) 18));
                        break;
                }
            }
        };
        this.V = zobVar;
        k5f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(que.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new ls7(te8Var, (byte) 15));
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
                    zb6 zb6Var = new zb6();
                    this.e0 = zb6Var;
                    zb6Var.l(this.g0);
                    this.e0.j(4.0f);
                    this.e0.g(pqb.p1(0.3f, -1), pqb.p1(0.1f, -1), pqb.p1(0.2f, -1), pqb.p1(0.7f, -1));
                    this.e0.setCallback(this);
                }
                this.e0.setBounds(0, 0, getWidth(), getHeight());
                this.e0.draw(canvas);
            } else {
                this.g0 = new Path();
            }
            if (layout != null) {
                float M = gl.M(16.0f);
                float M2 = gl.M(8.0f);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ep7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                v39 v39Var = (v39) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? gl.M(32.0f) : 0;
                getPaint();
                v39Var.a(canvas, width + M3, -1);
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
        gm.drawAnimatedEmojis(canvas, getLayout(), this.c0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gm.release(this, this.c0);
        this.W = z39.g(null, this.W);
    }

    @Override // fsa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        zob zobVar = this.V;
        if (zobVar != null && zobVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && zobVar.p0 == this) {
                zobVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = gm.update(0, this, this.c0, getLayout());
            this.W = z39.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((y39[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), y39.class)).length > 0;
            this.a0 = z;
            k5f.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // fsa, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = gm.update(0, this, this.c0, getLayout());
        this.W = z39.g(getLayout(), this.W);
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
