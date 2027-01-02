// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vm0 extends m3h {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final /* synthetic */ zm0 c;

    public vm0(zm0 zm0Var) {
        this.c = zm0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override // m3h
    public final void b(Canvas canvas, f25 f25Var) {
        zm0 zm0Var = this.c;
        ym0 ym0Var = zm0Var.V;
        int i = zm0Var.c;
        if (i != 0) {
            int q1 = eve.q1(i / 255.0f, zm0Var.y);
            if (Color.alpha(zm0Var.x) > 0 && i == 255) {
                float f = zm0Var.a0;
                if (f > 0.0f) {
                    float f2 = zm0Var.Y;
                    float f3 = zm0Var.Z;
                    int q12 = eve.q1(f, zm0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, q12);
                    ym0Var.d(canvas, paint, zm0Var.X);
                }
            }
            Rect rect = ym0Var.m;
            float f4 = rect.left;
            float f5 = zm0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = zm0Var.e;
            float f9 = f7 + f8;
            float f10 = rect.right;
            float f11 = f10 + f5;
            float f12 = rect.bottom;
            float f13 = f12 + f8;
            boolean z = i != 255;
            if (z) {
                canvas.saveLayerAlpha(f4, f7, f10, f12, i);
            }
            canvas.save();
            canvas.clipPath(ym0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            f25Var.f(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(q1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(q1);
                ym0Var.c(canvas, paint2);
            }
            if (z) {
                canvas.restore();
            }
        }
    }
}
