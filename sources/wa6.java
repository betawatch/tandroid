// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wa6 implements Comparable {
    public final Object a;
    public int b;
    public final bjc c;
    public final bjc d;
    public final cjc e;
    public final bjc f;
    public boolean h = false;

    public wa6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new bjc(z ? 1.0f : 0.0f);
        this.c = new bjc(i);
        this.e = new cjc();
        this.f = new bjc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof cjc) {
            ((cjc) obj).c(z);
        }
    }

    public final RectF b() {
        cjc cjcVar = this.e;
        RectF rectF = cjcVar.e;
        rectF.set(cjcVar.a.a, cjcVar.b.a, cjcVar.c.a, cjcVar.d.a);
        return rectF;
    }

    public final float c() {
        return zze.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((wa6) obj).b);
    }
}
