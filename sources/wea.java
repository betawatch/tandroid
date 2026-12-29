// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wea extends mh9 {
    public final PointF a = new PointF();
    public final /* synthetic */ xea b;

    public wea(xea xeaVar) {
        this.b = xeaVar;
    }

    @Override // mh9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        rwa rwaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        xea xeaVar = this.b;
        sea seaVar = xeaVar.n2;
        rea reaVar = xeaVar.b2;
        ch9 ch9Var = xeaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (tjf.b(reaVar, ch9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + reaVar.getMeasuredHeight());
            f = f3;
            width = reaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (tjf.b(seaVar, ch9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + seaVar.getMeasuredHeight() + nm.M(12.0f));
        }
        if (height >= f2 || (rwaVar = reaVar.P) == null) {
            return;
        }
        float height2 = (f2 - height) / rwaVar.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        reaVar.P.draw(canvas);
        canvas.restore();
    }
}
