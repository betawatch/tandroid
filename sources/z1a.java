// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class z1a extends View {
    public y1a a;
    public final um b;
    public final hm0 c;
    public ga9 d;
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
        this.b = new um(this, 0L, 260L, k63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        d5f.a(this);
        jm0 jm0Var = a2aVar.w;
        if (jm0Var != null) {
            hm0 c = jm0Var.c(this, null, false);
            c.q(a2aVar.x);
            c.v(pl.M(5.0f));
            c.s = false;
            fm0 fm0Var = c.h0;
            if (fm0Var != null) {
                fm0Var.g(false);
            }
            op8.r(c, pl.M(6.0f), 4.0f);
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
            um umVar = this.b;
            if (z2) {
                y1aVar.h = y1aVar.M;
                y1aVar.f = y1aVar.N;
                y1aVar.g = y1aVar.O;
                umVar.e(true, 0.0f);
            } else {
                umVar.e(true, 1.0f);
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
        hm0 hm0Var = this.c;
        if (hm0Var != null) {
            Rect rect = pl.Q;
            rect.set(width, i2, y1aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                ha9.h(rectF2, rectF, this.f);
            }
            rect.inset(-pl.M(4.0f), -pl.M(4.0f));
            rect.right = pl.M(1.0f) + rect.right;
            hm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            hm0Var.draw(canvas);
            stb stbVar = a2aVar.c;
            paint.setColor((stbVar == null ? !wtb.I.o() : !stbVar.b()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = pl.M(8.67f);
        y1a y1aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (y1aVar != null ? y1aVar.z : pl.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
