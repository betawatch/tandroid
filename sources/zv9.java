// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zv9 extends View implements ypd {
    public final bqd a;
    public final Paint b;
    public jn0 c;

    public zv9(Context context, bqd bqdVar) {
        super(context);
        this.b = new Paint();
        this.a = bqdVar;
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.ol));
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

    @Override // ypd
    public final void updateColors() {
        this.b.setColor(fqd.u0(fqd.ol, this.a));
    }
}
