// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class v83 extends ey2 {
    public sda a;
    public /* synthetic */ Object b;
    public final /* synthetic */ sda c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v83(sda sdaVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = sdaVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.i(this);
    }
}
