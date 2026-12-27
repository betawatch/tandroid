// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xrd extends FrameLayout {
    public LinearGradient a;
    public int b;
    public final Paint c;
    public final Paint d;
    public final hqa e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ atd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xrd(atd atdVar, Context context, boolean z) {
        super(context);
        this.h = atdVar;
        this.f = z;
        Paint paint = new Paint(3);
        this.c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint(3);
        this.d = paint2;
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, 0.4f);
        an.p2(colorMatrix, 0.65f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.e = new hqa(atdVar.a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.f) {
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
            atd atdVar = this.h;
            qsd qsdVar = atdVar.C0;
            hqa hqaVar = this.e;
            fqd.H1(this, qsdVar, hqaVar);
            qsd qsdVar2 = atdVar.C0;
            float f = 1.0f;
            if (qsdVar2 != null && (qsdVar2.getBackground() instanceof lu7) && atdVar.q1 < 0.0f) {
                f = 0.33f;
            }
            Paint paint = this.d;
            hqaVar.a(paint, f);
            canvas2.drawRect(rectF, paint);
            if (atdVar.R1) {
                float f2 = atdVar.s1;
                if (f2 > 0.0f) {
                    canvas2.drawColor(fr2.p(-16777216, (int) (f2 * 255.0f * atdVar.t1)));
                }
            }
            canvas2.save();
            LinearGradient linearGradient = this.a;
            Paint paint2 = this.c;
            if (linearGradient == null || this.b != getHeight()) {
                int height = getHeight();
                this.b = height;
                LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, height, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.a = linearGradient2;
                paint2.setShader(linearGradient2);
            }
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getMeasuredWidth() > an.M(420.0f)) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(an.M(420.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), TLObject.FLAG_30));
            }
        }
    }
}
