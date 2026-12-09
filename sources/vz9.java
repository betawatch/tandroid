// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vz9 extends hz2 {
    public uga a;
    public xp7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ uga d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz9(uga ugaVar, hz2 hz2Var) {
        super(hz2Var);
        this.d = ugaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.Z(this);
    }
}
