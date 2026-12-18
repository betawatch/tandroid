// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class x3a implements Runnable {
    public final /* synthetic */ ulc[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ yvc d;
    public final /* synthetic */ z40 e;
    public final /* synthetic */ Handler f;

    public x3a(ulc[] ulcVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, yvc yvcVar, z40 z40Var, Handler handler) {
        this.a = ulcVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = yvcVar;
        this.e = z40Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ulc[] ulcVarArr = this.a;
        if (ulcVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    ulcVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                ulc ulcVar = ulcVarArr[0];
                ulcVar.getClass();
                if (Looper.myLooper() != ulcVar.k) {
                    wzb.b("Transformer is accessed on the wrong thread.");
                    return;
                }
                sf3 sf3Var = ulcVar.o;
                if ((sf3Var != null ? sf3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
