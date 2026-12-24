// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zd6 implements h46 {
    public final h46 a;
    public final yd6 b;

    public zd6(h46 h46Var) {
        gpb gpbVar = gpb.a;
        this.a = h46Var;
        this.b = new yd6(gpb.b, h46Var.d());
    }

    @Override // h46
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        yd6 yd6Var = this.b;
        k40 a = k40Var.a(yd6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(yd6Var, i, gpb.a, key);
            i += 2;
            a.i(yd6Var, i2, this.a, value);
        }
        a.l(yd6Var);
    }

    @Override // h46
    public final Object c(kzf kzfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        kzf b = kzfVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c == -1) {
                b.o(d());
                return linkedHashMap;
            }
            int i = c + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            gpb gpbVar = gpb.a;
            yd6 yd6Var = this.b;
            Object k = b.k(yd6Var, i, gpbVar, null);
            int c2 = b.c(yd6Var);
            if (c2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                h46 h46Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (h46Var.d().e() instanceof dx8)) ? b.k(yd6Var, c2, h46Var, null) : b.k(yd6Var, c2, h46Var, ss6.a(linkedHashMap2, k)));
            } else {
                ila.j(o40.i(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // h46
    public final nja d() {
        return this.b;
    }
}
