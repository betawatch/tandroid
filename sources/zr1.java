// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hk9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ vk9 n;

    public /* synthetic */ zr1(as1 as1Var, int i, boolean z, hk9 hk9Var, float f, float f2, vk9 vk9Var, byte b) {
        this.a = b;
        this.b = as1Var;
        this.c = i;
        this.d = z;
        this.e = hk9Var;
        this.f = f;
        this.h = f2;
        this.n = vk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                cm.g3(new zr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                break;
            default:
                zw1 zw1Var = this.b.s;
                ch0 R6 = zw1Var.R6(this.c, true);
                if (this.d) {
                    i = ((e) zw1Var).currentAccount;
                    rk9.d(zw1Var, this.e, R6, null, this.f, this.h, this.n, i, 1);
                    rk9.f();
                    break;
                }
                break;
        }
    }
}
