// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x8c extends FrameLayout {
    public final lf0 a;
    public final Paint b;
    public final RectF c;
    public final gn d;
    public w8c e;
    public String f;
    public qm h;
    public int n;
    public boolean r;
    public final /* synthetic */ z8c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8c(z8c z8cVar, Context context) {
        super(context);
        this.s = z8cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new gn(this, 0L, 260L, t63.h);
        setWillNotDraw(false);
        w7f.a(this);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, k1f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        w8c w8cVar = this.e;
        if (w8cVar != null) {
            long j = w8cVar.a;
            z8c z8cVar = this.s;
            if (j == 0 ? w8cVar.b.equals(z8cVar.W) : j == z8cVar.V) {
                z2 = true;
                this.r = z2;
                if (!z) {
                    this.d.e(true, z2 ? 1.0f : 0.0f);
                }
                invalidate();
            }
        }
        z2 = false;
        this.r = z2;
        if (!z) {
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        z8c z8cVar = this.s;
        TextPaint textPaint = z8cVar.l0;
        iwb iwbVar = z8cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int w0 = nwb.w0(nwb.rk, iwbVar);
        RectF rectF = this.c;
        rectF.set(bm.M(3.0f), (getHeight() - bm.M(28.0f)) / 2.0f, getWidth() - bm.M(3.0f), (bm.M(28.0f) + getHeight()) / 2.0f);
        int f = vo2.f(e, nwb.w0(nwb.O5, iwbVar), w0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
        int f2 = vo2.f(e, nwb.w0(nwb.G6, iwbVar), nwb.w0(nwb.uk, iwbVar));
        qm qmVar = this.h;
        if (qmVar != null && this.n != f2) {
            this.n = f2;
            qmVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, bm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = bm.M(44.0f);
        } else {
            M = bm.M(15.0f) + bm.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
