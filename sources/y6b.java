// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y6b {
    public final ln4 a;
    public n86 b;
    public final int c;
    public final /* synthetic */ z6b d;

    public y6b(z6b z6bVar, int i) {
        this.d = z6bVar;
        this.c = i;
        ln4 ln4Var = new ln4(z6bVar.getContext());
        ln4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        ln4Var.e = textPaint;
        ln4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        ln4Var.h = paint;
        Paint paint2 = new Paint(1);
        ln4Var.n = paint2;
        ln4Var.x = pl.M(35.0f);
        ln4Var.y = pl.M(22.0f);
        ln4Var.E = pl.M(8.0f);
        ln4Var.F = pl.M(3.5f);
        ln4Var.G = new RectF();
        ln4Var.H = 0.0f;
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(pl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pl.M(2.0f));
        this.a = ln4Var;
        ln4Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        z6bVar.h.addView(ln4Var);
        z6bVar.n.add(this);
    }
}
