// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yg7 implements fl7 {
    public final /* synthetic */ xi7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ yg7(xi7 xi7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = xi7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // fl7
    public final void a(int i) {
        xi7 xi7Var = this.a;
        long e = xi7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            xi7Var.F1().b();
        }
        xi7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        xi7Var.H(1);
    }
}
