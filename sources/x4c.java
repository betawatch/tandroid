// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x4c implements ed {
    public final /* synthetic */ z4c a;

    public /* synthetic */ x4c(z4c z4cVar) {
        this.a = z4cVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        c5c c5cVar = this.a.a;
        Iterator it = c5cVar.e.iterator();
        while (it.hasNext()) {
            c5cVar.Y(((Integer) it.next()).intValue());
        }
        c5cVar.e.clear();
        c5cVar.Z();
    }
}
