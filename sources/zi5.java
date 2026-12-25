// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zi5 extends zq {
    public final /* synthetic */ ul5 c;

    public zi5(ul5 ul5Var) {
        this.c = ul5Var;
    }

    @Override // zq
    public final int i(int i) {
        int size = this.c.f4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
