// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class w53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ x53 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w53(x53 x53Var, Context context) {
        super(context);
        this.d = x53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        p53 p53Var = this.d.h;
        return ((getHeight() - (p53Var.F + (!z ? am.m : 0))) - p53Var.E) - am.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - am.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        nt6 nt6Var;
        float f;
        float f2;
        float f3;
        float f4;
        x53 x53Var = this.d;
        p53 p53Var = x53Var.h;
        int[] iArr = x53Var.y;
        qjb qjbVar = x53Var.a;
        if (x53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (x53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (x53Var.s < 1.0f) {
            this.b.rewind();
            float width = qjbVar.getWidth();
            float height = qjbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = x53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = am.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            am.Y1(x53Var.s, rectF, rectF2, rectF);
            float X1 = am.X1(x53Var.s, am.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = x53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = x53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (x53Var.F) {
                x53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            nt6 nt6Var2 = x53Var.b.J0;
            if (nt6Var2 != null) {
                f4 = nt6Var2.e;
                f3 = nt6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U1 = am.U1(1.0f, (x53Var.b.getScaleX() * (r9.getWidth() / f4)) / qjbVar.getWidth(), f6);
            canvas.scale(U1, U1);
            canvas.rotate(x53Var.b.getRotation() * f6);
            canvas.translate(((x53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((x53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + am.M(16.0f)) * f5, (((getContainerHeight() + am.M(32.0f)) / 2.0f) + p53Var.F + (!(getContext() instanceof BubbleActivity) ? am.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = x53Var.b.getContentWidth();
            float contentHeight = x53Var.b.getContentHeight();
            nt6 nt6Var3 = x53Var.b.J0;
            if (nt6Var3 != null) {
                f2 = nt6Var3.e;
                f = nt6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U12 = (am.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U13 = (am.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U14 = am.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U12) * U14, (-U13) * U14, U12 * U14, U13 * U14);
        }
        currentWidth = x53Var.getCurrentWidth();
        b63 b63Var = x53Var.E;
        currentHeight = x53Var.getCurrentHeight();
        int i = b63Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = ah4.A(b63Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(b63Var.d * 1.0f, b63Var.e * 1.0f);
        float f9 = (b63Var.f / A) * containerWidth;
        hh8 hh8Var = x53Var.b;
        float U15 = (hh8Var == null || (nt6Var = hh8Var.J0) == null) ? am.U1(1.0f, f9, f5) : am.U1(nt6Var.c, f9, f5);
        canvas.scale(U15, U15);
        canvas.translate(b63Var.b * f7 * 1.0f, b63Var.c * f8 * 1.0f);
        float e = x53Var.d.e(false, i) + x53Var.b.getOrientation() + b63Var.g;
        nt6 nt6Var4 = x53Var.b.J0;
        canvas.rotate(nt6Var4 == null ? am.U1(0.0f, e, x53Var.s) : am.U1(nt6Var4.d + nt6Var4.k, e, x53Var.s));
        canvas.rotate(x53Var.b.getOrientation());
        fn fnVar = x53Var.c;
        if (x53Var.F) {
            nt6 nt6Var5 = x53Var.b.J0;
            if (nt6Var5 != null && nt6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            g63 g63Var = p53Var.M;
            if (g63Var != null) {
                z = g63Var.j;
            }
            z = false;
        }
        canvas.scale(am.U1(1.0f, -1.0f, fnVar.d(z)), 1.0f);
        canvas.translate((-x53Var.b.getContentWidth()) / 2.0f, (-x53Var.b.getContentHeight()) / 2.0f);
        hh8 hh8Var2 = x53Var.b;
        Paint paint2 = hh8Var2.H0;
        Bitmap bitmap = hh8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(ru7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
