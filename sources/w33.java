// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class w33 implements us4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // us4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ws4) obj2).invoke(((hb9) obj).a);
                return iccVar;
            case 1:
                ((ws4) obj2).invoke(((hb9) obj).a);
                return iccVar;
            default:
                hba hbaVar = (hba) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                nid.a((my5) obj, hbaVar);
                int f = hbaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = hbaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof vy5) {
                            arrayList.add(obj3);
                        }
                    }
                    vy5 vy5Var = (vy5) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (vy5Var != null && (names = vy5Var.names()) != null) {
                        for (String str : names) {
                            String str2 = pt5.a(hbaVar.e(), jba.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new uy5("The suggested name '" + str + "' for " + str2 + ' ' + hbaVar.g(i) + " is already one of the names for " + str2 + ' ' + hbaVar.g(((Number) um6.a(linkedHashMap, str)).intValue()) + " in " + hbaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? d44.a : linkedHashMap;
        }
    }
}
