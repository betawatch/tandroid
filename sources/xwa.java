// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
