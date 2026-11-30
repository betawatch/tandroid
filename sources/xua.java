// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ cv1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ xua(kxa kxaVar, cv1 cv1Var, long j, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = cv1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        cv1 cv1Var = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                w21 I = e31.b0(cv1Var).I(R.raw.forward, sc6.M0(2131749835, null), gl.T2(sc6.a0(null, null, 2131749836, kxaVar.t1(), fg3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                w21 I2 = e31.b0(cv1Var).I(R.raw.forward, sc6.M0(2131749835, null), gl.T2(sc6.a0(null, null, 2131749836, kxaVar.t1(), fg3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}
