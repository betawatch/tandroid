// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yd4 implements Runnable {
    public final /* synthetic */ le4 a;
    public final /* synthetic */ wd4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ tq5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ xd4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ yd4(le4 le4Var, wd4[] wd4VarArr, TLRPC.Document document, tq5 tq5Var, Object obj, int i, xd4 xd4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = le4Var;
        this.b = wd4VarArr;
        this.c = document;
        this.d = tq5Var;
        this.e = obj;
        this.f = i;
        this.h = xd4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        tq5 tq5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || tq5Var == null) ? null : tq5Var.f;
        if (document == null && tq5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, tq5Var, this.e, str, (document != null || tq5Var == null) ? 0L : tq5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
