// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xd6 implements Comparable {
    public final Object a;
    public int b;
    public final fcf c;
    public final fcf d;
    public final gcf e;
    public final fcf f;
    public boolean h = false;

    public xd6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new fcf(z ? 1.0f : 0.0f);
        this.c = new fcf(i);
        this.e = new gcf();
        this.f = new fcf(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof gcf) {
            ((gcf) obj).c(z);
        }
    }

    public final RectF b() {
        gcf gcfVar = this.e;
        RectF rectF = gcfVar.e;
        rectF.set(gcfVar.a.a, gcfVar.b.a, gcfVar.c.a, gcfVar.d.a);
        return rectF;
    }

    public final float c() {
        return mvh.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((xd6) obj).b);
    }
}
