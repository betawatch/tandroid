// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y8a {
    public final l8a a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public y8a(l8a l8aVar) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = l8aVar;
        paint.setStrokeWidth(nm.M(1.33f));
    }
}
