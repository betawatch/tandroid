// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vf4 extends xy2 {
    public xf4 a;
    public ef4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ xf4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf4(xf4 xf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = xf4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
