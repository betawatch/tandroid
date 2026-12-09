// default package

import j$.util.DesugarCollections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wm4 {
    public static final wm4 a = new wm4();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static um4 a(iia iiaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(iiaVar);
        if (obj != null) {
            return (um4) obj;
        }
        ul4.g(iiaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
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
    public final Object b(gz2 gz2Var) {
        vm4 vm4Var;
        int i;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (gz2Var instanceof vm4) {
            vm4Var = (vm4) gz2Var;
            int i2 = vm4Var.n;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vm4Var.n = i2 - TLObject.FLAG_31;
                Object obj = vm4Var.f;
                i = vm4Var.n;
                gz2 gz2Var2 = null;
                byte b2 = 1;
                if (i != 0) {
                    f7f.b(obj);
                    Map map = b;
                    map.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(sq6.b(map.size()));
                    it = map.entrySet().iterator();
                    linkedHashMap = linkedHashMap2;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = vm4Var.e;
                    linkedHashMap = vm4Var.d;
                    iia iiaVar = vm4Var.c;
                    it = vm4Var.b;
                    LinkedHashMap linkedHashMap3 = vm4Var.a;
                    f7f.b(obj);
                    iiaVar.getClass();
                    a13 a13Var = a(iiaVar).b;
                    if (a13Var == null) {
                        linkedHashMap.put(key, a13Var);
                        linkedHashMap = linkedHashMap3;
                        if (it.hasNext()) {
                            return linkedHashMap;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        iiaVar = (iia) entry.getKey();
                        gs2 gs2Var = new gs2((um4) entry.getValue(), (byte) 1);
                        vm4Var.a = linkedHashMap;
                        vm4Var.b = it;
                        vm4Var.c = iiaVar;
                        vm4Var.d = linkedHashMap;
                        vm4Var.e = key;
                        vm4Var.n = 1;
                        Object c = x3e.c(g54.a, new fa3(gs2Var, gz2Var2, b2), vm4Var);
                        c03 c03Var = c03.a;
                        if (c == c03Var) {
                            return c03Var;
                        }
                        linkedHashMap3 = linkedHashMap;
                        iiaVar.getClass();
                        a13 a13Var2 = a(iiaVar).b;
                        if (a13Var2 == null) {
                            ul4.g(iiaVar, " has not been registered.", "Subscriber ");
                            return null;
                        }
                    }
                }
            }
        }
        vm4Var = new vm4(this, gz2Var);
        Object obj2 = vm4Var.f;
        i = vm4Var.n;
        gz2 gz2Var22 = null;
        byte b22 = 1;
        if (i != 0) {
        }
    }
}
