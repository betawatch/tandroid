// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class yw9 extends View implements hrd {
    public final krd a;
    public final Paint b;
    public jn0 c;

    public yw9(Context context, krd krdVar) {
        super(context);
        this.b = new Paint();
        this.a = krdVar;
        updateColors();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ol));
    }

    public jn0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, an.M(6.0f), getMeasuredWidth(), an.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(6.0f) + 1);
    }

    @Override // hrd
    public final void updateColors() {
        this.b.setColor(ord.u0(ord.ol, this.a));
    }
}
