// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xie extends the {
    public final transient kkd s;
    public final transient Object[] w;
    public final transient int x;

    public xie(kkd kkdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = kkdVar;
        this.w = objArr;
        this.x = i;
    }

    public final xge A() {
        return new rie(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        xge xgeVar = this.n;
        if (xgeVar == null) {
            xgeVar = A();
            this.n = xgeVar;
        }
        return xgeVar.listIterator(0);
    }

    @Override // ncd
    public final int p(Object[] objArr) {
        xge xgeVar = this.n;
        if (xgeVar == null) {
            xgeVar = A();
            this.n = xgeVar;
        }
        return xgeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
