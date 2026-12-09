// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ kw1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ w0b(h3b h3bVar, kw1 kw1Var, long j, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = kw1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        kw1 kw1Var = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                e41 I = m41.b0(kw1Var).I(R.raw.forward, kh6.M0(2131749837, null), bm.V2(kh6.a0(null, null, 2131749838, h3bVar.n1(), gi3.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                e41 I2 = m41.b0(kw1Var).I(R.raw.forward, kh6.M0(2131749837, null), bm.V2(kh6.a0(null, null, 2131749838, h3bVar.n1(), gi3.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}
