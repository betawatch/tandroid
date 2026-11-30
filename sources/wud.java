// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wud extends PhantomReference {
    public final Set a;
    public final sv b;

    public /* synthetic */ wud(xi2 xi2Var, ReferenceQueue referenceQueue, Set set, sv svVar) {
        super(xi2Var, referenceQueue);
        this.a = set;
        this.b = svVar;
    }
}
