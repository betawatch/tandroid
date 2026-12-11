// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym0 implements wm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewb b;

    public /* synthetic */ ym0(ewb ewbVar, byte b) {
        this.a = b;
        this.b = ewbVar;
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        byte b = this.a;
        ewb ewbVar2 = this.b;
        switch (b) {
            case 0:
                if (o2e.d(djc.t0, ewbVar2)) {
                    return jwb.r1(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.Je, ewbVar));
                }
                return vo2.o(jwb.w0(jwb.Je, ewbVar), ru7.d4);
            case 1:
                if (o2e.d(djc.t0, ewbVar2)) {
                    return jwb.r1(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.Te, ewbVar));
                }
                return vo2.o(jwb.w0(z ? jwb.s8 : jwb.Te, ewbVar), ru7.d4);
            default:
                if (o2e.d(djc.t0, ewbVar2)) {
                    return jwb.r1(ae6.e(262144) ? 0.85f : 0.76f, jwb.w0(jwb.Te, ewbVar));
                }
                return vo2.o(jwb.w0(z ? jwb.s8 : jwb.Te, ewbVar), ru7.d4);
        }
    }
}
