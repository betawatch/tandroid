// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x6b {
    public final jn4 a;
    public l86 b;
    public final int c;
    public final /* synthetic */ y6b d;

    public x6b(y6b y6bVar, int i) {
        this.d = y6bVar;
        this.c = i;
        jn4 jn4Var = new jn4(y6bVar.getContext());
        jn4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        jn4Var.e = textPaint;
        jn4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        jn4Var.h = paint;
        Paint paint2 = new Paint(1);
        jn4Var.n = paint2;
        jn4Var.x = ol.M(35.0f);
        jn4Var.y = ol.M(22.0f);
        jn4Var.E = ol.M(8.0f);
        jn4Var.F = ol.M(3.5f);
        jn4Var.G = new RectF();
        jn4Var.H = 0.0f;
        textPaint.setTextSize(ol.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(ol.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(ol.M(2.0f));
        this.a = jn4Var;
        jn4Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        y6bVar.h.addView(jn4Var);
        y6bVar.n.add(this);
    }
}
