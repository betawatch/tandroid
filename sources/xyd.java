// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xyd extends eyd {
    public final /* synthetic */ fzd s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xyd(fzd fzdVar) {
        super((byte) 4);
        this.s = fzdVar;
    }

    @Override // eyd
    public final oxd B() {
        return new ryd(this);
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

    @Override // eyd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return chf.a(this.s.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.d.size();
    }

    @Override // afd
    public final bkc u() {
        return A().listIterator(0);
    }
}
