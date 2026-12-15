// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class vee extends AbstractList implements g2e, RandomAccess {
    public final v1e a;

    public vee(v1e v1eVar) {
        this.a = v1eVar;
    }

    @Override // g2e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        xrd xrdVar = new xrd((byte) 2);
        xrdVar.b = this.a.iterator();
        return xrdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        wee weeVar = new wee((byte) 0);
        weeVar.b = this.a.listIterator(i);
        return weeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // g2e
    public final g2e g() {
        return this;
    }
}
