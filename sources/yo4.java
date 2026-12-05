// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yo4 extends ViewGroup {
    public final /* synthetic */ zo4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(zo4 zo4Var, Activity activity) {
        super(activity);
        this.a = zo4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zo4 zo4Var = this.a;
        boolean z = zo4Var.d;
        if (z && lvb.k3 != null) {
            int M = z ? pl.M(3.0f) : 0;
            lvb.k3.setAlpha(rt7.d4);
            lvb.k3.setBounds(M - pl.M(2.0f), M - pl.M(1.0f), pl.M(2.0f) + (zo4Var.A - M), pl.M(2.0f) + (zo4Var.B - M));
            lvb.k3.draw(canvas);
            Paint paint = lvb.S1;
            if (paint != null) {
                paint.setColor(lvb.w0(null, lvb.ra, false));
                canvas.drawCircle(zo4Var.A / 2.0f, zo4Var.B / 2.0f, ((r2 - (M << 1)) / 2.0f) - pl.M(0.5f), lvb.S1);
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
        zo4 zo4Var = this.a;
        int M = zo4Var.d ? pl.M(3.0f) : 0;
        zo4Var.k.layout(M, M, zo4Var.A - M, zo4Var.B - M);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        zo4 zo4Var = this.a;
        int M = (zo4Var.d ? pl.M(3.0f) : 0) << 1;
        zo4Var.k.measure(View.MeasureSpec.makeMeasureSpec(zo4Var.A - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zo4Var.B - M, TLObject.FLAG_30));
    }
}
