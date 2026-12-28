// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vue implements re {
    public final /* synthetic */ xue a;

    public /* synthetic */ vue(xue xueVar) {
        this.a = xueVar;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ave aveVar = this.a.a;
        Iterator it = aveVar.e.iterator();
        while (it.hasNext()) {
            aveVar.h0(((Integer) it.next()).intValue());
        }
        aveVar.e.clear();
        aveVar.i0();
    }
}
