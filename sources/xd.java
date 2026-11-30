// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd implements yr7, w89, e96, xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ xd(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        qi8 qi8Var = (qi8) obj;
        switch (b) {
            case 6:
                qi8Var.e0(i);
                break;
            case 7:
                qi8Var.K(i);
                break;
            case 8:
                qi8Var.n0(i);
                break;
            default:
                qi8Var.I0(i);
                break;
        }
    }

    @Override // yr7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return sc6.M0(2131748277, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return sc6.D0().x0().format(epochMilli);
                }
                return sc6.D0().z0().format(epochMilli) + ", " + sc6.D0().v0().format(epochMilli);
        }
    }

    @Override // e96
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        di8 di8Var = (di8) obj;
        switch (b) {
            case 3:
                di8Var.g(i);
                break;
            default:
                di8Var.d(i);
                break;
        }
    }

    @Override // w89
    public final int run() {
        return this.b;
    }
}
