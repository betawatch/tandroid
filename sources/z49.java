// default package

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z49 {
    public static final z49 c = new z49();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final fid a = new fid((byte) 1);

    public final c2a a(Class cls) {
        fa4 fa4Var;
        c2a w;
        Class cls2;
        cx5.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        c2a c2aVar = (c2a) concurrentHashMap.get(cls);
        if (c2aVar != null) {
            return c2aVar;
        }
        Class cls3 = f2a.a;
        if (!ly4.class.isAssignableFrom(cls) && (cls2 = f2a.a) != null && !cls2.isAssignableFrom(cls)) {
            jh6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        cb9 a = ((bq6) this.a.b).a(cls);
        if ((a.d & 2) == 2) {
            if (ly4.class.isAssignableFrom(cls)) {
                w = new qc7(f2a.c, ga4.a, a.a);
            } else {
                jic jicVar = f2a.b;
                fa4 fa4Var2 = ga4.b;
                if (fa4Var2 == null) {
                    bqb.d("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new qc7(jicVar, fa4Var2, a.a);
            }
        } else if (ly4.class.isAssignableFrom(cls)) {
            w = ub7.w(a, ur7.b, bd6.b, f2a.c, js8.F(a.a()) != 1 ? ga4.a : null, gq6.b);
        } else {
            tr7 tr7Var = ur7.a;
            ad6 ad6Var = bd6.a;
            jic jicVar2 = f2a.b;
            if (js8.F(a.a()) != 1) {
                fa4 fa4Var3 = ga4.b;
                if (fa4Var3 == null) {
                    bqb.d("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                fa4Var = fa4Var3;
            } else {
                fa4Var = null;
            }
            w = ub7.w(a, tr7Var, ad6Var, jicVar2, fa4Var, gq6.a);
        }
        c2a c2aVar2 = (c2a) concurrentHashMap.putIfAbsent(cls, w);
        return c2aVar2 != null ? c2aVar2 : w;
    }
}
