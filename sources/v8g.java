// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v8g extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hr2 b;

    public /* synthetic */ v8g(hr2 hr2Var, byte b) {
        this.a = b;
        this.b = hr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                hr2Var.clear();
                break;
            default:
                hr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map m = hr2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = hr2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = hr2Var.e;
                        objArr.getClass();
                        if (h5i.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return hr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map m = hr2Var.m();
                return m != null ? m.entrySet().iterator() : new f8g(hr2Var, (byte) 1);
            default:
                Map m2 = hr2Var.m();
                return m2 != null ? m2.keySet().iterator() : new f8g(hr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        hr2 hr2Var = this.b;
        switch (b) {
            case 0:
                Map m = hr2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!hr2Var.p()) {
                            int q = hr2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = hr2Var.b;
                            obj2.getClass();
                            int[] iArr = hr2Var.c;
                            iArr.getClass();
                            Object[] objArr = hr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = hr2Var.e;
                            objArr2.getClass();
                            int a = n3i.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                hr2Var.o(a, q);
                                hr2Var.h--;
                                hr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = hr2Var.m();
                if (m2 == null) {
                    if (hr2Var.v(obj) == hr2.x) {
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
        hr2 hr2Var = this.b;
        switch (b) {
        }
        return hr2Var.size();
    }
}
