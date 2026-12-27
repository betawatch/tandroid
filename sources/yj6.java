// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yj6 implements Comparable {
    public final Object a;
    public int b;
    public final bie c;
    public final bie d;
    public final cie e;
    public final bie f;
    public boolean h = false;

    public yj6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new bie(z ? 1.0f : 0.0f);
        this.c = new bie(i);
        this.e = new cie();
        this.f = new bie(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof cie) {
            ((cie) obj).c(z);
        }
    }

    public final RectF b() {
        cie cieVar = this.e;
        RectF rectF = cieVar.e;
        rectF.set(cieVar.a.a, cieVar.b.a, cieVar.c.a, cieVar.d.a);
        return rectF;
    }

    public final float c() {
        return x0h.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((yj6) obj).b);
    }
}
