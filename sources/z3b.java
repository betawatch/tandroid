// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z3b {
    public final wl4 a;
    public m66 b;
    public final int c;
    public final /* synthetic */ a4b d;

    public z3b(a4b a4bVar, int i) {
        this.d = a4bVar;
        this.c = i;
        wl4 wl4Var = new wl4(a4bVar.getContext());
        wl4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        wl4Var.e = textPaint;
        wl4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        wl4Var.h = paint;
        Paint paint2 = new Paint(1);
        wl4Var.n = paint2;
        wl4Var.x = hm.L(35.0f);
        wl4Var.y = hm.L(22.0f);
        wl4Var.E = hm.L(8.0f);
        wl4Var.F = hm.L(3.5f);
        wl4Var.G = new RectF();
        wl4Var.H = 0.0f;
        textPaint.setTextSize(hm.L(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(hm.N(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(hm.L(2.0f));
        this.a = wl4Var;
        wl4Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        a4bVar.h.addView(wl4Var);
        a4bVar.n.add(this);
    }
}
