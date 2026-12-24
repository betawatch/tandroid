// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp3 implements dq3, x15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq3 b;

    public /* synthetic */ vp3(cq3 cq3Var, byte b) {
        this.a = b;
        this.b = cq3Var;
    }

    public final int a(float f, float f2) {
        cq3 cq3Var = this.b;
        RectF rectF = cq3Var.y;
        if (cq3Var.p(rectF)) {
            return cq3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // x15
    public final void b(Canvas canvas) {
        byte b = this.a;
        cq3 cq3Var = this.b;
        switch (b) {
            case 3:
                d dVar = cq3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                cq3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = cq3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                cq3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
