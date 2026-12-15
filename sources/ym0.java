// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym0 implements wm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ayb b;

    public /* synthetic */ ym0(ayb aybVar, byte b) {
        this.a = b;
        this.b = aybVar;
    }

    @Override // wm0
    public final int m(ayb aybVar, boolean z) {
        byte b = this.a;
        ayb aybVar2 = this.b;
        switch (b) {
            case 0:
                if (s4e.d(glc.t0, aybVar2)) {
                    return eyb.p1(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.De, aybVar));
                }
                return hp2.o(eyb.u0(eyb.De, aybVar), sv7.d4);
            case 1:
                if (s4e.d(glc.t0, aybVar2)) {
                    return eyb.p1(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.Ne, aybVar));
                }
                return hp2.o(eyb.u0(z ? eyb.m8 : eyb.Ne, aybVar), sv7.d4);
            default:
                if (s4e.d(glc.t0, aybVar2)) {
                    return eyb.p1(ze6.e(262144) ? 0.85f : 0.76f, eyb.u0(eyb.Ne, aybVar));
                }
                return hp2.o(eyb.u0(z ? eyb.m8 : eyb.Ne, aybVar), sv7.d4);
        }
    }
}
