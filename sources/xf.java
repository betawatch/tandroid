// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf implements sy7, mn0, ve9, we6, nv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ xf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // nv2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        ap8 ap8Var = (ap8) obj;
        switch (b) {
            case 7:
                ap8Var.e0(i);
                break;
            case 8:
                ap8Var.K(i);
                break;
            case 9:
                ap8Var.n0(i);
                break;
            default:
                ap8Var.I0(i);
                break;
        }
    }

    @Override // sy7
    public final String b(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return ki6.M0(2131748170, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return ki6.D0().x0().format(epochMilli);
                }
                return ki6.D0().z0().format(epochMilli) + ", " + ki6.D0().v0().format(epochMilli);
        }
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        return ksg.n(crh.e(262144) ? 0.85f : 0.8f, aje.u0(this.b, wieVar), aje.u0(aje.X5, wieVar));
    }

    @Override // we6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        no8 no8Var = (no8) obj;
        switch (b) {
            case 4:
                no8Var.g(i);
                break;
            default:
                no8Var.c(i);
                break;
        }
    }

    @Override // ve9
    public final int run() {
        return this.b;
    }
}
