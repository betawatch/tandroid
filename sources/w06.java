// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w06 extends xce {
    public final xce b;
    public Object c;
    public xce d;

    public w06(s06 s06Var) {
        super((byte) 0);
        this.b = s06Var.e.entrySet().iterator();
        this.c = null;
        this.d = g76.e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.hasNext() || this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((m06) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new n06(obj, this.d.next());
    }
}
