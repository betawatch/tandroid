// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wvf {
    public static final wvf c = new wvf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rjd a = new rjd((byte) 2);

    public final zvf a(Class cls) {
        zvf j;
        Class cls2;
        Charset charset = kuf.a;
        if (cls == null) {
            oad.f("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        zvf zvfVar = (zvf) concurrentHashMap.get(cls);
        if (zvfVar != null) {
            return zvfVar;
        }
        Class cls3 = awf.a;
        if (!buf.class.isAssignableFrom(cls) && (cls2 = awf.a) != null && !cls2.isAssignableFrom(cls)) {
            ei6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        yvf zzb = ((gvf) this.a.a).zzb(cls);
        if ((zzb.d & 2) == 2) {
            if (buf.class.isAssignableFrom(cls)) {
                j = new svf(awf.c, vtf.a, zzb.a);
            } else {
                jwf jwfVar = awf.b;
                utf utfVar = vtf.b;
                if (utfVar == null) {
                    irb.b("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                j = new svf(jwfVar, utfVar, zzb.a);
            }
        } else if (buf.class.isAssignableFrom(cls)) {
            if (zzb.a() - 1 != 1) {
                int i = uvf.a;
                cvf cvfVar = evf.b;
                jwf jwfVar2 = awf.c;
                utf utfVar2 = vtf.a;
                int i2 = ivf.a;
                j = rvf.j(zzb, cvfVar, jwfVar2, utfVar2);
            } else {
                int i3 = uvf.a;
                cvf cvfVar2 = evf.b;
                jwf jwfVar3 = awf.c;
                int i4 = ivf.a;
                j = rvf.j(zzb, cvfVar2, jwfVar3, null);
            }
        } else if (zzb.a() - 1 != 1) {
            int i5 = uvf.a;
            avf avfVar = evf.a;
            jwf jwfVar4 = awf.b;
            utf utfVar3 = vtf.b;
            if (utfVar3 == null) {
                irb.b("Protobuf runtime is not correctly loaded.");
                return null;
            }
            int i6 = ivf.a;
            j = rvf.j(zzb, avfVar, jwfVar4, utfVar3);
        } else {
            int i7 = uvf.a;
            avf avfVar2 = evf.a;
            jwf jwfVar5 = awf.b;
            int i8 = ivf.a;
            j = rvf.j(zzb, avfVar2, jwfVar5, null);
        }
        zvf zvfVar2 = (zvf) concurrentHashMap.putIfAbsent(cls, j);
        return zvfVar2 == null ? j : zvfVar2;
    }
}
