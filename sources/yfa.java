// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yfa {
    public final bx9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public yfa(bx9 bx9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = bx9Var;
        paint.setStrokeWidth(an.M(1.33f));
    }
}
