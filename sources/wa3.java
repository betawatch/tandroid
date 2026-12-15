// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wa3 extends rz2 {
    public jb3 a;
    public gq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jb3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa3(jb3 jb3Var, rz2 rz2Var) {
        super(rz2Var);
        this.d = jb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
