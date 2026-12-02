// default package

import j$.util.Objects;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yq2 extends AbstractSet {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br2 b;

    public /* synthetic */ yq2(br2 br2Var, byte b) {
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
                Map d = br2Var.d();
                if (d != null) {
                    return d.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = br2Var.f(entry.getKey());
                    if (f != -1 && o1f.a(br2Var.l(f), entry.getValue())) {
                        return true;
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
                Map d = br2Var.d();
                return d != null ? d.entrySet().iterator() : new xq2(br2Var, (byte) 1);
            default:
                Map d2 = br2Var.d();
                return d2 != null ? d2.keySet().iterator() : new xq2(br2Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.a;
        br2 br2Var = this.b;
        switch (b) {
            case 0:
                Map d = br2Var.d();
                if (d == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!br2Var.i()) {
                            int e = br2Var.e();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = br2Var.b;
                            Objects.requireNonNull(obj2);
                            int[] iArr = br2Var.c;
                            Objects.requireNonNull(iArr);
                            Object[] objArr = br2Var.d;
                            Objects.requireNonNull(objArr);
                            Object[] objArr2 = br2Var.e;
                            Objects.requireNonNull(objArr2);
                            int c = a5e.c(key, value, e, obj2, iArr, objArr, objArr2);
                            if (c != -1) {
                                br2Var.h(c, e);
                                br2Var.h--;
                                br2Var.f += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map d2 = br2Var.d();
                if (d2 == null) {
                    if (br2Var.j(obj) != br2.w) {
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
        br2 br2Var = this.b;
        switch (b) {
        }
        return br2Var.size();
    }
}
