// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements js7, f99, z96, tu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ye(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // tu2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        zi8 zi8Var = (zi8) obj;
        switch (b) {
            case 6:
                zi8Var.e0(i);
                break;
            case 7:
                zi8Var.K(i);
                break;
            case 8:
                zi8Var.n0(i);
                break;
            default:
                zi8Var.I0(i);
                break;
        }
    }

    @Override // js7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return nd6.M0(2131748253, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return nd6.D0().x0().format(epochMilli);
                }
                return nd6.D0().z0().format(epochMilli) + ", " + nd6.D0().v0().format(epochMilli);
        }
    }

    @Override // z96
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        mi8 mi8Var = (mi8) obj;
        switch (b) {
            case 3:
                mi8Var.g(i);
                break;
            default:
                mi8Var.d(i);
                break;
        }
    }

    @Override // f99
    public final int run() {
        return this.b;
    }
}
