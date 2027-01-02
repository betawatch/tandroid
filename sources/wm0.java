// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wm0 extends m3h {
    public NinePatchDrawable d;
    public long e;
    public final /* synthetic */ zm0 g;
    public final lcb a = new lcb();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public wm0(zm0 zm0Var) {
        this.g = zm0Var;
    }

    @Override // m3h
    public final void b(Canvas canvas, f25 f25Var) {
        f25 w = zm0.w(f25Var);
        zm0 zm0Var = this.g;
        c(canvas, im2.l(zm0Var.y, (Color.alpha(zm0Var.y) == 255 || !(w instanceof k25)) ? 0 : ((k25) w).b));
    }

    public final void c(Canvas canvas, int i) {
        zm0 zm0Var = this.g;
        ym0 ym0Var = zm0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(zm0Var.x) == 0) {
            return;
        }
        if (ym0Var.e()) {
            float f = zm0Var.c / 255.0f;
            int q1 = eve.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = eve.q1(f * zm0Var.a0, zm0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(zm0Var.Y, 0.0f, zm0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(ym0Var.k, paint);
            return;
        }
        lcb lcbVar = this.a;
        lcbVar.a = 0L;
        lcbVar.b = false;
        lcbVar.a(i);
        lcbVar.a(zm0Var.x);
        for (float f2 : ym0Var.b) {
            lcbVar.c(f2);
        }
        lcbVar.c(zm0Var.Y);
        lcbVar.c(0.0f);
        lcbVar.c(zm0Var.Z);
        long j = lcbVar.b ? -1L : lcbVar.a;
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            NinePatchDrawable b = n5i.b(this.f, i, ym0Var.b, zm0Var.Y, zm0Var.x, zm0Var.Z, Color.alpha(i) == 255 ? i : 1);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = ym0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(zm0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
