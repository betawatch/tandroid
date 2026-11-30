// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd implements gt7, ca9, ha6, xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ yd(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        yj8 yj8Var = (yj8) obj;
        switch (b) {
            case 6:
                yj8Var.e0(i);
                break;
            case 7:
                yj8Var.K(i);
                break;
            case 8:
                yj8Var.n0(i);
                break;
            default:
                yj8Var.I0(i);
                break;
        }
    }

    @Override // gt7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return xd6.M0(2131748277, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return xd6.D0().x0().format(epochMilli);
                }
                return xd6.D0().z0().format(epochMilli) + ", " + xd6.D0().v0().format(epochMilli);
        }
    }

    @Override // ha6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        lj8 lj8Var = (lj8) obj;
        switch (b) {
            case 3:
                lj8Var.g(i);
                break;
            default:
                lj8Var.d(i);
                break;
        }
    }

    @Override // ca9
    public final int run() {
        return this.b;
    }
}
