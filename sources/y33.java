// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        return ((getHeight() - (r33Var.F + (!z ? gl.m : 0))) - r33Var.E) - gl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - gl.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        jp6 jp6Var;
        float f;
        float f2;
        float f3;
        float f4;
        z33 z33Var = this.d;
        r33 r33Var = z33Var.h;
        int[] iArr = z33Var.y;
        ydb ydbVar = z33Var.a;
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
            float width = ydbVar.getWidth();
            float height = ydbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = z33Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            gl.W1(z33Var.s, rectF, rectF2, rectF);
            float V1 = gl.V1(z33Var.s, gl.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = z33Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = z33Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (z33Var.F) {
                z33Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            jp6 jp6Var2 = z33Var.b.J0;
            if (jp6Var2 != null) {
                f4 = jp6Var2.e;
                f3 = jp6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float S1 = gl.S1(1.0f, (z33Var.b.getScaleX() * (r9.getWidth() / f4)) / ydbVar.getWidth(), f6);
            canvas.scale(S1, S1);
            canvas.rotate(z33Var.b.getRotation() * f6);
            canvas.translate(((z33Var.b.getContentWidth() * f4) / 2.0f) * f6, ((z33Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + gl.M(16.0f)) * f5, (((getContainerHeight() + gl.M(32.0f)) / 2.0f) + r33Var.F + (!(getContext() instanceof BubbleActivity) ? gl.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = z33Var.b.getContentWidth();
            float contentHeight = z33Var.b.getContentHeight();
            jp6 jp6Var3 = z33Var.b.J0;
            if (jp6Var3 != null) {
                f2 = jp6Var3.e;
                f = jp6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float S12 = (gl.S1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float S13 = (gl.S1(1.0f, f, f6) * contentHeight) / 2.0f;
            float S14 = gl.S1(1.0f, 4.0f, f5);
            canvas.clipRect((-S12) * S14, (-S13) * S14, S12 * S14, S13 * S14);
        }
        currentWidth = z33Var.getCurrentWidth();
        d43 d43Var = z33Var.E;
        currentHeight = z33Var.getCurrentHeight();
        int i = d43Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = me4.A(d43Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(d43Var.d * 1.0f, d43Var.e * 1.0f);
        float f9 = (d43Var.f / A) * containerWidth;
        vb8 vb8Var = z33Var.b;
        float S15 = (vb8Var == null || (jp6Var = vb8Var.J0) == null) ? gl.S1(1.0f, f9, f5) : gl.S1(jp6Var.c, f9, f5);
        canvas.scale(S15, S15);
        canvas.translate(d43Var.b * f7 * 1.0f, d43Var.c * f8 * 1.0f);
        float e = z33Var.d.e(false, i) + z33Var.b.getOrientation() + d43Var.g;
        jp6 jp6Var4 = z33Var.b.J0;
        canvas.rotate(jp6Var4 == null ? gl.S1(0.0f, e, z33Var.s) : gl.S1(jp6Var4.d + jp6Var4.k, e, z33Var.s));
        canvas.rotate(z33Var.b.getOrientation());
        lm lmVar = z33Var.c;
        if (z33Var.F) {
            jp6 jp6Var5 = z33Var.b.J0;
            if (jp6Var5 != null && jp6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            i43 i43Var = r33Var.M;
            if (i43Var != null) {
                z = i43Var.j;
            }
            z = false;
        }
        canvas.scale(gl.S1(1.0f, -1.0f, lmVar.d(z)), 1.0f);
        canvas.translate((-z33Var.b.getContentWidth()) / 2.0f, (-z33Var.b.getContentHeight()) / 2.0f);
        vb8 vb8Var2 = z33Var.b;
        Paint paint2 = vb8Var2.H0;
        Bitmap bitmap = vb8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(ep7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
