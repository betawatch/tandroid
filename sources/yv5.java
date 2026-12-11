// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yv5 extends ez2 {
    public Object a;
    public /* synthetic */ Object b;
    public final /* synthetic */ psf c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv5(psf psfVar, ez2 ez2Var) {
        super(ez2Var);
        this.c = psfVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.C(null, this);
    }
}
