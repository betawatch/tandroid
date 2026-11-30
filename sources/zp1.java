// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ q69 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ e79 n;

    public /* synthetic */ zp1(aq1 aq1Var, int i, boolean z, q69 q69Var, float f, float f2, e79 e79Var, byte b) {
        this.a = b;
        this.b = aq1Var;
        this.c = i;
        this.d = z;
        this.e = q69Var;
        this.f = f;
        this.h = f2;
        this.n = e79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                gl.e3(new zp1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                cv1 cv1Var = this.b.s;
                jf0 K6 = cv1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) cv1Var).currentAccount;
                    a79.d(cv1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    a79.f();
                    break;
                }
                break;
        }
    }
}
