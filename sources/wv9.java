// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wv9 implements Runnable {
    public final /* synthetic */ eye[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ d8f d;
    public final /* synthetic */ i50 e;
    public final /* synthetic */ Handler f;

    public wv9(eye[] eyeVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, d8f d8fVar, i50 i50Var, Handler handler) {
        this.a = eyeVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = d8fVar;
        this.e = i50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eye[] eyeVarArr = this.a;
        if (eyeVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    eyeVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                eye eyeVar = eyeVarArr[0];
                eyeVar.getClass();
                if (Looper.myLooper() != eyeVar.k) {
                    vce.b("Transformer is accessed on the wrong thread.");
                    return;
                }
                rd3 rd3Var = eyeVar.o;
                if ((rd3Var != null ? rd3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
