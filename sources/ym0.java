// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym0 implements wm0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cyb b;

    public /* synthetic */ ym0(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override // wm0
    public final int m(cyb cybVar, boolean z) {
        byte b = this.a;
        cyb cybVar2 = this.b;
        switch (b) {
            case 0:
                if (u4e.d(ilc.t0, cybVar2)) {
                    return gyb.p1(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.De, cybVar));
                }
                return hp2.o(gyb.u0(gyb.De, cybVar), uv7.d4);
            case 1:
                if (u4e.d(ilc.t0, cybVar2)) {
                    return gyb.p1(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.Ne, cybVar));
                }
                return hp2.o(gyb.u0(z ? gyb.m8 : gyb.Ne, cybVar), uv7.d4);
            default:
                if (u4e.d(ilc.t0, cybVar2)) {
                    return gyb.p1(bf6.e(262144) ? 0.85f : 0.76f, gyb.u0(gyb.Ne, cybVar));
                }
                return hp2.o(gyb.u0(z ? gyb.m8 : gyb.Ne, cybVar), uv7.d4);
        }
    }
}
