// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z4b {
    public final tl4 a;
    public v66 b;
    public final int c;
    public final /* synthetic */ a5b d;

    public z4b(a5b a5bVar, int i) {
        this.d = a5bVar;
        this.c = i;
        tl4 tl4Var = new tl4(a5bVar.getContext());
        tl4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        tl4Var.e = textPaint;
        tl4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        tl4Var.h = paint;
        Paint paint2 = new Paint(1);
        tl4Var.n = paint2;
        tl4Var.x = hl.M(35.0f);
        tl4Var.y = hl.M(22.0f);
        tl4Var.E = hl.M(8.0f);
        tl4Var.F = hl.M(3.5f);
        tl4Var.G = new RectF();
        tl4Var.H = 0.0f;
        textPaint.setTextSize(hl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(hl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(hl.M(2.0f));
        this.a = tl4Var;
        tl4Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        a5bVar.h.addView(tl4Var);
        a5bVar.n.add(this);
    }
}
