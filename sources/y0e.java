// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class y0e extends PhantomReference {
    public final Set a;
    public final ow b;

    public /* synthetic */ y0e(nk2 nk2Var, ReferenceQueue referenceQueue, Set set, ow owVar) {
        super(nk2Var, referenceQueue);
        this.a = set;
        this.b = owVar;
    }
}
