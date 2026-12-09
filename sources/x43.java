// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class x43 implements dv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x43(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // dv4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((fv4) obj2).invoke(((sg9) obj).a);
                return whcVar;
            case 1:
                ((fv4) obj2).invoke(((sg9) obj).a);
                return whcVar;
            default:
                oga ogaVar = (oga) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                kod.a((g26) obj, ogaVar);
                int f = ogaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = ogaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof p26) {
                            arrayList.add(obj3);
                        }
                    }
                    p26 p26Var = (p26) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (p26Var != null && (names = p26Var.names()) != null) {
                        for (String str : names) {
                            String str2 = hx5.a(ogaVar.e(), qga.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new o26("The suggested name '" + str + "' for " + str2 + ' ' + ogaVar.g(i) + " is already one of the names for " + str2 + ' ' + ogaVar.g(((Number) sq6.a(linkedHashMap, str)).intValue()) + " in " + ogaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? k54.a : linkedHashMap;
        }
    }
}
