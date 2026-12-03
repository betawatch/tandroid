// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class x93 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ y93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x93(y93 y93Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = y93Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
