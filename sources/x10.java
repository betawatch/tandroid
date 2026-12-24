// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x10 extends ieb {
    Path L0;
    public final float[] M0;
    public final /* synthetic */ short N0;
    public final /* synthetic */ c20 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public x10(c20 c20Var, Context context, h8c h8cVar, h00 h00Var, q30 q30Var, q30 q30Var2, q30 q30Var3, q30 q30Var4, q30 q30Var5, q30 q30Var6, int i) {
        super(context, h8cVar, h00Var, q30Var, null, q30Var2, q30Var3, q30Var4, q30Var5, q30Var6);
        this.O0 = c20Var;
        this.N0 = i;
        this.L0 = new Path();
        this.M0 = new float[8];
    }

    @Override // ieb, android.view.ViewGroup, android.view.View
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

    @Override // ieb
    public final int getFinalHeight() {
        return cn.M(this.N0);
    }

    @Override // ieb
    public final float getRealHeight() {
        return cn.M(this.N0);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        z10 z10Var = this.O0.W1;
        if (z10Var != null) {
            z10Var.invalidate();
        }
    }

    @Override // ieb
    public final void k(int i) {
        this.O0.W1.setRibbonColor(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cn.M(12.0f);
        float[] fArr = this.M0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.L0.rewind();
        this.L0.addRoundRect(0.0f, 0.0f, i, i2, this.M0, Path.Direction.CW);
    }
}
