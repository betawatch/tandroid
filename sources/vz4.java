// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class vz4 extends oqe {
    public final RenderNode a = xk1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ yz4 c;

    public vz4(yz4 yz4Var) {
        this.c = yz4Var;
    }

    @Override // oqe
    public final void a(Rect rect, RectF rectF) {
        yz4 yz4Var = this.c;
        if (yz4Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = yz4Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            zz4 zz4Var = yz4Var.G;
            zz4Var.getClass();
            LinearGradient l = yz4Var.l(zz4Var, f, 0.0f, yz4Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            yz4Var.x = false;
        }
    }

    @Override // oqe
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // oqe
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // oqe
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // oqe
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
