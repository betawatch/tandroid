// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym0 implements wm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rxb b;

    public /* synthetic */ ym0(rxb rxbVar, byte b) {
        this.a = b;
        this.b = rxbVar;
    }

    @Override // wm0
    public final int m(rxb rxbVar, boolean z) {
        byte b = this.a;
        rxb rxbVar2 = this.b;
        switch (b) {
            case 0:
                if (g4e.d(wkc.t0, rxbVar2)) {
                    return vxb.p1(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.De, rxbVar));
                }
                return hp2.o(vxb.u0(vxb.De, rxbVar), ov7.d4);
            case 1:
                if (g4e.d(wkc.t0, rxbVar2)) {
                    return vxb.p1(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.Ne, rxbVar));
                }
                return hp2.o(vxb.u0(z ? vxb.m8 : vxb.Ne, rxbVar), ov7.d4);
            default:
                if (g4e.d(wkc.t0, rxbVar2)) {
                    return vxb.p1(we6.e(262144) ? 0.85f : 0.76f, vxb.u0(vxb.Ne, rxbVar));
                }
                return hp2.o(vxb.u0(z ? vxb.m8 : vxb.Ne, rxbVar), ov7.d4);
        }
    }
}
