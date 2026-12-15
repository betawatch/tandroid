// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zbf {
    public static final zbf c = new zbf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final aj9 a = new aj9((byte) 2);

    public final rcf a(Class cls) {
        rcf l;
        Class cls2;
        Charset charset = a4f.a;
        if (cls == null) {
            bbd.f("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        rcf rcfVar = (rcf) concurrentHashMap.get(cls);
        if (rcfVar != null) {
            return rcfVar;
        }
        Class cls3 = zcf.a;
        if (!h3f.class.isAssignableFrom(cls) && (cls2 = zcf.a) != null && !cls2.isAssignableFrom(cls)) {
            ji6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        mcf zzb = ((p8f) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (h3f.class.isAssignableFrom(cls)) {
                l = new taf(zcf.d, z0f.a, zzb.a);
            } else {
                gff gffVar = zcf.b;
                q0f q0fVar = z0f.b;
                if (q0fVar == null) {
                    vrb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new taf(gffVar, q0fVar, zzb.a);
            }
        } else if (h3f.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? laf.l(zzb, jbf.b, t6f.b, zcf.d, z0f.a, o9f.b) : laf.l(zzb, jbf.b, t6f.b, zcf.d, null, o9f.b);
        } else if ((zzb.d & 1) == 1) {
            nbf nbfVar = jbf.a;
            d7f d7fVar = t6f.a;
            gff gffVar2 = zcf.b;
            q0f q0fVar2 = z0f.b;
            if (q0fVar2 == null) {
                vrb.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = laf.l(zzb, nbfVar, d7fVar, gffVar2, q0fVar2, o9f.a);
        } else {
            l = laf.l(zzb, jbf.a, t6f.a, zcf.c, null, o9f.a);
        }
        rcf rcfVar2 = (rcf) concurrentHashMap.putIfAbsent(cls, l);
        return rcfVar2 != null ? rcfVar2 : l;
    }
}
