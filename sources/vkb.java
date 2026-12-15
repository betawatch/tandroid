// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vkb extends bq7 {
    private final Path O;
    public final /* synthetic */ zlb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vkb(zlb zlbVar, Activity activity, s83 s83Var, cn0 cn0Var) {
        super(activity, s83Var, cn0Var);
        this.P = zlbVar;
        this.O = new Path();
    }

    @Override // bq7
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
