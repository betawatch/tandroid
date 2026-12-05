// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xhb extends zn7 {
    private final Path O;
    public final /* synthetic */ bjb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xhb(bjb bjbVar, Activity activity, w73 w73Var, rm0 rm0Var) {
        super(activity, w73Var, rm0Var);
        this.P = bjbVar;
        this.O = new Path();
    }

    @Override // zn7
    public final void a(vm0 vm0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            vm0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
