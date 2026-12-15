// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class xee extends AbstractList implements i2e, RandomAccess {
    public final x1e a;

    public xee(x1e x1eVar) {
        this.a = x1eVar;
    }

    @Override // i2e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        zrd zrdVar = new zrd((byte) 2);
        zrdVar.b = this.a.iterator();
        return zrdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        yee yeeVar = new yee((byte) 0);
        yeeVar.b = this.a.listIterator(i);
        return yeeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // i2e
    public final i2e g() {
        return this;
    }
}
