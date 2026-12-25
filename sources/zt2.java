// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zt2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu2 b;

    public /* synthetic */ zt2(cu2 cu2Var, byte b) {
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
                Map d = cu2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = cu2Var.f(entry.getKey());
                    if (f != -1 && kif.a(cu2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = cu2Var.d();
                return d != null ? d.entrySet().iterator() : new yt2(cu2Var, (byte) 1);
            default:
                Map d2 = cu2Var.d();
                return d2 != null ? d2.keySet().iterator() : new yt2(cu2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        cu2 cu2Var = this.b;
        switch (b) {
            case 0:
                Map d = cu2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!cu2Var.i()) {
                            int e = cu2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = cu2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = cu2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = cu2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = cu2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = h0f.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                cu2Var.h(c, e);
                                cu2Var.h--;
                                cu2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = cu2Var.d();
                if (d2 == null) {
                    if (cu2Var.j(obj) != cu2.w) {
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
        cu2 cu2Var = this.b;
        switch (b) {
        }
        return cu2Var.size();
    }
}
