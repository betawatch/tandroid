// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo3 implements ep3, iz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp3 b;

    public /* synthetic */ vo3(dp3 dp3Var, byte b) {
        this.a = b;
        this.b = dp3Var;
    }

    @Override // iz4
    public final void a(Canvas canvas) {
        byte b = this.a;
        dp3 dp3Var = this.b;
        switch (b) {
            case 3:
                d dVar = dp3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                dp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = dp3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                dp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }

    public final int b(float f, float f2) {
        dp3 dp3Var = this.b;
        RectF rectF = dp3Var.y;
        if (dp3Var.p(rectF)) {
            return dp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }
}
