// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xpb extends TableLayout {
    public final /* synthetic */ nvb a;
    public final /* synthetic */ zpb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xpb(zpb zpbVar, Context context, nvb nvbVar) {
        super(context);
        this.b = zpbVar;
        this.a = nvbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        zpb zpbVar = this.b;
        RectF rectF = zpbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = zpbVar.s;
        path.rewind();
        path2 = zpbVar.s;
        path2.addRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = zpbVar.r;
        paint.setColor(qo2.f(0.1f, svb.w0(svb.d7, this.a), -1));
        paint.setStrokeWidth(ul.M(1.0f));
        float height = getHeight() / (zpbVar.E.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = fg6.a0;
        TextView textView = zpbVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(ul.M(2.0f));
        path3 = zpbVar.s;
        canvas.drawPath(path3, paint);
    }
}
