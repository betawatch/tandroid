// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x00 extends lcb {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ short N0;
    public final /* synthetic */ c10 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public x00(c10 c10Var, Context context, f6c f6cVar, a00 a00Var, p20 p20Var, p20 p20Var2, p20 p20Var3, p20 p20Var4, p20 p20Var5, p20 p20Var6, int i) {
        super(context, f6cVar, a00Var, p20Var, null, p20Var2, p20Var3, p20Var4, p20Var5, p20Var6);
        this.O0 = c10Var;
        this.N0 = i;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // lcb, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.L0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // lcb
    public final int getFinalHeight() {
        return cm.M(this.N0);
    }

    @Override // lcb
    public final float getRealHeight() {
        return cm.M(this.N0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        z00 z00Var = this.O0.W1;
        if (z00Var != null) {
            z00Var.invalidate();
        }
    }

    @Override // lcb
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cm.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
