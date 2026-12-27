// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class wn7 implements fs7 {
    public final /* synthetic */ wp7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TLRPC.InputPeer e;
    public final /* synthetic */ long f;

    public /* synthetic */ wn7(wp7 wp7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = wp7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override // fs7
    public final void a(int i) {
        wp7 wp7Var = this.a;
        long e = wp7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            wp7Var.J1().b();
        }
        wp7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        wp7Var.H(1);
    }
}
