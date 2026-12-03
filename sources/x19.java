// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x19 {
    public static final x19 c = new x19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rfd a = new rfd((byte) 1);

    public final oz9 a(Class cls) {
        x94 x94Var;
        oz9 w;
        Class cls2;
        jv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        oz9 oz9Var = (oz9) concurrentHashMap.get(cls);
        if (oz9Var != null) {
            return oz9Var;
        }
        Class cls3 = rz9.a;
        if (!rx4.class.isAssignableFrom(cls) && (cls2 = rz9.a) != null && !cls2.isAssignableFrom(cls)) {
            nf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        e89 a = ((co6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (rx4.class.isAssignableFrom(cls)) {
                w = new ta7(rz9.c, y94.a, a.a);
            } else {
                sfc sfcVar = rz9.b;
                x94 x94Var2 = y94.b;
                if (x94Var2 == null) {
                    jnb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new ta7(sfcVar, x94Var2, a.a);
            }
        } else if (rx4.class.isAssignableFrom(cls)) {
            w = x97.w(a, vp7.b, fb6.b, rz9.c, np8.F(a.a()) != 1 ? y94.a : null, ho6.b);
        } else {
            up7 up7Var = vp7.a;
            eb6 eb6Var = fb6.a;
            sfc sfcVar2 = rz9.b;
            if (np8.F(a.a()) != 1) {
                x94 x94Var3 = y94.b;
                if (x94Var3 == null) {
                    jnb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                x94Var = x94Var3;
            } else {
                x94Var = null;
            }
            w = x97.w(a, up7Var, eb6Var, sfcVar2, x94Var, ho6.a);
        }
        oz9 oz9Var2 = (oz9) concurrentHashMap.putIfAbsent(cls, w);
        return oz9Var2 != null ? oz9Var2 : w;
    }
}
