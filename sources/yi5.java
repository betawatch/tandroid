// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yi5 {
    public final TextPaint a;
    public final float b;
    public final HashMap c;
    public final RectF d;
    public final RectF e;
    public final Paint f;
    public final ArrayList g;
    public final float h;

    public yi5() {
        float f;
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = 1.0f;
        this.c = new HashMap();
        this.d = new RectF();
        this.e = new RectF();
        Paint paint = new Paint();
        this.f = paint;
        this.g = new ArrayList();
        this.h = 1000.0f / gl.r;
        textPaint.setTypeface(gl.o());
        textPaint.setColor(-1);
        int o = wja.o();
        if (o == 0) {
            f = 0.25f;
            this.b = 0.25f;
        } else if (o != 1) {
            f = 0.75f;
            this.b = 0.75f;
        } else {
            f = 0.5f;
            this.b = 0.5f;
        }
        textPaint.setTextSize(gl.M(f * 24.0f));
        paint.setColor(-1);
    }
}
