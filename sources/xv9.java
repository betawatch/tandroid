// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class xv9 extends ix2 {
    public r7g a;
    public on7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ r7g d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv9(r7g r7gVar, ix2 ix2Var) {
        super(ix2Var);
        this.d = r7gVar;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.Q(this);
    }
}
