// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm0 implements vm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iwb b;

    public /* synthetic */ xm0(iwb iwbVar, byte b) {
        this.a = b;
        this.b = iwbVar;
    }

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        byte b = this.a;
        iwb iwbVar2 = this.b;
        switch (b) {
            case 0:
                if (v2e.d(njc.t0, iwbVar2)) {
                    return nwb.r1(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.Je, iwbVar));
                }
                return vo2.o(nwb.w0(nwb.Je, iwbVar), dv7.d4);
            case 1:
                if (v2e.d(njc.t0, iwbVar2)) {
                    return nwb.r1(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.Te, iwbVar));
                }
                return vo2.o(nwb.w0(z ? nwb.s8 : nwb.Te, iwbVar), dv7.d4);
            default:
                if (v2e.d(njc.t0, iwbVar2)) {
                    return nwb.r1(be6.e(262144) ? 0.85f : 0.76f, nwb.w0(nwb.Te, iwbVar));
                }
                return vo2.o(nwb.w0(z ? nwb.s8 : nwb.Te, iwbVar), dv7.d4);
        }
    }
}
