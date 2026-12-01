// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xka implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eoa b;

    public /* synthetic */ xka(eoa eoaVar, byte b) {
        this.a = b;
        this.b = eoaVar;
    }

    @Override // shc
    public final void a(Object obj) {
        bca bcaVar;
        byte b = this.a;
        eoa eoaVar = this.b;
        xab xabVar = (xab) obj;
        switch (b) {
            case 0:
                eoaVar.getClass();
                bcaVar = new bca(eoaVar, xabVar, (byte) 9);
                break;
            default:
                int[] iArr = eoa.t2;
                bcaVar = new bca(eoaVar, xabVar, (byte) 9);
                break;
        }
        gl.e3(bcaVar, 100L);
    }
}
