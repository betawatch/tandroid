// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vs1 implements a38 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n27 b;
    public final /* synthetic */ rx1 c;
    public final /* synthetic */ rx1 d;

    public vs1(rx1 rx1Var, int i, n27 n27Var, rx1 rx1Var2) {
        this.d = rx1Var;
        this.a = i;
        this.b = n27Var;
        this.c = rx1Var2;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = e38.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            an.i3(new us1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            e38.f(i3).n(this, i4);
        }
    }
}
