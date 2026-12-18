// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y8a extends z8a implements Iterator {
    public x8a a;
    public boolean b = true;
    public final /* synthetic */ a9a c;

    public y8a(a9a a9aVar) {
        this.c = a9aVar;
    }

    @Override // z8a
    public final void a(x8a x8aVar) {
        x8a x8aVar2 = this.a;
        if (x8aVar == x8aVar2) {
            x8a x8aVar3 = x8aVar2.d;
            this.a = x8aVar3;
            this.b = x8aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        x8a x8aVar = this.a;
        return (x8aVar == null || x8aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            x8a x8aVar = this.c.a;
            this.a = x8aVar;
            return x8aVar;
        }
        x8a x8aVar2 = this.a;
        x8a x8aVar3 = x8aVar2 != null ? x8aVar2.c : null;
        this.a = x8aVar3;
        return x8aVar3;
    }
}
