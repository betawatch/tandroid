// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class zee extends AbstractList implements k2e, RandomAccess {
    public final z1e a;

    public zee(z1e z1eVar) {
        this.a = z1eVar;
    }

    @Override // k2e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        bsd bsdVar = new bsd((byte) 2);
        bsdVar.b = this.a.iterator();
        return bsdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        afe afeVar = new afe((byte) 0);
        afeVar.b = this.a.listIterator(i);
        return afeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // k2e
    public final k2e g() {
        return this;
    }
}
