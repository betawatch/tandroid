// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wj6 implements Comparable {
    public final Object a;
    public int b;
    public final pge c;
    public final pge d;
    public final qge e;
    public final pge f;
    public boolean h = false;

    public wj6(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new pge(z ? 1.0f : 0.0f);
        this.c = new pge(i);
        this.e = new qge();
        this.f = new pge(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof qge) {
            ((qge) obj).c(z);
        }
    }

    public final RectF b() {
        qge qgeVar = this.e;
        RectF rectF = qgeVar.e;
        rectF.set(qgeVar.a.a, qgeVar.b.a, qgeVar.c.a, qgeVar.d.a);
        return rectF;
    }

    public final float c() {
        return lzg.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((wj6) obj).b);
    }
}
