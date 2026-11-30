// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class y23 implements ps4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ps4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((rs4) obj2).invoke(((xa9) obj).a);
                return xbcVar;
            case 1:
                ((rs4) obj2).invoke(((xa9) obj).a);
                return xbcVar;
            default:
                bba bbaVar = (bba) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                aid.a((rx5) obj, bbaVar);
                int f = bbaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = bbaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof ay5) {
                            arrayList.add(obj3);
                        }
                    }
                    ay5 ay5Var = (ay5) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (ay5Var != null && (names = ay5Var.names()) != null) {
                        for (String str : names) {
                            String str2 = us5.a(bbaVar.e(), dba.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new zx5("The suggested name '" + str + "' for " + str2 + ' ' + bbaVar.g(i) + " is already one of the names for " + str2 + ' ' + bbaVar.g(((Number) zl6.a(linkedHashMap, str)).intValue()) + " in " + bbaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? h34.a : linkedHashMap;
        }
    }
}
