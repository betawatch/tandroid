// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn3 implements io3, my4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho3 b;

    public /* synthetic */ zn3(ho3 ho3Var, byte b) {
        this.a = b;
        this.b = ho3Var;
    }

    @Override // my4
    public final void a(Canvas canvas) {
        byte b = this.a;
        ho3 ho3Var = this.b;
        switch (b) {
            case 3:
                d dVar = ho3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                ho3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = ho3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                ho3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }

    public final int b(float f, float f2) {
        ho3 ho3Var = this.b;
        RectF rectF = ho3Var.y;
        if (ho3Var.p(rectF)) {
            return ho3Var.x.a(f, f2, rectF);
        }
        return 0;
    }
}
