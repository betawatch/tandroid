// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zva extends tza {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final /* synthetic */ fwa K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zva(fwa fwaVar, Context context, atb atbVar, ona onaVar, i10 i10Var, i10 i10Var2, i10 i10Var3, i10 i10Var4, i10 i10Var5, i10 i10Var6) {
        super(context, atbVar, onaVar, i10Var, null, i10Var2, i10Var3, i10Var4, i10Var5, i10Var6);
        this.K0 = fwaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override // tza
    public final void d(zya zyaVar) {
        super.d(zyaVar);
        this.K0.X0(true);
    }

    @Override // tza, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // tza
    public final int getFinalHeight() {
        return gl.M(315.0f);
    }

    @Override // tza
    public final float getRealHeight() {
        return gl.M(315.0f);
    }

    @Override // tza
    public final void k(int i) {
        fwa fwaVar = this.K0;
        ImageView imageView = fwaVar.e2;
        ImageView imageView2 = fwaVar.d2;
        if (imageView2 != null && etb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && etb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (o81 o81Var : fwaVar.Q1) {
            Drawable background = o81Var.getBackground();
            hn hnVar = (hn) o81Var.d;
            if (etb.F1(background, i, false)) {
                o81Var.invalidate();
            }
            int f = yn2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (hnVar.getSizeableBackground() instanceof kza) {
                ((kza) hnVar.getSizeableBackground()).b.setColor(HSVToColor);
                hnVar.invalidate();
            } else if (etb.F1(hnVar.getSizeableBackground(), HSVToColor, false)) {
                hnVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = gl.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
