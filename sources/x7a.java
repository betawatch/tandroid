// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x7a {
    public final du9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public x7a(du9 du9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = du9Var;
        paint.setStrokeWidth(bm.M(1.33f));
    }
}
