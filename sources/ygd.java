// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ygd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq2 b;

    public /* synthetic */ ygd(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                oq2Var.clear();
                break;
            default:
                oq2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map m = oq2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = oq2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = oq2Var.e;
                        objArr.getClass();
                        if (zbf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return oq2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map m = oq2Var.m();
                return m != null ? m.entrySet().iterator() : new fgd(oq2Var, (byte) 1);
            default:
                Map m2 = oq2Var.m();
                return m2 != null ? m2.keySet().iterator() : new fgd(oq2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        oq2 oq2Var = this.b;
        switch (b) {
            case 0:
                Map m = oq2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!oq2Var.p()) {
                            int q = oq2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = oq2Var.b;
                            obj2.getClass();
                            int[] iArr = oq2Var.c;
                            iArr.getClass();
                            Object[] objArr = oq2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = oq2Var.e;
                            objArr2.getClass();
                            int a = y9f.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                oq2Var.o(a, q);
                                oq2Var.h--;
                                oq2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = oq2Var.m();
                if (m2 == null) {
                    if (oq2Var.v(obj) == oq2.x) {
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
        oq2 oq2Var = this.b;
        switch (b) {
        }
        return oq2Var.size();
    }
}
