// default package

import j$.time.LocalDate;
import j$.time.ZoneOffset;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf implements yz7, mn0, ng9, af6, ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ xf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        sq8 sq8Var = (sq8) obj;
        switch (b) {
            case 7:
                sq8Var.e0(i);
                break;
            case 8:
                sq8Var.K(i);
                break;
            case 9:
                sq8Var.n0(i);
                break;
            default:
                sq8Var.I0(i);
                break;
        }
    }

    @Override // yz7
    public final String b(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return i == i2 ? "—" : String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return fj6.M0(2131748137, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year != i2) {
                    return fj6.D0().x0().format(epochMilli);
                }
                return fj6.D0().z0().format(epochMilli) + ", " + fj6.D0().v0().format(epochMilli);
        }
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        return awg.n(tuh.e(262144) ? 0.85f : 0.8f, yle.u0(this.b, uleVar), yle.u0(yle.X5, uleVar));
    }

    @Override // af6
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        fq8 fq8Var = (fq8) obj;
        switch (b) {
            case 4:
                fq8Var.g(i);
                break;
            default:
                fq8Var.c(i);
                break;
        }
    }

    @Override // ng9
    public final int run() {
        return this.b;
    }
}
