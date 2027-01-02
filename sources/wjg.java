// default package

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wjg extends e3 implements ListIterator {
    public final /* synthetic */ n3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjg(n3 n3Var, int i) {
        super(n3Var, ((List) n3Var.c).listIterator(i), (byte) 0);
        this.e = n3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        n3 n3Var = this.e;
        boolean isEmpty = n3Var.isEmpty();
        b();
        ((ListIterator) this.b).add(obj);
        ((vkg) n3Var.h).d++;
        if (isEmpty) {
            n3Var.k();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        b();
        return ((ListIterator) this.b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        b();
        return ((ListIterator) this.b).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        b();
        return ((ListIterator) this.b).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        b();
        return ((ListIterator) this.b).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b();
        ((ListIterator) this.b).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjg(n3 n3Var) {
        super(n3Var, (byte) 0);
        this.e = n3Var;
    }
}
