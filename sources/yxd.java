// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yxd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu2 b;

    public /* synthetic */ yxd(cu2 cu2Var, byte b) {
        this.a = b;
        this.b = cu2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                cu2Var.clear();
                break;
            default:
                cu2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map m = cu2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = cu2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = cu2Var.e;
                        objArr.getClass();
                        if (ktf.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return cu2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map m = cu2Var.m();
                return m != null ? m.entrySet().iterator() : new ixd(cu2Var, (byte) 1);
            default:
                Map m2 = cu2Var.m();
                return m2 != null ? m2.keySet().iterator() : new ixd(cu2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map m = cu2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!cu2Var.p()) {
                            int q = cu2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = cu2Var.b;
                            obj2.getClass();
                            int[] iArr = cu2Var.c;
                            iArr.getClass();
                            Object[] objArr = cu2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = cu2Var.e;
                            objArr2.getClass();
                            int a = yrf.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                cu2Var.o(a, q);
                                cu2Var.h--;
                                cu2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = cu2Var.m();
                if (m2 == null) {
                    if (cu2Var.v(obj) == cu2.x) {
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
        cu2 cu2Var = this.b;
        switch (b) {
        }
        return cu2Var.size();
    }
}
