// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z1i {
    public static final z1i c = new z1i();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final kq6 a = new kq6((byte) 1);

    public final s2i a(Class cls) {
        s2i l;
        Class cls2;
        Charset charset = buh.a;
        if (cls == null) {
            i3g.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        s2i s2iVar = (s2i) concurrentHashMap.get(cls);
        if (s2iVar != null) {
            return s2iVar;
        }
        Class cls3 = a3i.a;
        if (!ith.class.isAssignableFrom(cls) && (cls2 = a3i.a) != null && !cls2.isAssignableFrom(cls)) {
            ej6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        n2i zzb = ((pyh) this.a.b).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (ith.class.isAssignableFrom(cls)) {
                l = new t0i(a3i.d, arh.a, zzb.a);
            } else {
                h5i h5iVar = a3i.b;
                rqh rqhVar = arh.b;
                if (rqhVar == null) {
                    rfe.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new t0i(h5iVar, rqhVar, zzb.a);
            }
        } else if (ith.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? l0i.l(zzb, k1i.b, uwh.b, a3i.d, arh.a, ozh.b) : l0i.l(zzb, k1i.b, uwh.b, a3i.d, null, ozh.b);
        } else if ((zzb.d & 1) == 1) {
            o1i o1iVar = k1i.a;
            exh exhVar = uwh.a;
            h5i h5iVar2 = a3i.b;
            rqh rqhVar2 = arh.b;
            if (rqhVar2 == null) {
                rfe.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = l0i.l(zzb, o1iVar, exhVar, h5iVar2, rqhVar2, ozh.a);
        } else {
            l = l0i.l(zzb, k1i.a, uwh.a, a3i.c, null, ozh.a);
        }
        s2i s2iVar2 = (s2i) concurrentHashMap.putIfAbsent(cls, l);
        return s2iVar2 != null ? s2iVar2 : l;
    }
}
