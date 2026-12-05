// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vec implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efc b;

    public /* synthetic */ vec(efc efcVar, byte b) {
        this.a = b;
        this.b = efcVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                efcVar.finishFragment();
                break;
            case 1:
                efcVar.G0();
                efcVar.finishFragment();
                break;
            case 2:
                efcVar.S = "";
                efcVar.J0(false);
                break;
            case 3:
                efcVar.o0();
                break;
            default:
                efcVar.u0();
                break;
        }
    }
}
