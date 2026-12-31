// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class xj9 extends View implements tue {
    public final wue a;
    public final Paint b;
    public hm0 c;

    public xj9(Context context, wue wueVar) {
        super(context);
        this.b = new Paint();
        this.a = wueVar;
        updateColors();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ol));
    }

    public hm0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, pm.M(6.0f), getMeasuredWidth(), pm.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(6.0f) + 1);
    }

    @Override // tue
    public final void updateColors() {
        this.b.setColor(ave.u0(ave.ol, this.a));
    }
}
