// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class whd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br2 b;

    public /* synthetic */ whd(br2 br2Var, byte b) {
        this.a = b;
        this.b = br2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                br2Var.clear();
                break;
            default:
                br2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map m = br2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = br2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = br2Var.e;
                        objArr.getClass();
                        if (ycf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return br2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map m = br2Var.m();
                return m != null ? m.entrySet().iterator() : new dhd(br2Var, (byte) 1);
            default:
                Map m2 = br2Var.m();
                return m2 != null ? m2.keySet().iterator() : new dhd(br2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map m = br2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!br2Var.p()) {
                            int q = br2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = br2Var.b;
                            obj2.getClass();
                            int[] iArr = br2Var.c;
                            iArr.getClass();
                            Object[] objArr = br2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = br2Var.e;
                            objArr2.getClass();
                            int a = xaf.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                br2Var.o(a, q);
                                br2Var.h--;
                                br2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = br2Var.m();
                if (m2 == null) {
                    if (br2Var.v(obj) == br2.x) {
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
        br2 br2Var = this.b;
        switch (b) {
        }
        return br2Var.size();
    }
}
