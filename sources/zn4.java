// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zn4 extends View implements xue {
    public Matrix H;
    public wo I;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public tre f;
    public tre h;
    public tre n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        return "ALL_CHATS".equals(charSequence.toString()) ? md6.M0(2131750730, null) : charSequence;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Paint paint = this.c;
        Matrix matrix = this.H;
        Matrix matrix2 = this.y;
        tre treVar = this.n;
        tre treVar2 = this.f;
        wo woVar = this.I;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jq7.d4, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        tre treVar3 = this.h;
        if (treVar3 != null) {
            canvas.save();
            float f7 = treVar3.c;
            CharSequence charSequence = woVar.i;
            if (charSequence == null || charSequence.length() == 0) {
                f6 = 0.0f;
            } else {
                f6 = woVar.c() + pm.M(15.32f);
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (treVar3.h() / 2.0f));
            treVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = woVar.i;
        if (charSequence2 == null || charSequence2.length() == 0) {
            f4 = measuredHeight;
            f5 = 2.0f;
        } else {
            Rect rect = pm.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (treVar3.c + f2 + pm.M(4.66f)), (int) (measuredHeight - pm.M(9.0f)), (int) (woVar.c() + treVar3.c + f2 + pm.M(f)), (int) (f4 + pm.M(9.0f)));
            RectF rectF = pm.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, pm.M(9.0f), pm.M(9.0f), paint);
            rect.offset(-pm.M(0.33f), -pm.M(0.66f));
            woVar.setBounds(rect);
            woVar.draw(canvas);
        }
        float M = pm.M(30.0f);
        float f9 = (f2 - M) - treVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (treVar2.h() / f5)) + pm.M(1.0f));
        treVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (treVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (treVar.h() / f5)) + pm.M(1.0f));
            treVar.d(canvas);
            canvas.restore();
            f10 += M + treVar.c;
        }
        float M2 = pm.M(12.0f) + (treVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = pm.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - pm.M(4.0f), M2 - pm.M(4.0f), pm.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(pm.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + pm.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - pm.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - pm.M(88.0f)), 0.0f);
        this.s.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, measuredWidth, getMeasuredHeight(), this.w);
        canvas.drawRect(measuredWidth, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.x);
        canvas.restore();
        canvas.restore();
    }

    @Override // xue
    public final void updateColors() {
        Paint paint = this.c;
        TextPaint textPaint = this.b;
        TextPaint textPaint2 = this.a;
        if (textPaint2 == null || textPaint == null || paint == null) {
            return;
        }
        int i = eve.ni;
        textPaint2.setColor(eve.q1(0.8f, eve.v0(null, i, false)));
        int i2 = eve.i6;
        textPaint.setColor(eve.v0(null, i2, false));
        paint.setColor(eve.v0(null, eve.Ci, false));
        try {
            wo woVar = this.I;
            if (woVar != null) {
                woVar.u(eve.v0(null, eve.X5, false));
            }
            int q1 = eve.q1(0.8f, eve.v0(null, i, false));
            tre treVar = this.f;
            if (treVar != null) {
                treVar.m(q1);
            }
            tre treVar2 = this.h;
            if (treVar2 != null) {
                treVar2.m(eve.v0(null, i2, false));
            }
            tre treVar3 = this.n;
            if (treVar3 != null) {
                treVar3.m(q1);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
