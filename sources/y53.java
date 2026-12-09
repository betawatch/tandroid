// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class y53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ z53 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y53(z53 z53Var, Context context) {
        super(context);
        this.d = z53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        r53 r53Var = this.d.h;
        return ((getHeight() - (r53Var.F + (!z ? bm.m : 0))) - r53Var.E) - bm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - bm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        zt6 zt6Var;
        float f;
        float f2;
        float f3;
        float f4;
        z53 z53Var = this.d;
        r53 r53Var = z53Var.h;
        int[] iArr = z53Var.y;
        vjb vjbVar = z53Var.a;
        if (z53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (z53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (z53Var.s < 1.0f) {
            this.b.rewind();
            float width = vjbVar.getWidth();
            float height = vjbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = z53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Y1(z53Var.s, rectF, rectF2, rectF);
            float X1 = bm.X1(z53Var.s, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = z53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = z53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (z53Var.F) {
                z53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            zt6 zt6Var2 = z53Var.b.J0;
            if (zt6Var2 != null) {
                f4 = zt6Var2.e;
                f3 = zt6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U1 = bm.U1(1.0f, (z53Var.b.getScaleX() * (r9.getWidth() / f4)) / vjbVar.getWidth(), f6);
            canvas.scale(U1, U1);
            canvas.rotate(z53Var.b.getRotation() * f6);
            canvas.translate(((z53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((z53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + bm.M(16.0f)) * f5, (((getContainerHeight() + bm.M(32.0f)) / 2.0f) + r53Var.F + (!(getContext() instanceof BubbleActivity) ? bm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = z53Var.b.getContentWidth();
            float contentHeight = z53Var.b.getContentHeight();
            zt6 zt6Var3 = z53Var.b.J0;
            if (zt6Var3 != null) {
                f2 = zt6Var3.e;
                f = zt6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U12 = (bm.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U13 = (bm.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U14 = bm.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U12) * U14, (-U13) * U14, U12 * U14, U13 * U14);
        }
        currentWidth = z53Var.getCurrentWidth();
        d63 d63Var = z53Var.E;
        currentHeight = z53Var.getCurrentHeight();
        int i = d63Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = bh4.A(d63Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(d63Var.d * 1.0f, d63Var.e * 1.0f);
        float f9 = (d63Var.f / A) * containerWidth;
        qh8 qh8Var = z53Var.b;
        float U15 = (qh8Var == null || (zt6Var = qh8Var.J0) == null) ? bm.U1(1.0f, f9, f5) : bm.U1(zt6Var.c, f9, f5);
        canvas.scale(U15, U15);
        canvas.translate(d63Var.b * f7 * 1.0f, d63Var.c * f8 * 1.0f);
        float e = z53Var.d.e(false, i) + z53Var.b.getOrientation() + d63Var.g;
        zt6 zt6Var4 = z53Var.b.J0;
        canvas.rotate(zt6Var4 == null ? bm.U1(0.0f, e, z53Var.s) : bm.U1(zt6Var4.d + zt6Var4.k, e, z53Var.s));
        canvas.rotate(z53Var.b.getOrientation());
        gn gnVar = z53Var.c;
        if (z53Var.F) {
            zt6 zt6Var5 = z53Var.b.J0;
            if (zt6Var5 != null && zt6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            i63 i63Var = r53Var.M;
            if (i63Var != null) {
                z = i63Var.j;
            }
            z = false;
        }
        canvas.scale(bm.U1(1.0f, -1.0f, gnVar.d(z)), 1.0f);
        canvas.translate((-z53Var.b.getContentWidth()) / 2.0f, (-z53Var.b.getContentHeight()) / 2.0f);
        qh8 qh8Var2 = z53Var.b;
        Paint paint2 = qh8Var2.H0;
        Bitmap bitmap = qh8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(dv7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
