// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
