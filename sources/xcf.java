// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xcf extends AbstractList implements g4f, RandomAccess {
    public final r3f a;

    public xcf(r3f r3fVar) {
        this.a = r3fVar;
    }

    @Override // g4f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // g4f
    public final void e(uve uveVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        jpd jpdVar = new jpd((byte) 3);
        jpdVar.b = this.a.iterator();
        return jpdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ice iceVar = new ice((byte) 1);
        iceVar.b = this.a.listIterator(i);
        return iceVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // g4f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // g4f
    public final g4f zze() {
        return this;
    }
}
