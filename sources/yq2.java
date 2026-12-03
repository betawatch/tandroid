// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yq2 extends ar2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ cr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yq2(cr2 cr2Var, byte b) {
        super(cr2Var);
        this.f = b;
        this.h = cr2Var;
    }

    @Override // ar2
    public final Object a(int i) {
        byte b = this.f;
        cr2 cr2Var = this.h;
        switch (b) {
            case 0:
                return cr2Var.g(i);
            case 1:
                return new br2(cr2Var, i);
            default:
                return cr2Var.l(i);
        }
    }
}
