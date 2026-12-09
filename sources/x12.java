// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x12(f32 f32Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f32Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                f32 f32Var = this.b;
                e45 e45Var = f32Var.c1;
                if (e45Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    f32Var.b4.a(canvas, f32Var.f3);
                    canvas.translate(getLeft(), getTop());
                    e45Var.draw(canvas);
                    f32Var.d1.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 0:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                f32 f32Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, f32Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = f32Var.S1;
                int max = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = nwb.C5;
                iwb iwbVar = f32Var.a;
                textPaint.setColor(vo2.o(nwb.w0(i, iwbVar), (int) (((f32Var.e2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = f32Var.U1;
                paint.setColor(nwb.w0(nwb.h5, iwbVar));
                RectF rectF = f32Var.T1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(nwb.w0(nwb.W9, iwbVar));
                rectF.set(bm.M(2.0f) + r8, bm.M(2.0f), r4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), bm.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
