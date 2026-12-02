// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wua extends CharacterStyle {
    public final Paint a;
    private final Path b;

    public wua() {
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
        wua[] wuaVarArr = (wua[]) spanned.getSpans(0, spanned.length(), wua.class);
        if (wuaVarArr == null || wuaVarArr.length == 0) {
            return;
        }
        int i = 0;
        while (i < wuaVarArr.length) {
            wua wuaVar = wuaVarArr[i];
            int spanStart = spanned.getSpanStart(wuaVar);
            int spanEnd = spanned.getSpanEnd(wuaVar);
            int lineForOffset = layout2.getLineForOffset(spanStart);
            int lineForOffset2 = layout2.getLineForOffset(spanEnd);
            int i2 = lineForOffset;
            while (i2 <= lineForOffset2) {
                float lineBottom = layout2.getLineBottom(i2) - gl.M(1.0f);
                float primaryHorizontal = layout2.getPrimaryHorizontal(i2 == lineForOffset ? spanStart : layout2.getLineStart(i2));
                float primaryHorizontal2 = layout2.getPrimaryHorizontal(i2 == lineForOffset2 ? spanEnd : layout2.getLineEnd(i2) - 1);
                wuaVar.getClass();
                float M = gl.M(1.33f);
                float M2 = gl.M(10.0f);
                float M3 = gl.M(2.0f);
                Paint paint = wuaVar.a;
                Spanned spanned2 = spanned;
                wua[] wuaVarArr2 = wuaVarArr;
                int i3 = i;
                paint.setColor(etb.w0(null, etb.Fi, false));
                paint.setStrokeWidth(M);
                wuaVar.b.rewind();
                wuaVar.b.moveTo(primaryHorizontal, lineBottom);
                float f = primaryHorizontal;
                while (f < primaryHorizontal2) {
                    wuaVar.b.quadTo((M2 / 4.0f) + f, lineBottom - M3, (M2 / 2.0f) + f, lineBottom);
                    f += M2;
                    wuaVar.b.quadTo(rw6.d(M2, 3.0f, 4.0f, f), lineBottom + M3, f, lineBottom);
                    spanStart = spanStart;
                    spanEnd = spanEnd;
                }
                int i4 = spanStart;
                int i5 = spanEnd;
                if (f > primaryHorizontal2) {
                    canvas.save();
                    float f2 = M / 2.0f;
                    canvas.clipRect(primaryHorizontal - f2, (lineBottom - M3) - f2, primaryHorizontal2 + f2, lineBottom + M3 + f2);
                    canvas.drawPath(wuaVar.b, paint);
                    canvas.restore();
                } else {
                    canvas.drawPath(wuaVar.b, paint);
                }
                i2++;
                layout2 = layout;
                spanned = spanned2;
                wuaVarArr = wuaVarArr2;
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
