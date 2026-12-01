// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vua extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public vua() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public static void a(Canvas canvas, Layout layout) {
        CharSequence text;
        Layout layout2 = layout;
        if (layout2 == null || (text = layout2.getText()) == null || !(text instanceof Spanned)) {
            return;
        }
        Spanned spanned = (Spanned) text;
        vua[] vuaVarArr = (vua[]) spanned.getSpans(0, spanned.length(), vua.class);
        if (vuaVarArr == null || vuaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < vuaVarArr.length) {
            vua vuaVar = vuaVarArr[i];
            int spanStart = spanned.getSpanStart(vuaVar);
            int spanEnd = spanned.getSpanEnd(vuaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - gl.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                vuaVar.getClass();
                float M = gl.M(1.33f);
                float M2 = gl.M(10.0f);
                float M3 = gl.M(2.0f);
                Paint paint = vuaVar.a;
                Spanned spanned2 = spanned;
                vua[] vuaVarArr2 = vuaVarArr;
                int i3 = i;
                paint.setColor(ctb.w0(null, ctb.Fi, false));
                paint.setStrokeWidth(M);
                vuaVar.b.rewind();
                vuaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    vuaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    vuaVar.b.quadTo(sw6.d(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(vuaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(vuaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                vuaVarArr = vuaVarArr2;
                i = i3;
                spanStart = i4;
                spanEnd = i5;
            }
            i++;
            layout2 = layout;
        }
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
    }
}
