// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ze4 extends ey2 {
    public bf4 a;
    public ie4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ bf4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze4(bf4 bf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.e = bf4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
