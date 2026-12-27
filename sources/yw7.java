// default package

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yw7 {
    public final LinkedHashMap a;
    public final vv6 b;

    public yw7(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        vv6 vv6Var = new vv6();
        vv6Var.a = new AtomicBoolean(z);
        this.b = vv6Var;
    }

    public final Map a() {
        gd8 gd8Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int b = zx6.b(cq2.d(entrySet, 10));
        if (b < 16) {
            b = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(b);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                gd8Var = new gd8(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                gd8Var = new gd8(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(gd8Var.a, gd8Var.b);
        }
        Map unmodifiableMap = DesugarCollections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.a).get()) {
            ujd.b("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void c(xz8 xz8Var, Object obj) {
        xz8Var.getClass();
        d(xz8Var, obj);
    }

    public final void d(xz8 xz8Var, Object obj) {
        xz8Var.getClass();
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(xz8Var);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(aq2.n((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(xz8Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(xz8Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(xz8Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x0026->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof yw7) {
            LinkedHashMap linkedHashMap = ((yw7) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    z = g46.a(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    z = true;
                                }
                                if (z) {
                                }
                            }
                            z = false;
                            if (z) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final String toString() {
        return aq2.g(this.a.entrySet(), ",\n", "{\n", "\n}", ll4.d, 24);
    }

    public /* synthetic */ yw7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
