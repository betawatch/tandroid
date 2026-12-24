// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zta extends cua {
    public final /* synthetic */ byte b;
    public final /* synthetic */ n16 c;
    public final /* synthetic */ n16 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zta(n16 n16Var, n16 n16Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = n16Var;
        this.d = n16Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        n16 n16Var = this.d;
        n16 n16Var2 = this.c;
        switch (b) {
            case 0:
                if (n16Var2.contains(obj) && n16Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (n16Var2.contains(obj) && !((a6b) n16Var).d.equals(obj)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                return this.c.containsAll(collection) && this.d.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.b;
        n16 n16Var = this.c;
        n16 n16Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(n16Var2, n16Var);
            default:
                return ((a6b) n16Var2).containsAll(n16Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new o76(this);
            default:
                return new o76(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        n16 n16Var = this.d;
        n16 n16Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = n16Var2.iterator();
                while (it.hasNext()) {
                    if (n16Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = n16Var2.iterator();
                while (it2.hasNext()) {
                    if (!((a6b) n16Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
