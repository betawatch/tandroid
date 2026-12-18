// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class z2 extends r3 implements Serializable {
    public final transient Map e;
    public transient int f;

    public z2(Map map) {
        nif.f(map.isEmpty());
        this.e = map;
    }

    @Override // r3
    public final void b() {
        Map map = this.e;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f = 0;
    }

    @Override // r3
    public Map d() {
        return new e3(this, this.e, (byte) 0);
    }

    @Override // r3
    public Set f() {
        return new f3(this, this.e);
    }

    @Override // r3
    public final Collection g() {
        return super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new b3(this, (byte) 1);
    }

    @Override // r3
    public final Collection i(Object obj) {
        Collection collection = (Collection) this.e.get(obj);
        if (collection == null) {
            collection = m();
        }
        List list = (List) collection;
        return list instanceof RandomAccess ? new i3(this, obj, list, null) : new m3(this, obj, list, (m3) null);
    }

    @Override // r3
    public final int l() {
        return this.f;
    }

    public abstract Collection m();

    public final boolean n(Object obj, Object obj2) {
        Map map = this.e;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f++;
            return true;
        }
        Collection m = m();
        if (!m.add(obj2)) {
            tr7.i("New Collection violated the Collection spec");
            return false;
        }
        this.f++;
        map.put(obj, m);
        return true;
    }
}
