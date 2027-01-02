// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zf implements ct7, dn0, l79, j96, ct2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ zf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ct2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        ej8 ej8Var = (ej8) obj;
        switch (b) {
            case 7:
                ej8Var.e0(i);
                break;
            case 8:
                ej8Var.K(i);
                break;
            case 9:
                ej8Var.n0(i);
                break;
            default:
                ej8Var.I0(i);
                break;
        }
    }

    @Override // ct7
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return md6.M0(2131748137, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return md6.D0().x0().format(epochMilli);
                }
                return md6.D0().z0().format(epochMilli) + ", " + md6.D0().v0().format(epochMilli);
        }
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        return n3h.n(a3i.e(262144) ? 0.85f : 0.8f, eve.u0(this.b, aveVar), eve.u0(eve.X5, aveVar));
    }

    @Override // j96
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        ri8 ri8Var = (ri8) obj;
        switch (b) {
            case 4:
                ri8Var.g(i);
                break;
            default:
                ri8Var.d(i);
                break;
        }
    }

    @Override // l79
    public final int run() {
        return this.b;
    }
}
