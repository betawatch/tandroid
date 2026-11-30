// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ym4 extends ViewGroup {
    public final /* synthetic */ zm4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym4(zm4 zm4Var, Activity activity) {
        super(activity);
        this.a = zm4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zm4 zm4Var = this.a;
        boolean z = zm4Var.d;
        if (z && xrb.k3 != null) {
            int M = z ? hl.M(3.0f) : 0;
            xrb.k3.setAlpha(lq7.d4);
            xrb.k3.setBounds(M - hl.M(2.0f), M - hl.M(1.0f), hl.M(2.0f) + (zm4Var.A - M), hl.M(2.0f) + (zm4Var.B - M));
            xrb.k3.draw(canvas);
            Paint paint = xrb.S1;
            if (paint != null) {
                paint.setColor(xrb.w0(null, xrb.ra, false));
                canvas.drawCircle(zm4Var.A / 2.0f, zm4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - hl.M(0.5f), xrb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.a.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(r0.A / r0.k.getWidth(), r0.B / r0.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zm4 zm4Var = this.a;
        int M = zm4Var.d ? hl.M(3.0f) : 0;
        zm4Var.k.layout(M, M, zm4Var.A - M, zm4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        zm4 zm4Var = this.a;
        int M = (zm4Var.d ? hl.M(3.0f) : 0) << 1;
        zm4Var.k.measure(View.MeasureSpec.makeMeasureSpec(zm4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zm4Var.B - M, TLObject.FLAG_30));
    }
}
