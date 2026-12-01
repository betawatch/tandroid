// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xy8 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public w4b f;
    public RadialGradient h;
    public Paint i;
    public vl j;
    public lm k;
    public final h51 m;
    public int g = -1;
    public final RectF l = new RectF();

    public xy8(yy8 yy8Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.m = new h51(yy8Var);
        this.a = tL_starGiftUnique.id;
        TLRPC.Document document = tL_starGiftUnique.getDocument();
        this.b = document;
        this.c = document == null ? 0L : document.id;
        this.d = ((TL_stars.starGiftAttributeBackdrop) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class)).center_color | (-16777216);
        this.e = tL_starGiftUnique.slug;
        this.f = new w4b(1, 6);
        float M = gl.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.f.c.set(f, f, f2, f2);
    }
}
