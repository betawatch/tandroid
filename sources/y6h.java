// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class y6h {
    public static final y6h c = new y6h();
    public final o1h a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public y6h() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        o1h o1hVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                o1hVar = (o1h) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                o1hVar = null;
            }
            if (o1hVar != null) {
                break;
            }
        }
        this.a = o1hVar == null ? new o1h() : o1hVar;
    }

    public final a8h a(Class cls) {
        u5h u5hVar;
        zzg zzgVar;
        obh obhVar;
        rsg rsgVar;
        d3h d3hVar;
        a8h n;
        Class cls2;
        Charset charset = mwg.a;
        if (cls == null) {
            tag.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        a8h a8hVar = (a8h) concurrentHashMap.get(cls);
        if (a8hVar != null) {
            return a8hVar;
        }
        o1h o1hVar = this.a;
        o1hVar.getClass();
        Class cls3 = l8h.a;
        if (!dwg.class.isAssignableFrom(cls) && (cls2 = l8h.a) != null && !cls2.isAssignableFrom(cls)) {
            ld6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        k7h zzb = o1hVar.a.zzb(cls);
        if (!((zzb.b.d & 2) == 2)) {
            if (dwg.class.isAssignableFrom(cls)) {
                int i = zzb.b.d & 1;
                u5hVar = b6h.b;
                if (i == 1) {
                    zzgVar = zzg.b;
                    obhVar = l8h.d;
                    rsgVar = btg.a;
                } else {
                    zzgVar = zzg.b;
                    obhVar = l8h.d;
                    rsgVar = null;
                }
                d3hVar = j3h.b;
            } else {
                if ((zzb.b.d & 1) == 1) {
                    u5hVar = b6h.a;
                    zzgVar = zzg.a;
                    obhVar = l8h.b;
                    rsgVar = btg.b;
                    if (rsgVar == null) {
                        fce.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    u5hVar = b6h.a;
                    zzgVar = zzg.a;
                    obhVar = l8h.c;
                    rsgVar = null;
                }
                d3hVar = j3h.a;
            }
            n = r4h.n(zzb, u5hVar, zzgVar, obhVar, rsgVar, d3hVar);
        } else if (dwg.class.isAssignableFrom(cls)) {
            n = new d5h(l8h.d, btg.a, zzb.a);
        } else {
            obh obhVar2 = l8h.b;
            rsg rsgVar2 = btg.b;
            if (rsgVar2 == null) {
                fce.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            n = new d5h(obhVar2, rsgVar2, zzb.a);
        }
        a8h a8hVar2 = (a8h) concurrentHashMap.putIfAbsent(cls, n);
        return a8hVar2 != null ? a8hVar2 : n;
    }
}
