// default package

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yv8 {
    public final long a;
    public final dsb b;
    public final long c;
    public final int d;
    public final String e;
    public final dsb f;
    public zxa g;
    public RadialGradient i;
    public Paint j;
    public bx4 k;
    public en l;
    public un m;
    public final u51 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public xu8 v;
    public zu8 w;
    public av8 x;
    public boolean y;
    public final /* synthetic */ aw8 z;
    public int h = -1;
    public final RectF n = new RectF();

    public yv8(aw8 aw8Var, kxc kxcVar) {
        this.z = aw8Var;
        this.o = new u51(aw8Var);
        this.a = kxcVar.id;
        dsb b = vci.b(kxcVar);
        this.b = b;
        this.c = b == null ? 0L : b.id;
        this.d = ((qwc) nva.i(kxcVar.attributes, qwc.class)).center_color | (-16777216);
        this.e = kxcVar.slug;
        wwc wwcVar = (wwc) nva.i(kxcVar.attributes, wwc.class);
        this.f = wwcVar == null ? null : wwcVar.document;
        this.g = new zxa(1, 6);
        float M = pm.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}
