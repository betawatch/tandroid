// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wf4 extends yy2 {
    public yf4 a;
    public ff4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ yf4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf4(yf4 yf4Var, yy2 yy2Var) {
        super(yy2Var);
        this.e = yf4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
