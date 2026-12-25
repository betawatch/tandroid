// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class yj4 implements Runnable {
    public final /* synthetic */ mk4 a;
    public final /* synthetic */ wj4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ tz5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ xj4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ yj4(mk4 mk4Var, wj4[] wj4VarArr, TLRPC.Document document, tz5 tz5Var, Object obj, int i, xj4 xj4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = mk4Var;
        this.b = wj4VarArr;
        this.c = document;
        this.d = tz5Var;
        this.e = obj;
        this.f = i;
        this.h = xj4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        tz5 tz5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || tz5Var == null) ? null : tz5Var.f;
        if (document == null && tz5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, tz5Var, this.e, str, (document != null || tz5Var == null) ? 0L : tz5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
