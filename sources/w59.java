// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class w59 {
    public static final w59 c = new w59();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ekd a = new ekd((byte) 1);

    public final f3a a(Class cls) {
        va4 va4Var;
        f3a w;
        Class cls2;
        by5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        f3a f3aVar = (f3a) concurrentHashMap.get(cls);
        if (f3aVar != null) {
            return f3aVar;
        }
        Class cls3 = i3a.a;
        if (!cz4.class.isAssignableFrom(cls) && (cls2 = i3a.a) != null && !cls2.isAssignableFrom(cls)) {
            ji6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        ac9 a = ((zq6) this.a.a).a(cls);
        if ((a.d & 2) == 2) {
            if (cz4.class.isAssignableFrom(cls)) {
                w = new fd7(i3a.c, wa4.a, a.a);
            } else {
                dkc dkcVar = i3a.b;
                va4 va4Var2 = wa4.b;
                if (va4Var2 == null) {
                    vrb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new fd7(dkcVar, va4Var2, a.a);
            }
        } else if (cz4.class.isAssignableFrom(cls)) {
            w = jc7.w(a, js7.b, be6.b, i3a.c, ft8.F(a.a()) != 1 ? wa4.a : null, er6.b);
        } else {
            is7 is7Var = js7.a;
            ae6 ae6Var = be6.a;
            dkc dkcVar2 = i3a.b;
            if (ft8.F(a.a()) != 1) {
                va4 va4Var3 = wa4.b;
                if (va4Var3 == null) {
                    vrb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                va4Var = va4Var3;
            } else {
                va4Var = null;
            }
            w = jc7.w(a, is7Var, ae6Var, dkcVar2, va4Var, er6.a);
        }
        f3a f3aVar2 = (f3a) concurrentHashMap.putIfAbsent(cls, w);
        return f3aVar2 != null ? f3aVar2 : w;
    }
}
