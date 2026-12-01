// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wwa implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ wwa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.S1();
                break;
            case 1:
                cwc.N0(wzaVar.a, wzaVar.H0, wzaVar.getContext());
                break;
            default:
                wzaVar.S1();
                break;
        }
    }
}
