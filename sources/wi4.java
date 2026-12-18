// default package

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wi4 implements Runnable {
    public final /* synthetic */ kj4 a;
    public final /* synthetic */ ui4[] b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ qy5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ int f;
    public final /* synthetic */ vi4 h;
    public final /* synthetic */ long n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ CountDownLatch w;

    public /* synthetic */ wi4(kj4 kj4Var, ui4[] ui4VarArr, TLRPC.Document document, qy5 qy5Var, Object obj, int i, vi4 vi4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = kj4Var;
        this.b = ui4VarArr;
        this.c = document;
        this.d = qy5Var;
        this.e = obj;
        this.f = i;
        this.h = vi4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document = this.c;
        qy5 qy5Var = this.d;
        String str = null;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = (document != null || qy5Var == null) ? null : qy5Var.f;
        if (document == null && qy5Var != null) {
            str = "mp4";
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, qy5Var, this.e, str, (document != null || qy5Var == null) ? 0L : qy5Var.r, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
