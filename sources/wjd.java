// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wjd extends cjd {
    public final transient qid r;
    public final transient Object[] s;
    public final transient int w;

    public wjd(qid qidVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = qidVar;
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
        cid cidVar = this.n;
        if (cidVar == null) {
            cidVar = new sjd(this);
            this.n = cidVar;
        }
        return cidVar.listIterator(0);
    }

    @Override // tad
    public final int p(Object[] objArr) {
        cid cidVar = this.n;
        if (cidVar == null) {
            cidVar = new sjd(this);
            this.n = cidVar;
        }
        return cidVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
