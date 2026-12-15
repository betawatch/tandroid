// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vva extends rz2 {
    public Object a;
    public gq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ yva d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vva(yva yvaVar, qz2 qz2Var) {
        super(qz2Var);
        this.d = yvaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
