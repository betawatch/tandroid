// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class whd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr2 b;

    public /* synthetic */ whd(cr2 cr2Var, byte b) {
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
                Map m = cr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = cr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = cr2Var.e;
                        objArr.getClass();
                        if (ycf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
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
                Map m = cr2Var.m();
                return m != null ? m.entrySet().iterator() : new dhd(cr2Var, (byte) 1);
            default:
                Map m2 = cr2Var.m();
                return m2 != null ? m2.keySet().iterator() : new dhd(cr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        cr2 cr2Var = this.b;
        switch (b) {
            case 0:
                Map m = cr2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!cr2Var.p()) {
                            int q = cr2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = cr2Var.b;
                            obj2.getClass();
                            int[] iArr = cr2Var.c;
                            iArr.getClass();
                            Object[] objArr = cr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = cr2Var.e;
                            objArr2.getClass();
                            int a = xaf.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                cr2Var.o(a, q);
                                cr2Var.h--;
                                cr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = cr2Var.m();
                if (m2 == null) {
                    if (cr2Var.v(obj) == cr2.x) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return false;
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
