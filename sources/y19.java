// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y19 {
    public static final y19 c = new y19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rfd a = new rfd((byte) 1);

    public final pz9 a(Class cls) {
        y94 y94Var;
        pz9 w;
        Class cls2;
        lv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        pz9 pz9Var = (pz9) concurrentHashMap.get(cls);
        if (pz9Var != null) {
            return pz9Var;
        }
        Class cls3 = sz9.a;
        if (!tx4.class.isAssignableFrom(cls) && (cls2 = sz9.a) != null && !cls2.isAssignableFrom(cls)) {
            pf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        f89 a = ((eo6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (tx4.class.isAssignableFrom(cls)) {
                w = new va7(sz9.c, z94.a, a.a);
            } else {
                tfc tfcVar = sz9.b;
                y94 y94Var2 = z94.b;
                if (y94Var2 == null) {
                    knb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new va7(tfcVar, y94Var2, a.a);
            }
        } else if (tx4.class.isAssignableFrom(cls)) {
            w = z97.w(a, wp7.b, hb6.b, sz9.c, op8.F(a.a()) != 1 ? z94.a : null, jo6.b);
        } else {
            vp7 vp7Var = wp7.a;
            gb6 gb6Var = hb6.a;
            tfc tfcVar2 = sz9.b;
            if (op8.F(a.a()) != 1) {
                y94 y94Var3 = z94.b;
                if (y94Var3 == null) {
                    knb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                y94Var = y94Var3;
            } else {
                y94Var = null;
            }
            w = z97.w(a, vp7Var, gb6Var, tfcVar2, y94Var, jo6.a);
        }
        pz9 pz9Var2 = (pz9) concurrentHashMap.putIfAbsent(cls, w);
        return pz9Var2 != null ? pz9Var2 : w;
    }
}
