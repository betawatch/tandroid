// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zsa extends cta {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j16 c;
    public final /* synthetic */ j16 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zsa(j16 j16Var, j16 j16Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = j16Var;
        this.d = j16Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        j16 j16Var = this.d;
        j16 j16Var2 = this.c;
        switch (b) {
            case 0:
                if (j16Var2.contains(obj) && j16Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (j16Var2.contains(obj) && !((b5b) j16Var).d.equals(obj)) {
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
        j16 j16Var = this.c;
        j16 j16Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(j16Var2, j16Var);
            default:
                return ((b5b) j16Var2).containsAll(j16Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new l76(this);
            default:
                return new l76(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        j16 j16Var = this.d;
        j16 j16Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = j16Var2.iterator();
                while (it.hasNext()) {
                    if (j16Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = j16Var2.iterator();
                while (it2.hasNext()) {
                    if (!((b5b) j16Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
