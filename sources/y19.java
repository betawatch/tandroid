// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class y19 {
    public static final y19 c = new y19();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sfd a = new sfd((byte) 1);

    public final pz9 a(Class cls) {
        x94 x94Var;
        pz9 w;
        Class cls2;
        kv5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        pz9 pz9Var = (pz9) concurrentHashMap.get(cls);
        if (pz9Var != null) {
            return pz9Var;
        }
        Class cls3 = sz9.a;
        if (!sx4.class.isAssignableFrom(cls) && (cls2 = sz9.a) != null && !cls2.isAssignableFrom(cls)) {
            of6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        f89 a = ((do6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (sx4.class.isAssignableFrom(cls)) {
                w = new ua7(sz9.c, y94.a, a.a);
            } else {
                tfc tfcVar = sz9.b;
                x94 x94Var2 = y94.b;
                if (x94Var2 == null) {
                    knb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new ua7(tfcVar, x94Var2, a.a);
            }
        } else if (sx4.class.isAssignableFrom(cls)) {
            w = y97.w(a, wp7.b, gb6.b, sz9.c, op8.F(a.a()) != 1 ? y94.a : null, io6.b);
        } else {
            vp7 vp7Var = wp7.a;
            fb6 fb6Var = gb6.a;
            tfc tfcVar2 = sz9.b;
            if (op8.F(a.a()) != 1) {
                x94 x94Var3 = y94.b;
                if (x94Var3 == null) {
                    knb.g("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                x94Var = x94Var3;
            } else {
                x94Var = null;
            }
            w = y97.w(a, vp7Var, fb6Var, tfcVar2, x94Var, io6.a);
        }
        pz9 pz9Var2 = (pz9) concurrentHashMap.putIfAbsent(cls, w);
        return pz9Var2 != null ? pz9Var2 : w;
    }
}
