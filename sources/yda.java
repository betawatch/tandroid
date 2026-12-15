// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yda extends pg9 {
    public final PointF a = new PointF();
    public final /* synthetic */ zda b;

    public yda(zda zdaVar) {
        this.b = zdaVar;
    }

    @Override // pg9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        kwa kwaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        zda zdaVar = this.b;
        uda udaVar = zdaVar.k2;
        tda tdaVar = zdaVar.Y1;
        eg9 eg9Var = zdaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (itc.b(tdaVar, eg9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + tdaVar.getMeasuredHeight());
            f = f3;
            width = tdaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (itc.b(udaVar, eg9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + udaVar.getMeasuredHeight() + bm.M(12.0f));
        }
        if (height >= f2 || (kwaVar = tdaVar.M) == null) {
            return;
        }
        float height2 = (f2 - height) / kwaVar.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        tdaVar.M.draw(canvas);
        canvas.restore();
    }
}
