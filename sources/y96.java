// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class y96 implements i06 {
    public final i06 a;
    public final x96 b;

    public y96(i06 i06Var) {
        eib eibVar = eib.a;
        this.a = i06Var;
        this.b = new x96(eib.b, i06Var.d());
    }

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        x96 x96Var = this.b;
        m30 a = m30Var.a(x96Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(x96Var, i, eib.a, key);
            i += 2;
            a.i(x96Var, i2, this.a, value);
        }
        a.l(x96Var);
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        qqf a = qqfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            eib eibVar = eib.a;
            x96 x96Var = this.b;
            Object k = a.k(x96Var, i, eibVar, null);
            int b2 = a.b(x96Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                i06 i06Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (i06Var.d().e() instanceof fr8)) ? a.k(x96Var, b2, i06Var, null) : a.k(x96Var, b2, i06Var, ao6.a(linkedHashMap2, k)));
            } else {
                wka.h(m00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // i06
    public final mda d() {
        return this.b;
    }
}
