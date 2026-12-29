// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y3b {
    public final vk a;
    public final uhd b;
    public final uk c;

    public y3b(vk vkVar, uhd uhdVar) {
        long j;
        this.a = vkVar;
        this.b = uhdVar;
        h7b[][] h7bVarArr = h7b.S;
        if (uhdVar != null) {
            ArrayList<ddc> arrayList = uhdVar.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                ddc ddcVar = arrayList.get(i);
                i++;
                j += ddcVar.amount;
            }
        } else {
            j = 0;
        }
        vk vkVar2 = vk.a;
        if (vkVar == vkVar2) {
            this.c = uk.h(j, vkVar2);
            return;
        }
        vk vkVar3 = vk.b;
        if (vkVar == vkVar3) {
            this.c = uk.j(j, vkVar3);
        } else {
            this.c = uk.j(0L, vkVar2);
        }
    }
}
