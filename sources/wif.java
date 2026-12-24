// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wif extends AbstractList implements gaf, RandomAccess {
    public final r9f a;

    public wif(r9f r9fVar) {
        this.a = r9fVar;
    }

    @Override // gaf
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // gaf
    public final void f(u1f u1fVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        jvd jvdVar = new jvd((byte) 3);
        jvdVar.b = this.a.iterator();
        return jvdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        jie jieVar = new jie((byte) 1);
        jieVar.b = this.a.listIterator(i);
        return jieVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // gaf
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // gaf
    public final gaf zze() {
        return this;
    }
}
