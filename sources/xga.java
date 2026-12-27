// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xga {
    public final ay9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public xga(ay9 ay9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = ay9Var;
        paint.setStrokeWidth(an.M(1.33f));
    }
}
