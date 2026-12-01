// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y96 implements j06 {
    public final j06 a;
    public final x96 b;

    public y96(j06 j06Var) {
        dib dibVar = dib.a;
        this.a = j06Var;
        this.b = new x96(dib.b, j06Var.d());
    }

    @Override // j06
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
            a.i(x96Var, i, dib.a, key);
            i += 2;
            a.i(x96Var, i2, this.a, value);
        }
        a.l(x96Var);
    }

    @Override // j06
    public final Object c(pqf pqfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        pqf a = pqfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            dib dibVar = dib.a;
            x96 x96Var = this.b;
            Object k = a.k(x96Var, i, dibVar, null);
            int b2 = a.b(x96Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                j06 j06Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (j06Var.d().e() instanceof er8)) ? a.k(x96Var, b2, j06Var, null) : a.k(x96Var, b2, j06Var, bo6.a(linkedHashMap2, k)));
            } else {
                vka.i(m00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // j06
    public final lda d() {
        return this.b;
    }
}
