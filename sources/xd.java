// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd implements ku7, eb9, fb6, ru2 {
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
        cl8 cl8Var = (cl8) obj;
        switch (b) {
            case 6:
                cl8Var.e0(i);
                break;
            case 7:
                cl8Var.K(i);
                break;
            case 8:
                cl8Var.n0(i);
                break;
            default:
                cl8Var.I0(i);
                break;
        }
    }

    @Override // ku7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return ve6.M0(2131748277, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return ve6.D0().x0().format(epochMilli);
                }
                return ve6.D0().z0().format(epochMilli) + ", " + ve6.D0().v0().format(epochMilli);
        }
    }

    @Override // fb6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        pk8 pk8Var = (pk8) obj;
        switch (b) {
            case 3:
                pk8Var.g(i);
                break;
            default:
                pk8Var.f(i);
                break;
        }
    }

    @Override // eb9
    public final int run() {
        return this.b;
    }
}
