// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yj6 implements fa6 {
    public final fa6 a;
    public final xj6 b;

    public yj6(fa6 fa6Var) {
        cwb cwbVar = cwb.a;
        this.a = fa6Var;
        this.b = new xj6(cwb.b, fa6Var.d());
    }

    @Override // fa6
    public final void b(u50 u50Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        xj6 xj6Var = this.b;
        u50 a = u50Var.a(xj6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(xj6Var, i, cwb.a, key);
            i += 2;
            a.i(xj6Var, i2, this.a, value);
        }
        a.l(xj6Var);
    }

    @Override // fa6
    public final Object c(l7g l7gVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        l7g a = l7gVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            cwb cwbVar = cwb.a;
            xj6 xj6Var = this.b;
            Object k = a.k(xj6Var, i, cwbVar, null);
            int b2 = a.b(xj6Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                fa6 fa6Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (fa6Var.d().e() instanceof t29)) ? a.k(xj6Var, b2, fa6Var, null) : a.k(xj6Var, b2, fa6Var, fy6.a(linkedHashMap2, k)));
            } else {
                wfa.n(y50.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // fa6
    public final fqa d() {
        return this.b;
    }
}
