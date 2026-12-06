// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zld extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr2 b;

    public /* synthetic */ zld(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                gr2Var.clear();
                break;
            default:
                gr2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map n = gr2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = gr2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = gr2Var.e;
                        objArr.getClass();
                        if (nhf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return gr2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map n = gr2Var.n();
                return n != null ? n.entrySet().iterator() : new old(gr2Var, (byte) 1);
            default:
                Map n2 = gr2Var.n();
                return n2 != null ? n2.keySet().iterator() : new old(gr2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                Map n = gr2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!gr2Var.t()) {
                            int w = gr2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = gr2Var.b;
                            obj2.getClass();
                            int[] iArr = gr2Var.c;
                            iArr.getClass();
                            Object[] objArr = gr2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = gr2Var.e;
                            objArr2.getClass();
                            int a = ycf.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                gr2Var.r(a, w);
                                gr2Var.h--;
                                gr2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = gr2Var.n();
                if (n2 == null) {
                    if (gr2Var.z(obj) == gr2.y) {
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
        gr2 gr2Var = this.b;
        switch (b) {
        }
        return gr2Var.size();
    }
}
