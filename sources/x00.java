// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x00 extends xsa {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ z00 N0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x00(z00 z00Var, Context context, ave aveVar, q00 q00Var, t20 t20Var, t20 t20Var2, t20 t20Var3, t20 t20Var4, t20 t20Var5, t20 t20Var6) {
        super(context, aveVar, q00Var, t20Var, null, t20Var2, t20Var3, t20Var4, t20Var5, t20Var6);
        this.N0 = z00Var;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // xsa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.L0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // xsa
    public final int getFinalHeight() {
        return pm.M(288.0f);
    }

    @Override // xsa
    public final float getRealHeight() {
        return pm.M(288.0f);
    }

    @Override // xsa
    public final void k(int i) {
        TextView textView = this.N0.V1;
        if (textView == null || !eve.G1(textView.getBackground(), i, false)) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = pm.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
