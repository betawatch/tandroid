// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class vz3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final e61 g;
    public final gn h;

    public vz3(zz3 zz3Var) {
        this.g = new e61(zz3Var);
        this.h = new gn(350L, zz3Var, f73.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}
