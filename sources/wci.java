// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wci extends AbstractList implements g4i, RandomAccess {
    public final r3i a;

    public wci(r3i r3iVar) {
        this.a = r3iVar;
    }

    @Override // g4i
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // g4i
    public final void f(uvh uvhVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        ppg ppgVar = new ppg((byte) 3);
        ppgVar.b = this.a.iterator();
        return ppgVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        kch kchVar = new kch((byte) 1);
        kchVar.b = this.a.listIterator(i);
        return kchVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // g4i
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // g4i
    public final g4i zze() {
        return this;
    }
}
