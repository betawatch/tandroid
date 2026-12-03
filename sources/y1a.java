// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y1a extends View {
    public x1a a;
    public final tm b;
    public final gm0 c;
    public ea9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ z1a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1a(z1a z1aVar, Context context) {
        super(context);
        this.s = z1aVar;
        this.b = new tm(this, 0L, 260L, j63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        d5f.a(this);
        im0 im0Var = z1aVar.w;
        if (im0Var != null) {
            gm0 c = im0Var.c(this, null, false);
            c.q(z1aVar.x);
            c.v(ol.M(5.0f));
            c.s = false;
            em0 em0Var = c.h0;
            if (em0Var != null) {
                em0Var.g(false);
            }
            np8.r(c, ol.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        x1a x1aVar = this.a;
        if (x1aVar != null) {
            x1aVar.o = z;
            tm tmVar = this.b;
            if (z2) {
                x1aVar.h = x1aVar.M;
                x1aVar.f = x1aVar.N;
                x1aVar.g = x1aVar.O;
                tmVar.e(true, 0.0f);
            } else {
                tmVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r) {
            return;
        }
        x1a x1aVar = this.a;
        if (x1aVar != null) {
            x1aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            x1a x1aVar = this.a;
            if (x1aVar != null) {
                x1aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        z1a z1aVar = this.s;
        Paint paint = z1aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        x1a x1aVar = this.a;
        int i = x1aVar.A;
        int i2 = (height - i) / 2;
        gm0 gm0Var = this.c;
        if (gm0Var != null) {
            Rect rect = ol.Q;
            rect.set(width, i2, x1aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                fa9.h(rectF2, rectF, this.f);
            }
            rect.inset(-ol.M(4.0f), -ol.M(4.0f));
            rect.right = ol.M(1.0f) + rect.right;
            gm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            gm0Var.draw(canvas);
            rtb rtbVar = z1aVar.c;
            paint.setColor((rtbVar == null ? !wtb.I.o() : !rtbVar.b()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = ol.M(8.67f);
        x1a x1aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (x1aVar != null ? x1aVar.z : ol.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
