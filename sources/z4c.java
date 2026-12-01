// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z4c implements ed {
    public final /* synthetic */ b5c a;

    public /* synthetic */ z4c(b5c b5cVar) {
        this.a = b5cVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        e5c e5cVar = this.a.a;
        Iterator it = e5cVar.e.iterator();
        while (it.hasNext()) {
            e5cVar.Z(((Integer) it.next()).intValue());
        }
        e5cVar.e.clear();
        e5cVar.a0();
    }
}
