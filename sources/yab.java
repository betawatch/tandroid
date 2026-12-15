// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yab {
    public final no4 a;
    public cb6 b;
    public final int c;
    public final /* synthetic */ zab d;

    public yab(zab zabVar, int i) {
        this.d = zabVar;
        this.c = i;
        no4 no4Var = new no4(zabVar.getContext());
        no4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        no4Var.e = textPaint;
        no4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        no4Var.h = paint;
        Paint paint2 = new Paint(1);
        no4Var.n = paint2;
        no4Var.x = bm.M(35.0f);
        no4Var.y = bm.M(22.0f);
        no4Var.E = bm.M(8.0f);
        no4Var.F = bm.M(3.5f);
        no4Var.G = new RectF();
        no4Var.H = 0.0f;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(bm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(bm.M(2.0f));
        this.a = no4Var;
        no4Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        zabVar.h.addView(no4Var);
        zabVar.n.add(this);
    }
}
