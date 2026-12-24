// default package

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zrd extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur2 b;

    public /* synthetic */ zrd(ur2 ur2Var, byte b) {
        this.a = b;
        this.b = ur2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                ur2Var.clear();
                break;
            default:
                ur2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map n = ur2Var.n();
                if (n != null) {
                    return n.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int x = ur2Var.x(entry.getKey());
                    if (x != -1) {
                        Object[] objArr = ur2Var.e;
                        objArr.getClass();
                        if (nnf.a(objArr[x], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ur2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map n = ur2Var.n();
                return n != null ? n.entrySet().iterator() : new ord(ur2Var, (byte) 1);
            default:
                Map n2 = ur2Var.n();
                return n2 != null ? n2.keySet().iterator() : new ord(ur2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        ur2 ur2Var = this.b;
        switch (b) {
            case 0:
                Map n = ur2Var.n();
                if (n == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!ur2Var.t()) {
                            int w = ur2Var.w();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = ur2Var.b;
                            obj2.getClass();
                            int[] iArr = ur2Var.c;
                            iArr.getClass();
                            Object[] objArr = ur2Var.d;
                            objArr.getClass();
                            Object[] objArr2 = ur2Var.e;
                            objArr2.getClass();
                            int a = yif.a(key, value, w, obj2, iArr, objArr, objArr2);
                            if (a != -1) {
                                ur2Var.r(a, w);
                                ur2Var.h--;
                                ur2Var.f += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map n2 = ur2Var.n();
                if (n2 == null) {
                    if (ur2Var.z(obj) == ur2.y) {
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
        ur2 ur2Var = this.b;
        switch (b) {
        }
        return ur2Var.size();
    }
}
