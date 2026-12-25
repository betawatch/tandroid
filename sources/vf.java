// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements p58, lo0, fn9, fl6, ly2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ vf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ly2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        pw8 pw8Var = (pw8) obj;
        switch (b) {
            case 7:
                pw8Var.e0(i);
                break;
            case 8:
                pw8Var.K(i);
                break;
            case 9:
                pw8Var.n0(i);
                break;
            default:
                pw8Var.I0(i);
                break;
        }
    }

    @Override // p58
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return uo6.M0(2131748170, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return uo6.D0().x0().format(epochMilli);
                }
                return uo6.D0().z0().format(epochMilli) + ", " + uo6.D0().v0().format(epochMilli);
        }
    }

    @Override // fl6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 4:
                cw8Var.g(i);
                break;
            default:
                cw8Var.h(i);
                break;
        }
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        return che.n(ml6.e(262144) ? 0.85f : 0.8f, d7c.u0(this.b, z6cVar), d7c.u0(d7c.X5, z6cVar));
    }

    @Override // fn9
    public final int run() {
        return this.b;
    }
}
