// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y9h extends AbstractList implements j1h, RandomAccess {
    public final u0h a;

    public y9h(u0h u0hVar) {
        this.a = u0hVar;
    }

    @Override // j1h
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // j1h
    public final void f(xsg xsgVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        omf omfVar = new omf((byte) 3);
        omfVar.b = this.a.iterator();
        return omfVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        n9g n9gVar = new n9g((byte) 1);
        n9gVar.b = this.a.listIterator(i);
        return n9gVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // j1h
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // j1h
    public final j1h zze() {
        return this;
    }
}
