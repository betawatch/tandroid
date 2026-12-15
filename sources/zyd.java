// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zyd extends gyd {
    public final /* synthetic */ hzd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zyd(hzd hzdVar) {
        super((byte) 4);
        this.s = hzdVar;
    }

    @Override // gyd
    public final qxd B() {
        return new tyd(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.s.get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // gyd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return ehf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // cfd
    public final dkc u() {
        return A().listIterator(0);
    }
}
