// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vm4 {
    public static final vm4 a = new vm4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static tm4 a(aia aiaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(aiaVar);
        if (obj != null) {
            return (tm4) obj;
        }
        ul4.g(aiaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0092 -> B:10:0x0093). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dz2 dz2Var) {
        um4 um4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (dz2Var instanceof um4) {
            um4Var = (um4) dz2Var;
            int i2 = um4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                um4Var.n = i2 - TLObject.FLAG_31;
                Object obj = um4Var.f;
                i = um4Var.n;
                dz2 dz2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    w6f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(rq6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = um4Var.e;
                    linkedHashMap = um4Var.d;
                    aia aiaVar = um4Var.c;
                    it = um4Var.b;
                    LinkedHashMap linkedHashMap3 = um4Var.a;
                    w6f.b(obj);
                    aiaVar.getClass();
                    x03 x03Var = a(aiaVar).b;
                    if (x03Var == null) {
                        linkedHashMap.put(key, x03Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        aiaVar = (aia) entry.getKey();
                        fs2 fs2Var = new fs2((tm4) entry.getValue(), (byte) 1);
                        um4Var.a = linkedHashMap;
                        um4Var.b = it;
                        um4Var.c = aiaVar;
                        um4Var.d = linkedHashMap;
                        um4Var.e = key;
                        um4Var.n = 1;
                        Object c = q3e.c(e54.a, new da3(fs2Var, dz2Var2, b2), um4Var);
                        zz2 zz2Var = zz2.a;
                        if (c == zz2Var) {
                            return zz2Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        aiaVar.getClass();
                        x03 x03Var2 = a(aiaVar).b;
                        if (x03Var2 == null) {
                            ul4.g(aiaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        um4Var = new um4(this, dz2Var);
        Object obj2 = um4Var.f;
        i = um4Var.n;
        dz2 dz2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
