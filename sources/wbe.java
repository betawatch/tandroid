// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wbe extends dbe {
    public final /* synthetic */ ece s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wbe(ece eceVar) {
        super((byte) 4);
        this.s = eceVar;
    }

    @Override // dbe
    public final oae B() {
        return new qbe(this);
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

    @Override // dbe, java.util.Collection, java.util.Set
    public final int hashCode() {
        return juf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // esd
    public final fvc u() {
        return A().listIterator(0);
    }
}
