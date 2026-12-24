// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yoe extends une {
    public final transient kqd s;
    public final transient Object[] w;
    public final transient int x;

    public yoe(kqd kqdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = kqdVar;
        this.w = objArr;
        this.x = i;
    }

    public final yme A() {
        return new soe(this);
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
        yme ymeVar = this.n;
        if (ymeVar == null) {
            ymeVar = A();
            this.n = ymeVar;
        }
        return ymeVar.listIterator(0);
    }

    @Override // oid
    public final int p(Object[] objArr) {
        yme ymeVar = this.n;
        if (ymeVar == null) {
            ymeVar = A();
            this.n = ymeVar;
        }
        return ymeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
