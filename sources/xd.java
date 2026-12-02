// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd implements lu7, fb9, fb6, ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ xd(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ru2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        el8 el8Var = (el8) obj;
        switch (b) {
            case 6:
                el8Var.e0(i);
                break;
            case 7:
                el8Var.K(i);
                break;
            case 8:
                el8Var.n0(i);
                break;
            default:
                el8Var.I0(i);
                break;
        }
    }

    @Override // lu7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return ue6.M0(2131748274, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return ue6.D0().x0().format(epochMilli);
                }
                return ue6.D0().z0().format(epochMilli) + ", " + ue6.D0().v0().format(epochMilli);
        }
    }

    @Override // fb6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        rk8 rk8Var = (rk8) obj;
        switch (b) {
            case 3:
                rk8Var.g(i);
                break;
            default:
                rk8Var.f(i);
                break;
        }
    }

    @Override // fb9
    public final int run() {
        return this.b;
    }
}
