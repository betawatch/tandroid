// default package

import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y06 extends wcc {
    public final /* synthetic */ aw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y06(Iterator it, aw4 aw4Var) {
        super(it);
        this.b = aw4Var;
    }

    @Override // wcc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
