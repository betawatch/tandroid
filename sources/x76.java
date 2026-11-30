// default package

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x76 implements iy5 {
    public final iy5 a;
    public final w76 b;

    public x76(iy5 iy5Var) {
        rfb rfbVar = rfb.a;
        this.a = iy5Var;
        this.b = new w76(rfb.b, iy5Var.d());
    }

    @Override // iy5
    public final void b(c30 c30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        w76 w76Var = this.b;
        c30 a = c30Var.a(w76Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(w76Var, i, rfb.a, key);
            i += 2;
            a.i(w76Var, i2, this.a, value);
        }
        a.l(w76Var);
    }

    @Override // iy5
    public final Object c(vnf vnfVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        vnf a = vnfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b == -1) {
                a.o(d());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            rfb rfbVar = rfb.a;
            w76 w76Var = this.b;
            Object k = a.k(w76Var, i, rfbVar, null);
            int b2 = a.b(w76Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(k);
                iy5 iy5Var = this.a;
                linkedHashMap2.put(k, (!containsKey || (iy5Var.d().e() instanceof so8)) ? a.k(w76Var, b2, iy5Var, null) : a.k(w76Var, b2, iy5Var, zl6.a(linkedHashMap2, k)));
            } else {
                p0b.a(b00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // iy5
    public final bba d() {
        return this.b;
    }
}
