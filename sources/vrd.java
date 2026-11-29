// default package

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class vrd extends mqd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient vrd w;

    public vrd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ytd E(Comparator comparator) {
        if (ctd.b == comparator) {
            return ytd.y;
        }
        dod dodVar = xpd.n;
        return new ytd(otd.w, comparator);
    }

    @Override // java.util.NavigableSet
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final vrd descendingSet() {
        vrd vrdVar = this.w;
        if (vrdVar == null) {
            ytd ytdVar = (ytd) this;
            Comparator reverseOrder = Collections.reverseOrder(ytdVar.s);
            vrdVar = ytdVar.isEmpty() ? E(reverseOrder) : new ytd(ytdVar.x.y(), reverseOrder);
            this.w = vrdVar;
            vrdVar.w = this;
        }
        return vrdVar;
    }

    @Override // java.util.NavigableSet
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final ytd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) > 0) {
            vr8.c();
            return null;
        }
        ytd ytdVar = (ytd) this;
        ytd H = ytdVar.H(ytdVar.G(obj, z), ytdVar.x.size());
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

    @Override // java.util.SortedSet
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
        ytd ytdVar = (ytd) this;
        return ytdVar.H(0, ytdVar.F(obj, false));
    }

    @Override // java.util.SortedSet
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
        ytd ytdVar = (ytd) this;
        return ytdVar.H(ytdVar.G(obj, true), ytdVar.x.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ytd ytdVar = (ytd) this;
        return ytdVar.H(0, ytdVar.F(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ytd ytdVar = (ytd) this;
        return ytdVar.H(ytdVar.G(obj, z), ytdVar.x.size());
    }
}
