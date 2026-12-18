// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vi6 implements Comparable {
    public final Object a;
    public int b;
    public final jwc c;
    public final jwc d;
    public final kwc e;
    public final jwc f;
    public boolean h = false;

    public vi6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new jwc(z ? 1.0f : 0.0f);
        this.c = new jwc(i);
        this.e = new kwc();
        this.f = new jwc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof kwc) {
            ((kwc) obj).c(z);
        }
    }

    public final RectF b() {
        kwc kwcVar = this.e;
        RectF rectF = kwcVar.e;
        rectF.set(kwcVar.a.a, kwcVar.b.a, kwcVar.c.a, kwcVar.d.a);
        return rectF;
    }

    public final float c() {
        return dff.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((vi6) obj).b);
    }
}
