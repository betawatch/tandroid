// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xif extends AbstractList implements haf, RandomAccess {
    public final s9f a;

    public xif(s9f s9fVar) {
        this.a = s9fVar;
    }

    @Override // haf
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // haf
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

    @Override // haf
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // haf
    public final haf zze() {
        return this;
    }
}
