// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wx9 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ yx9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx9(yx9 yx9Var, Activity activity) {
        super(activity);
        this.b = yx9Var;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yx9 yx9Var = this.b;
        RectF rectF = yx9Var.V;
        if (view == yx9Var.R || view == yx9Var.y) {
            canvas.save();
            canvas.clipRect(0.0f, pm.V1(yx9Var.Y, 0.0f, yx9Var.s), getWidth(), pm.V1(yx9Var.Z, getHeight(), yx9Var.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != yx9Var.T) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (yx9Var.X == null) {
            this.a.rewind();
            this.a.addCircle(rectF.centerX() + yx9Var.R.getX(), rectF.centerY() + yx9Var.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        canvas.clipRect(0.0f, pm.V1(yx9Var.Y, 0.0f, yx9Var.s), getWidth(), pm.V1(yx9Var.Z, getHeight(), yx9Var.s));
        canvas.translate(-yx9Var.T.getX(), -yx9Var.T.getY());
        canvas.translate(yx9Var.R.getX() + rectF.left, yx9Var.R.getY() + rectF.top);
        canvas.scale(rectF.width() / yx9Var.T.getMeasuredWidth(), rectF.height() / yx9Var.T.getMeasuredHeight(), yx9Var.T.getX(), yx9Var.T.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
