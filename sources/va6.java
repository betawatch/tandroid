// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class va6 implements Comparable {
    public final Object a;
    public int b;
    public final ajc c;
    public final ajc d;
    public final bjc e;
    public final ajc f;
    public boolean h = false;

    public va6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new ajc(z ? 1.0f : 0.0f);
        this.c = new ajc(i);
        this.e = new bjc();
        this.f = new ajc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof bjc) {
            ((bjc) obj).c(z);
        }
    }

    public final RectF b() {
        bjc bjcVar = this.e;
        RectF rectF = bjcVar.e;
        rectF.set(bjcVar.a.a, bjcVar.b.a, bjcVar.c.a, bjcVar.d.a);
        return rectF;
    }

    public final float c() {
        return yze.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((va6) obj).b);
    }
}
