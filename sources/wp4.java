// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wp4 implements hp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd9 b;

    public /* synthetic */ wp4(zd9 zd9Var, byte b) {
        this.a = b;
        this.b = zd9Var;
    }

    @Override // hp4
    public final Object c(Object obj, xy2 xy2Var) {
        byte b = this.a;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                zd9Var.a = obj;
                throw new j1(this);
            default:
                zd9Var.a = obj;
                throw new j1(this);
        }
    }
}
