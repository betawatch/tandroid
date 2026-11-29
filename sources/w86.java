// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w86 implements Comparable {
    public final Object a;
    public int b;
    public final cgc c;
    public final cgc d;
    public final dgc e;
    public final cgc f;
    public boolean h = false;

    public w86(int i, Object obj, boolean z) {
        this.a = obj;
        this.b = i;
        this.d = new cgc(z ? 1.0f : 0.0f);
        this.c = new cgc(i);
        this.e = new dgc();
        this.f = new cgc(0.0f);
        a(false);
    }

    public final void a(boolean z) {
        this.c.c(z);
        this.d.c(z);
        this.e.c(z);
        this.f.c(z);
        Object obj = this.a;
        if (obj instanceof dgc) {
            ((dgc) obj).c(z);
        }
    }

    public final RectF b() {
        dgc dgcVar = this.e;
        RectF rectF = dgcVar.e;
        rectF.set(dgcVar.a.a, dgcVar.b.a, dgcVar.c.a, dgcVar.d.a);
        return rectF;
    }

    public final float c() {
        return owe.a(this.d.a, 0.0f, 1.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.b, ((w86) obj).b);
    }
}
