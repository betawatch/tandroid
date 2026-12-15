// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym0 implements wm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yxb b;

    public /* synthetic */ ym0(yxb yxbVar, byte b) {
        this.a = b;
        this.b = yxbVar;
    }

    @Override // wm0
    public final int m(yxb yxbVar, boolean z) {
        byte b = this.a;
        yxb yxbVar2 = this.b;
        switch (b) {
            case 0:
                if (q4e.d(dlc.t0, yxbVar2)) {
                    return cyb.p1(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.De, yxbVar));
                }
                return hp2.o(cyb.u0(cyb.De, yxbVar), rv7.d4);
            case 1:
                if (q4e.d(dlc.t0, yxbVar2)) {
                    return cyb.p1(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.Ne, yxbVar));
                }
                return hp2.o(cyb.u0(z ? cyb.m8 : cyb.Ne, yxbVar), rv7.d4);
            default:
                if (q4e.d(dlc.t0, yxbVar2)) {
                    return cyb.p1(ye6.e(262144) ? 0.85f : 0.76f, cyb.u0(cyb.Ne, yxbVar));
                }
                return hp2.o(cyb.u0(z ? cyb.m8 : cyb.Ne, yxbVar), rv7.d4);
        }
    }
}
