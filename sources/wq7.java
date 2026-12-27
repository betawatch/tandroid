// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class wq7 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ ms7 a;
    public final /* synthetic */ gvd b;
    public final /* synthetic */ hvd c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;
    public final /* synthetic */ int w;
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;

    public /* synthetic */ wq7(ms7 ms7Var, gvd gvdVar, hvd hvdVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = ms7Var;
        this.b = gvdVar;
        this.c = hvdVar;
        this.d = j;
        this.e = j2;
        this.f = i;
        this.h = i2;
        this.n = i3;
        this.r = i4;
        this.s = i5;
        this.w = i6;
        this.x = i7;
        this.y = j3;
        this.H = i8;
        this.I = z;
        this.J = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ms7 ms7Var = this.a;
        gvd gvdVar = this.b;
        hvd hvdVar = this.c;
        long j = this.d;
        long j2 = this.e;
        int i = this.f;
        int i2 = this.h;
        int i3 = this.n;
        int i4 = this.r;
        int i5 = this.s;
        int i6 = this.w;
        int i7 = this.x;
        long j3 = this.y;
        int i8 = this.H;
        boolean z = this.I;
        boolean z2 = this.J;
        hvd.a(gvdVar);
        gvd d = hvd.d(hvdVar, "MessagesStorage.getMessages");
        or7 g0 = ms7Var.g0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, hvdVar);
        hvd.a(d);
        Utilities.d.b(new qq7(hvd.d(hvdVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), g0, (byte) 6));
    }
}
