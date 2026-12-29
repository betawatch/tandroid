// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxe implements re {
    public final /* synthetic */ aye a;

    public /* synthetic */ yxe(aye ayeVar) {
        this.a = ayeVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        dye dyeVar = this.a.a;
        Iterator it = dyeVar.e.iterator();
        while (it.hasNext()) {
            dyeVar.h0(((Integer) it.next()).intValue());
        }
        dyeVar.e.clear();
        dyeVar.i0();
    }
}
