// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vkb {
    public final ot4 a;
    public uh6 b;
    public final int c;
    public final /* synthetic */ wkb d;

    public vkb(wkb wkbVar, int i) {
        this.d = wkbVar;
        this.c = i;
        ot4 ot4Var = new ot4(wkbVar.getContext());
        ot4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        ot4Var.e = textPaint;
        ot4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        ot4Var.h = paint;
        Paint paint2 = new Paint(1);
        ot4Var.n = paint2;
        ot4Var.x = cn.M(35.0f);
        ot4Var.y = cn.M(22.0f);
        ot4Var.H = cn.M(8.0f);
        ot4Var.I = cn.M(3.5f);
        ot4Var.J = new RectF();
        ot4Var.K = 0.0f;
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(cn.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(cn.M(2.0f));
        this.a = ot4Var;
        ot4Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        wkbVar.h.addView(ot4Var);
        wkbVar.n.add(this);
    }
}
