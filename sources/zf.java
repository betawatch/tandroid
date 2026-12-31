// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements rv7, gn0, cb9, mb6, zt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ zf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // zt2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        yl8 yl8Var = (yl8) obj;
        switch (b) {
            case 7:
                yl8Var.e0(i);
                break;
            case 8:
                yl8Var.K(i);
                break;
            case 9:
                yl8Var.n0(i);
                break;
            default:
                yl8Var.I0(i);
                break;
        }
    }

    @Override // rv7
    public final String b(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return rf6.M0(2131748137, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return rf6.D0().x0().format(epochMilli);
                }
                return rf6.D0().z0().format(epochMilli) + ", " + rf6.D0().v0().format(epochMilli);
        }
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        return u3h.n(a3i.e(262144) ? 0.85f : 0.8f, ave.u0(this.b, wueVar), ave.u0(ave.X5, wueVar));
    }

    @Override // mb6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        ll8 ll8Var = (ll8) obj;
        switch (b) {
            case 4:
                ll8Var.g(i);
                break;
            default:
                ll8Var.d(i);
                break;
        }
    }

    @Override // cb9
    public final int run() {
        return this.b;
    }
}
