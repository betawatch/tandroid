// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x2a {
    public final jj9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public x2a(jj9 jj9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = jj9Var;
        paint.setStrokeWidth(pm.M(1.33f));
    }
}
