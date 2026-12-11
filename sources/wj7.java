// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class wj7 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ zk7 a;
    public final /* synthetic */ y0c b;
    public final /* synthetic */ z0c c;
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

    public /* synthetic */ wj7(zk7 zk7Var, y0c y0cVar, z0c z0cVar, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, int i8, boolean z, boolean z2) {
        this.a = zk7Var;
        this.b = y0cVar;
        this.c = z0cVar;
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
        this.E = i8;
        this.F = z;
        this.G = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zk7 zk7Var = this.a;
        y0c y0cVar = this.b;
        z0c z0cVar = this.c;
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
        int i8 = this.E;
        boolean z = this.F;
        boolean z2 = this.G;
        z0c.a(y0cVar);
        y0c d = z0c.d(z0cVar, "MessagesStorage.getMessages");
        ck7 f0 = zk7Var.f0(j, j2, i, i2, i3, i4, i5, i6, i7, j3, i8, z, z2, z0cVar);
        z0c.a(d);
        Utilities.d.b(new zd7(z0c.d(z0cVar, "MessagesStorage.getMessages: stageQueue.postRunnable"), f0, (byte) 26));
    }
}
