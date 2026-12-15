// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ z1b(p4b p4bVar, gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = gw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        gw1 gw1Var = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(gw1Var).I(R.raw.forward, fi6.M0(2131749834, null), bm.V2(fi6.a0(null, null, 2131749835, p4bVar.o1(), ri3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                e41 I2 = m41.b0(gw1Var).I(R.raw.forward, fi6.M0(2131749834, null), bm.V2(fi6.a0(null, null, 2131749835, p4bVar.o1(), ri3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}
