// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v5b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ t5b d;

    public v5b(t5b t5bVar) {
        this.d = t5bVar;
    }

    public final Iterator a() {
        Iterator it = this.c;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.d.b.entrySet().iterator();
        this.c = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        t5b t5bVar = this.d;
        return i < t5bVar.a.size() || (!t5bVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        t5b t5bVar = this.d;
        return i < t5bVar.a.size() ? (Map.Entry) t5bVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            ujd.b("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = t5b.f;
        t5b t5bVar = this.d;
        t5bVar.c();
        if (this.a >= t5bVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        t5bVar.i(i2);
    }
}
