// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wfc implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fgc b;

    public /* synthetic */ wfc(fgc fgcVar, byte b) {
        this.a = b;
        this.b = fgcVar;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                fgcVar.finishFragment();
                break;
            case 1:
                fgcVar.G0();
                fgcVar.finishFragment();
                break;
            case 2:
                fgcVar.S = "";
                fgcVar.J0(false);
                break;
            case 3:
                fgcVar.o0();
                break;
            default:
                fgcVar.u0();
                break;
        }
    }
}
