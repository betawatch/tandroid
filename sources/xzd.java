// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xzd extends dzd {
    public final transient ryd r;
    public final transient Object[] s;
    public final transient int w;

    public xzd(ryd rydVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = rydVar;
        this.s = objArr;
        this.w = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        dyd dydVar = this.n;
        if (dydVar == null) {
            dydVar = new tzd(this);
            this.n = dydVar;
        }
        return dydVar.listIterator(0);
    }

    @Override // vqd
    public final int p(Object[] objArr) {
        dyd dydVar = this.n;
        if (dydVar == null) {
            dydVar = new tzd(this);
            this.n = dydVar;
        }
        return dydVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
