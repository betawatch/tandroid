// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class x23 implements fu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fu4
    public final Object invoke() {
        String[] names;
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((hu4) obj2).invoke(((cd9) obj).a);
                return fgfVar;
            case 1:
                ((hu4) obj2).invoke(((cd9) obj).a);
                return fgfVar;
            default:
                hca hcaVar = (hca) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                iog.a((c06) obj, hcaVar);
                int f = hcaVar.f();
                for (int i = 0; i < f; i++) {
                    List h = hcaVar.h(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : h) {
                        if (obj3 instanceof l06) {
                            arrayList.add(obj3);
                        }
                    }
                    l06 l06Var = (l06) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (l06Var != null && (names = l06Var.names()) != null) {
                        for (String str : names) {
                            String str2 = lv5.a(hcaVar.e(), jca.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new k06("The suggested name '" + str + "' for " + str2 + ' ' + hcaVar.g(i) + " is already one of the names for " + str2 + ' ' + hcaVar.g(((Number) bp6.a(linkedHashMap, str)).intValue()) + " in " + hcaVar);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? g44.a : linkedHashMap;
        }
    }
}
