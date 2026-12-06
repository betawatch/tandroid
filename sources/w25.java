// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class w25 extends jwe {
    public final RenderNode a = cm1.o();
    public final Paint b = new Paint(1);
    public final /* synthetic */ z25 c;

    public w25(z25 z25Var) {
        this.c = z25Var;
    }

    @Override // jwe
    public final void a(Rect rect, RectF rectF) {
        z25 z25Var = this.c;
        if (z25Var.x || !this.a.hasDisplayList()) {
            int width = rect.width();
            int height = rect.height();
            int i = z25Var.y;
            float f = (i == 1 || i == 4) ? height : width;
            a35 a35Var = z25Var.G;
            a35Var.getClass();
            LinearGradient l = z25Var.l(a35Var, f, 0.0f, z25Var.K, 1);
            Paint paint = this.b;
            paint.setShader(l);
            this.a.setPosition(0, 0, width, height);
            this.a.beginRecording().drawRect(0.0f, 0.0f, width, height, paint);
            this.a.endRecording();
            paint.setShader(null);
            z25Var.x = false;
        }
    }

    @Override // jwe
    public final void b() {
        this.a.discardDisplayList();
    }

    @Override // jwe
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override // jwe
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override // jwe
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
