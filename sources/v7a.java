// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v7a {
    public final jv9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public v7a(jv9 jv9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = jv9Var;
        paint.setStrokeWidth(bm.M(1.33f));
    }
}
