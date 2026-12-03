// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zq2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr2 b;

    public /* synthetic */ zq2(cr2 cr2Var, byte b) {
        this.a = b;
        this.b = cr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                cr2Var.clear();
                break;
            default:
                cr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map d = cr2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = cr2Var.f(entry.getKey());
                    if (f != -1 && n1f.a(cr2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return cr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map d = cr2Var.d();
                return d != null ? d.entrySet().iterator() : new yq2(cr2Var, (byte) 1);
            default:
                Map d2 = cr2Var.d();
                return d2 != null ? d2.keySet().iterator() : new yq2(cr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map d = cr2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!cr2Var.i()) {
                            int e = cr2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = cr2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = cr2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = cr2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = cr2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = z4e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                cr2Var.h(c, e);
                                cr2Var.h--;
                                cr2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = cr2Var.d();
                if (d2 == null) {
                    if (cr2Var.j(obj) != cr2.w) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
        }
        return cr2Var.size();
    }
}
