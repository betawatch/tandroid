// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class y33 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ z33 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y33(z33 z33Var, Context context) {
        super(context);
        this.d = z33Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        r33 r33Var = this.d.h;
        return ((getHeight() - (r33Var.I + (!z ? pm.m : 0))) - r33Var.H) - pm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - pm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        wr6 wr6Var;
        float f;
        float f2;
        float f3;
        float f4;
        z33 z33Var = this.d;
        r33 r33Var = z33Var.h;
        int[] iArr = z33Var.y;
        deb debVar = z33Var.a;
        if (z33Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (z33Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (z33Var.s < 1.0f) {
            this.b.rewind();
            float width = debVar.getWidth();
            float height = debVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = z33Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pm.Z1(z33Var.s, rectF, rectF2, rectF);
            float Y1 = pm.Y1(z33Var.s, pm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = z33Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = z33Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (z33Var.I) {
                z33Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            wr6 wr6Var2 = z33Var.b.M0;
            if (wr6Var2 != null) {
                f4 = wr6Var2.e;
                f3 = wr6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = pm.V1(1.0f, (z33Var.b.getScaleX() * (r9.getWidth() / f4)) / debVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(z33Var.b.getRotation() * f6);
            canvas.translate(((z33Var.b.getContentWidth() * f4) / 2.0f) * f6, ((z33Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + pm.M(16.0f)) * f5, (((getContainerHeight() + pm.M(32.0f)) / 2.0f) + r33Var.I + (!(getContext() instanceof BubbleActivity) ? pm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = z33Var.b.getContentWidth();
            float contentHeight = z33Var.b.getContentHeight();
            wr6 wr6Var3 = z33Var.b.M0;
            if (wr6Var3 != null) {
                f2 = wr6Var3.e;
                f = wr6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (pm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (pm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = pm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = z33Var.getCurrentWidth();
        d43 d43Var = z33Var.H;
        currentHeight = z33Var.getCurrentHeight();
        int i = d43Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = of4.A(d43Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(d43Var.d * 1.0f, d43Var.e * 1.0f);
        float f9 = (d43Var.f / A) * containerWidth;
        bf8 bf8Var = z33Var.b;
        float V15 = (bf8Var == null || (wr6Var = bf8Var.M0) == null) ? pm.V1(1.0f, f9, f5) : pm.V1(wr6Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(d43Var.b * f7 * 1.0f, d43Var.c * f8 * 1.0f);
        float f10 = z33Var.d.f(false, i) + z33Var.b.getOrientation() + d43Var.g;
        wr6 wr6Var4 = z33Var.b.M0;
        canvas.rotate(wr6Var4 == null ? pm.V1(0.0f, f10, z33Var.s) : pm.V1(wr6Var4.d + wr6Var4.k, f10, z33Var.s));
        canvas.rotate(z33Var.b.getOrientation());
        un unVar = z33Var.c;
        if (z33Var.I) {
            wr6 wr6Var5 = z33Var.b.M0;
            if (wr6Var5 != null && wr6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            i43 i43Var = r33Var.P;
            if (i43Var != null) {
                z = i43Var.j;
            }
            z = false;
        }
        canvas.scale(pm.V1(1.0f, -1.0f, unVar.e(z)), 1.0f);
        canvas.translate((-z33Var.b.getContentWidth()) / 2.0f, (-z33Var.b.getContentHeight()) / 2.0f);
        bf8 bf8Var2 = z33Var.b;
        Paint paint2 = bf8Var2.K0;
        Bitmap bitmap = bf8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(ws7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
