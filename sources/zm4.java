// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zm4 extends ViewGroup {
    public final /* synthetic */ an4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm4(an4 an4Var, Activity activity) {
        super(activity);
        this.a = an4Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        an4 an4Var = this.a;
        boolean z = an4Var.d;
        if (z && brb.k3 != null) {
            int L = z ? hm.L(3.0f) : 0;
            brb.k3.setAlpha(op7.d4);
            brb.k3.setBounds(L - hm.L(2.0f), L - hm.L(1.0f), hm.L(2.0f) + (an4Var.A - L), hm.L(2.0f) + (an4Var.B - L));
            brb.k3.draw(canvas);
            Paint paint = brb.S1;
            if (paint != null) {
                paint.setColor(brb.w0(null, brb.ra, false));
                canvas.drawCircle(an4Var.A / 2.0f, an4Var.B / 2.0f, ((r2 - (L << 1)) / 2.0f) - hm.L(0.5f), brb.S1);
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
        an4 an4Var = this.a;
        int L = an4Var.d ? hm.L(3.0f) : 0;
        an4Var.k.layout(L, L, an4Var.A - L, an4Var.B - L);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        an4 an4Var = this.a;
        int L = (an4Var.d ? hm.L(3.0f) : 0) << 1;
        an4Var.k.measure(View.MeasureSpec.makeMeasureSpec(an4Var.A - L, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an4Var.B - L, TLObject.FLAG_30));
    }
}
