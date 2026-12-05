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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x7c extends FrameLayout {
    public final bf0 a;
    public final Paint b;
    public final RectF c;
    public final um d;
    public w7c e;
    public String f;
    public em h;
    public int n;
    public boolean r;
    public final /* synthetic */ z7c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7c(z7c z7cVar, Context context) {
        super(context);
        this.s = z7cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new um(this, 0L, 260L, j63.h);
        setWillNotDraw(false);
        x6f.a(this);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        addView(bf0Var, j0f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        w7c w7cVar = this.e;
        if (w7cVar != null) {
            long j = w7cVar.a;
            z7c z7cVar = this.s;
            if (j == 0 ? w7cVar.b.equals(z7cVar.W) : j == z7cVar.V) {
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
        z7c z7cVar = this.s;
        TextPaint textPaint = z7cVar.l0;
        hvb hvbVar = z7cVar.e;
        float e = this.d.e(false, this.r ? 1.0f : 0.0f);
        int v0 = lvb.v0(lvb.tk, hvbVar);
        RectF rectF = this.c;
        rectF.set(pl.M(3.0f), (getHeight() - pl.M(28.0f)) / 2.0f, getWidth() - pl.M(3.0f), (pl.M(28.0f) + getHeight()) / 2.0f);
        int f = mo2.f(e, lvb.v0(lvb.O5, hvbVar), v0);
        Paint paint = this.b;
        paint.setColor(f);
        canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
        int f2 = mo2.f(e, lvb.v0(lvb.G6, hvbVar), lvb.v0(lvb.wk, hvbVar));
        em emVar = this.h;
        if (emVar != null && this.n != f2) {
            this.n = f2;
            emVar.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f2);
            canvas.drawText(this.f, pl.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = pl.M(44.0f);
        } else {
            M = pl.M(15.0f) + pl.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), i2);
    }
}
