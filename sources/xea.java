// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xea extends FrameLayout {
    private final Path a;
    public final /* synthetic */ zea b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xea(zea zeaVar, Activity activity) {
        super(activity);
        this.b = zeaVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zea zeaVar = this.b;
        RectF rectF = zeaVar.V;
        if (view == zeaVar.R || view == zeaVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, cm.U1(zeaVar.Y, 0.0f, zeaVar.s), getWidth(), cm.U1(zeaVar.Z, getHeight(), zeaVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != zeaVar.T) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (zeaVar.X == null) {
            this.a.rewind();
            this.a.addCircle(rectF.centerX() + zeaVar.R.getX(), rectF.centerY() + zeaVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        canvas.clipRect(0.0f, cm.U1(zeaVar.Y, 0.0f, zeaVar.s), getWidth(), cm.U1(zeaVar.Z, getHeight(), zeaVar.s));
        canvas.translate(-zeaVar.T.getX(), -zeaVar.T.getY());
        canvas.translate(zeaVar.R.getX() + rectF.left, zeaVar.R.getY() + rectF.top);
        canvas.scale(rectF.width() / zeaVar.T.getMeasuredWidth(), rectF.height() / zeaVar.T.getMeasuredHeight(), zeaVar.T.getX(), zeaVar.T.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
