// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yqf extends AbstractList implements jif, RandomAccess {
    public final uhf a;

    public yqf(uhf uhfVar) {
        this.a = uhfVar;
    }

    @Override // jif
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // jif
    public final void f(x9f x9fVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        n3e n3eVar = new n3e((byte) 3);
        n3eVar.b = this.a.iterator();
        return n3eVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        mqe mqeVar = new mqe((byte) 1);
        mqeVar.b = this.a.listIterator(i);
        return mqeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // jif
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // jif
    public final jif zze() {
        return this;
    }
}
