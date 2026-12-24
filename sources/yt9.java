// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yt9 implements f38 {
    public final /* synthetic */ j38 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kyc d;

    public yt9(j38 j38Var, int i, boolean z, kyc kycVar) {
        this.a = j38Var;
        this.b = i;
        this.c = z;
        this.d = kycVar;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, j38.L3);
        zu9 l0 = zu9.l0(this.b, this.c);
        if (l0 != null) {
            this.d.a(l0);
        }
    }
}
