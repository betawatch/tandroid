// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class voe {
    public static rkc a(qrc qrcVar) {
        rkc rkcVar = new rkc();
        rkcVar.text = qrcVar;
        rkcVar.credit = new fsc();
        return rkcVar;
    }

    public static ArrayList b(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) instanceof mjc) {
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                c(arrayList, arrayList2);
                return arrayList2;
            }
        }
        return arrayList;
    }

    public static void c(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                oic oicVar = (oic) arrayList.get(i);
                if (oicVar instanceof mjc) {
                    c(((mjc) oicVar).blocks, arrayList2);
                } else if (oicVar != null) {
                    arrayList2.add(oicVar);
                }
            }
        }
    }
}
