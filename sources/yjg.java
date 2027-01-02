// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yjg extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo2 b;

    public /* synthetic */ yjg(wo2 wo2Var, byte b) {
        this.a = b;
        this.b = wo2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                wo2Var.clear();
                break;
            default:
                wo2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                Map m = wo2Var.m();
                if (m != null) {
                    return m.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int s = wo2Var.s(entry.getKey());
                    if (s != -1) {
                        Object[] objArr = wo2Var.e;
                        objArr.getClass();
                        if (yki.a(objArr[s], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return wo2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                Map m = wo2Var.m();
                return m != null ? m.entrySet().iterator() : new ijg(wo2Var, (byte) 1);
            default:
                Map m2 = wo2Var.m();
                return m2 != null ? m2.keySet().iterator() : new ijg(wo2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                Map m = wo2Var.m();
                if (m == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!wo2Var.p()) {
                            int q = wo2Var.q();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = wo2Var.b;
                            obj2.getClass();
                            int[] iArr = wo2Var.c;
                            iArr.getClass();
                            Object[] objArr = wo2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = wo2Var.e;
                            objArr2.getClass();
                            int a = ohi.a(key, value, q, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                wo2Var.o(a, q);
                                wo2Var.h--;
                                wo2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map m2 = wo2Var.m();
                if (m2 == null) {
                    if (wo2Var.v(obj) == wo2.x) {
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
        wo2 wo2Var = this.b;
        switch (b) {
        }
        return wo2Var.size();
    }
}
