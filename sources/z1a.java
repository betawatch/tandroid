// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class z1a extends View {
    public y1a a;
    public final tm b;
    public final gm0 c;
    public fa9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ a2a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1a(a2a a2aVar, Context context) {
        super(context);
        this.s = a2aVar;
        this.b = new tm(this, 0L, 260L, j63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        e5f.a(this);
        im0 im0Var = a2aVar.w;
        if (im0Var != null) {
            gm0 c = im0Var.c(this, null, false);
            c.q(a2aVar.x);
            c.v(ol.M(5.0f));
            c.s = false;
            em0 em0Var = c.h0;
            if (em0Var != null) {
                em0Var.g(false);
            }
            op8.r(c, ol.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        y1a y1aVar = this.a;
        if (y1aVar != null) {
            y1aVar.o = z;
            tm tmVar = this.b;
            if (z2) {
                y1aVar.h = y1aVar.M;
                y1aVar.f = y1aVar.N;
                y1aVar.g = y1aVar.O;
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
        y1a y1aVar = this.a;
        if (y1aVar != null) {
            y1aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            y1a y1aVar = this.a;
            if (y1aVar != null) {
                y1aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a2a a2aVar = this.s;
        Paint paint = a2aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        y1a y1aVar = this.a;
        int i = y1aVar.A;
        int i2 = (height - i) / 2;
        gm0 gm0Var = this.c;
        if (gm0Var != null) {
            Rect rect = ol.Q;
            rect.set(width, i2, y1aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                ga9.h(rectF2, rectF, this.f);
            }
            rect.inset(-ol.M(4.0f), -ol.M(4.0f));
            rect.right = ol.M(1.0f) + rect.right;
            gm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            gm0Var.draw(canvas);
            stb stbVar = a2aVar.c;
            paint.setColor((stbVar == null ? !xtb.I.o() : !stbVar.b()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = ol.M(8.67f);
        y1a y1aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (y1aVar != null ? y1aVar.z : ol.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
