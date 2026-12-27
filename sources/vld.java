// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vld extends TableLayout {
    public final /* synthetic */ krd a;
    public final /* synthetic */ xld b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vld(xld xldVar, Context context, krd krdVar) {
        super(context);
        this.b = xldVar;
        this.a = krdVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        xld xldVar = this.b;
        RectF rectF = xldVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = xldVar.s;
        path.rewind();
        path2 = xldVar.s;
        path2.addRoundRect(rectF, an.M(6.0f), an.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = xldVar.r;
        paint.setColor(gr2.f(0.1f, ord.u0(ord.X6, this.a), -1));
        paint.setStrokeWidth(an.M(1.0f));
        float height = getHeight() / (xldVar.H.getVisibility() == 0 ? 5.0f : 4.0f);
        for (int i = 1; i <= 4; i++) {
            float f = height * i;
            canvas.drawLine(0.0f, f, getWidth(), f, paint);
        }
        boolean z = qo6.a0;
        TextView textView = xldVar.e;
        float right = z ? textView.getRight() : textView.getLeft();
        canvas.drawLine(right, 0.0f, right, getHeight(), paint);
        paint.setStrokeWidth(an.M(2.0f));
        path3 = xldVar.s;
        canvas.drawPath(path3, paint);
    }
}
