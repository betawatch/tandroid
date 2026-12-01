// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xwa implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ xwa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.S1();
                break;
            case 1:
                dwc.O0(xzaVar.a, xzaVar.H0, xzaVar.getContext());
                break;
            default:
                xzaVar.S1();
                break;
        }
    }
}
