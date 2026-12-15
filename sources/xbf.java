// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xbf {
    public static final xbf c = new xbf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final yi9 a = new yi9((byte) 2);

    public final pcf a(Class cls) {
        pcf l;
        Class cls2;
        Charset charset = y3f.a;
        if (cls == null) {
            zad.f("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        pcf pcfVar = (pcf) concurrentHashMap.get(cls);
        if (pcfVar != null) {
            return pcfVar;
        }
        Class cls3 = xcf.a;
        if (!f3f.class.isAssignableFrom(cls) && (cls2 = xcf.a) != null && !cls2.isAssignableFrom(cls)) {
            hi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        kcf zzb = ((n8f) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (f3f.class.isAssignableFrom(cls)) {
                l = new raf(xcf.d, x0f.a, zzb.a);
            } else {
                eff effVar = xcf.b;
                o0f o0fVar = x0f.b;
                if (o0fVar == null) {
                    trb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                l = new raf(effVar, o0fVar, zzb.a);
            }
        } else if (f3f.class.isAssignableFrom(cls)) {
            l = (zzb.d & 1) == 1 ? jaf.l(zzb, hbf.b, r6f.b, xcf.d, x0f.a, m9f.b) : jaf.l(zzb, hbf.b, r6f.b, xcf.d, null, m9f.b);
        } else if ((zzb.d & 1) == 1) {
            lbf lbfVar = hbf.a;
            b7f b7fVar = r6f.a;
            eff effVar2 = xcf.b;
            o0f o0fVar2 = x0f.b;
            if (o0fVar2 == null) {
                trb.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            l = jaf.l(zzb, lbfVar, b7fVar, effVar2, o0fVar2, m9f.a);
        } else {
            l = jaf.l(zzb, hbf.a, r6f.a, xcf.c, null, m9f.a);
        }
        pcf pcfVar2 = (pcf) concurrentHashMap.putIfAbsent(cls, l);
        return pcfVar2 != null ? pcfVar2 : l;
    }
}
