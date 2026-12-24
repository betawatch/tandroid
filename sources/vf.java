// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements d68, mo0, fo9, hl6, ny2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ vf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ny2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        px8 px8Var = (px8) obj;
        switch (b) {
            case 7:
                px8Var.e0(i);
                break;
            case 8:
                px8Var.K(i);
                break;
            case 9:
                px8Var.n0(i);
                break;
            default:
                px8Var.I0(i);
                break;
        }
    }

    @Override // d68
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return xo6.M0(2131748167, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return xo6.D0().x0().format(epochMilli);
                }
                return xo6.D0().z0().format(epochMilli) + ", " + xo6.D0().v0().format(epochMilli);
        }
    }

    @Override // hl6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        cx8 cx8Var = (cx8) obj;
        switch (b) {
            case 4:
                cx8Var.g(i);
                break;
            default:
                cx8Var.h(i);
                break;
        }
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        return fie.n(ol6.e(262144) ? 0.85f : 0.8f, l8c.u0(this.b, h8cVar), l8c.u0(l8c.X5, h8cVar));
    }

    @Override // fo9
    public final int run() {
        return this.b;
    }
}
