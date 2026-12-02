// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y6b {
    public final kn4 a;
    public m86 b;
    public final int c;
    public final /* synthetic */ z6b d;

    public y6b(z6b z6bVar, int i) {
        this.d = z6bVar;
        this.c = i;
        kn4 kn4Var = new kn4(z6bVar.getContext());
        kn4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        kn4Var.e = textPaint;
        kn4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        kn4Var.h = paint;
        Paint paint2 = new Paint(1);
        kn4Var.n = paint2;
        kn4Var.x = ol.M(35.0f);
        kn4Var.y = ol.M(22.0f);
        kn4Var.E = ol.M(8.0f);
        kn4Var.F = ol.M(3.5f);
        kn4Var.G = new RectF();
        kn4Var.H = 0.0f;
        textPaint.setTextSize(ol.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(ol.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(ol.M(2.0f));
        this.a = kn4Var;
        kn4Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        z6bVar.h.addView(kn4Var);
        z6bVar.n.add(this);
    }
}
