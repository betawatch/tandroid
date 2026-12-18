// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class x9e extends o8e implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient x9e w;

    public x9e(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ace E(Comparator comparator) {
        if (ebe.b == comparator) {
            return ace.y;
        }
        f6e f6eVar = z7e.n;
        return new ace(qbe.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final x9e descendingSet() {
        x9e x9eVar = this.w;
        if (x9eVar == null) {
            ace aceVar = (ace) this;
            Comparator reverseOrder = Collections.reverseOrder(aceVar.s);
            x9eVar = aceVar.isEmpty() ? E(reverseOrder) : new ace(aceVar.x.y(), reverseOrder);
            this.w = x9eVar;
            x9eVar.w = this;
        }
        return x9eVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final ace subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            ce8.d();
            return null;
        }
        ace aceVar = (ace) this;
        ace H = aceVar.H(aceVar.G(obj, z), aceVar.x.size());
        return H.H(0, H.F(obj2, z2));
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.s;
    }

    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final java.util.SortedSet headSet(Object obj) {
        obj.getClass();
        ace aceVar = (ace) this;
        return aceVar.H(0, aceVar.F(obj, false));
    }

    public abstract Object last();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ java.util.SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final java.util.SortedSet tailSet(Object obj) {
        obj.getClass();
        ace aceVar = (ace) this;
        return aceVar.H(aceVar.G(obj, true), aceVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ace aceVar = (ace) this;
        return aceVar.H(0, aceVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ace aceVar = (ace) this;
        return aceVar.H(aceVar.G(obj, z), aceVar.x.size());
    }
}
