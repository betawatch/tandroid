// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wjb {
    public final mt4 a;
    public sh6 b;
    public final int c;
    public final /* synthetic */ xjb d;

    public wjb(xjb xjbVar, int i) {
        this.d = xjbVar;
        this.c = i;
        mt4 mt4Var = new mt4(xjbVar.getContext());
        mt4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        mt4Var.e = textPaint;
        mt4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        mt4Var.h = paint;
        Paint paint2 = new Paint(1);
        mt4Var.n = paint2;
        mt4Var.x = cn.M(35.0f);
        mt4Var.y = cn.M(22.0f);
        mt4Var.H = cn.M(8.0f);
        mt4Var.I = cn.M(3.5f);
        mt4Var.J = new RectF();
        mt4Var.K = 0.0f;
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(cn.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(cn.M(2.0f));
        this.a = mt4Var;
        mt4Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        xjbVar.h.addView(mt4Var);
        xjbVar.n.add(this);
    }
}
