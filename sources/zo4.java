// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zo4 extends ViewGroup {
    public final /* synthetic */ ap4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo4(ap4 ap4Var, Activity activity) {
        super(activity);
        this.a = ap4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ap4 ap4Var = this.a;
        boolean z = ap4Var.d;
        if (z && svb.k3 != null) {
            int M = z ? ul.M(3.0f) : 0;
            svb.k3.setAlpha(yt7.d4);
            svb.k3.setBounds(M - ul.M(2.0f), M - ul.M(1.0f), ul.M(2.0f) + (ap4Var.A - M), ul.M(2.0f) + (ap4Var.B - M));
            svb.k3.draw(canvas);
            Paint paint = svb.S1;
            if (paint != null) {
                paint.setColor(svb.x0(null, svb.ra, false));
                canvas.drawCircle(ap4Var.A / 2.0f, ap4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - ul.M(0.5f), svb.S1);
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
        ap4 ap4Var = this.a;
        int M = ap4Var.d ? ul.M(3.0f) : 0;
        ap4Var.k.layout(M, M, ap4Var.A - M, ap4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ap4 ap4Var = this.a;
        int M = (ap4Var.d ? ul.M(3.0f) : 0) << 1;
        ap4Var.k.measure(View.MeasureSpec.makeMeasureSpec(ap4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ap4Var.B - M, TLObject.FLAG_30));
    }
}
