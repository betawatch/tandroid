// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class xib extends zo7 {
    private final Path O;
    public final /* synthetic */ bkb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xib(bkb bkbVar, Activity activity, e83 e83Var, cn0 cn0Var) {
        super(activity, e83Var, cn0Var);
        this.P = bkbVar;
        this.O = new Path();
    }

    @Override // zo7
    public final void a(gn0 gn0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            gn0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
