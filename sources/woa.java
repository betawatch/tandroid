// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class woa extends ey2 {
    public String a;
    public uoa b;
    public /* synthetic */ Object c;
    public final /* synthetic */ xoa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public woa(xoa xoaVar, dy2 dy2Var) {
        super(dy2Var);
        this.d = xoaVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
