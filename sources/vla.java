// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vla extends mn9 {
    public final PointF a = new PointF();
    public final /* synthetic */ wla b;

    public vla(wla wlaVar) {
        this.b = wlaVar;
    }

    @Override // mn9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        i4b i4bVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        wla wlaVar = this.b;
        rla rlaVar = wlaVar.n2;
        qla qlaVar = wlaVar.b2;
        bn9 bn9Var = wlaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (s3d.b(qlaVar, bn9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + qlaVar.getMeasuredHeight());
            f = f3;
            width = qlaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (s3d.b(rlaVar, bn9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + rlaVar.getMeasuredHeight() + cm.M(12.0f));
        }
        if (height >= f2 || (i4bVar = qlaVar.P) == null) {
            return;
        }
        float height2 = (f2 - height) / i4bVar.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        qlaVar.P.draw(canvas);
        canvas.restore();
    }
}
