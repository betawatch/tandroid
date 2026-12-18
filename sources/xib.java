// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xib {
    public final is4 a;
    public lg6 b;
    public final int c;
    public final /* synthetic */ yib d;

    public xib(yib yibVar, int i) {
        this.d = yibVar;
        this.c = i;
        is4 is4Var = new is4(yibVar.getContext());
        is4Var.c = true;
        TextPaint textPaint = new TextPaint(1);
        is4Var.e = textPaint;
        is4Var.f = new Paint(1);
        Paint paint = new Paint(1);
        is4Var.h = paint;
        Paint paint2 = new Paint(1);
        is4Var.n = paint2;
        is4Var.x = cm.M(35.0f);
        is4Var.y = cm.M(22.0f);
        is4Var.H = cm.M(8.0f);
        is4Var.I = cm.M(3.5f);
        is4Var.J = new RectF();
        is4Var.K = 0.0f;
        textPaint.setTextSize(cm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(cm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(cm.M(2.0f));
        this.a = is4Var;
        is4Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        yibVar.h.addView(is4Var);
        yibVar.n.add(this);
    }
}
