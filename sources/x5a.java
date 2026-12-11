// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x5a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ z5a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5a(z5a z5aVar, Activity activity) {
        super(activity);
        this.b = z5aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z5a z5aVar = this.b;
        RectF rectF = z5aVar.S;
        if (view == z5aVar.O || view == z5aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, am.U1(z5aVar.U, 0.0f, z5aVar.s), getWidth(), am.U1(z5aVar.V, getHeight(), z5aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != z5aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + z5aVar.O.getX(), rectF.centerY() + z5aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, am.U1(z5aVar.U, 0.0f, z5aVar.s), getWidth(), am.U1(z5aVar.V, getHeight(), z5aVar.s));
        canvas.translate(-z5aVar.Q.getX(), -z5aVar.Q.getY());
        canvas.translate(z5aVar.O.getX() + rectF.left, z5aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / z5aVar.Q.getMeasuredWidth(), rectF.height() / z5aVar.Q.getMeasuredHeight(), z5aVar.Q.getX(), z5aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
