// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ys2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt2 b;

    public /* synthetic */ ys2(bt2 bt2Var, byte b) {
        this.a = b;
        this.b = bt2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                bt2Var.clear();
                break;
            default:
                bt2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map d = bt2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = bt2Var.f(entry.getKey());
                    if (f != -1 && chf.a(bt2Var.l(f), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return bt2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map d = bt2Var.d();
                return d != null ? d.entrySet().iterator() : new xs2(bt2Var, (byte) 1);
            default:
                Map d2 = bt2Var.d();
                return d2 != null ? d2.keySet().iterator() : new xs2(bt2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        bt2 bt2Var = this.b;
        switch (b) {
            case 0:
                Map d = bt2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!bt2Var.i()) {
                            int e = bt2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = bt2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = bt2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = bt2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = bt2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = wye.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                bt2Var.h(c, e);
                                bt2Var.h--;
                                bt2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = bt2Var.d();
                if (d2 == null) {
                    if (bt2Var.j(obj) != bt2.w) {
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
        bt2 bt2Var = this.b;
        switch (b) {
        }
        return bt2Var.size();
    }
}
