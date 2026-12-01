// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class v9a extends ic9 {
    public final PointF a = new PointF();
    public final /* synthetic */ w9a b;

    public v9a(w9a w9aVar) {
        this.b = w9aVar;
    }

    @Override // ic9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        iv8 iv8Var;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        w9a w9aVar = this.b;
        r9a r9aVar = w9aVar.k2;
        q9a q9aVar = w9aVar.Y1;
        ub9 ub9Var = w9aVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (eoc.b(q9aVar, ub9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + q9aVar.getMeasuredHeight());
            f = f3;
            width = q9aVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (eoc.b(r9aVar, ub9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + r9aVar.getMeasuredHeight() + gl.M(12.0f));
        }
        if (height >= f2 || (iv8Var = q9aVar.M) == null) {
            return;
        }
        float height2 = (f2 - height) / iv8Var.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        q9aVar.M.draw(canvas);
        canvas.restore();
    }
}
