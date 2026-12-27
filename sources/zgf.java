// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zgf extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt2 b;

    public /* synthetic */ zgf(vt2 vt2Var, byte b) {
        this.a = b;
        this.b = vt2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                vt2Var.clear();
                break;
            default:
                vt2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map m = vt2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = vt2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = vt2Var.e;
                        objArr.getClass();
                        if (qch.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return vt2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map m = vt2Var.m();
                return m != null ? m.entrySet().iterator() : new jgf(vt2Var, (byte) 1);
            default:
                Map m2 = vt2Var.m();
                return m2 != null ? m2.keySet().iterator() : new jgf(vt2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        vt2 vt2Var = this.b;
        switch (b) {
            case 0:
                Map m = vt2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!vt2Var.p()) {
                            int q = vt2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = vt2Var.b;
                            obj2.getClass();
                            int[] iArr = vt2Var.c;
                            iArr.getClass();
                            Object[] objArr = vt2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = vt2Var.e;
                            objArr2.getClass();
                            int a = dbh.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                vt2Var.o(a, q);
                                vt2Var.h--;
                                vt2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = vt2Var.m();
                if (m2 == null) {
                    if (vt2Var.v(obj) == vt2.x) {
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
        vt2 vt2Var = this.b;
        switch (b) {
        }
        return vt2Var.size();
    }
}
