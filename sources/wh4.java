// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wh4 extends vy2 {
    public yh4 a;
    public eh4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ yh4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh4(yh4 yh4Var, vy2 vy2Var) {
        super(vy2Var);
        this.e = yh4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
