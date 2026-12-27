// default package

import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y21 implements e21 {
    public final HandlerThread a;
    public final Handler b;
    public final b31 c;
    public final p21 d;
    public final NativeInstance e;
    public final x21 f;
    public final Object g = new Object();
    public boolean h;
    public final w21 i;

    public y21(int i, TLRPC.InputGroupCall inputGroupCall, int i2, NativeInstance nativeInstance, x21 x21Var) {
        this.e = nativeInstance;
        this.f = x21Var;
        HandlerThread handlerThread = new HandlerThread("BroadcastListener");
        this.a = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.b = handler;
        this.c = new b31(i, inputGroupCall, i2, false, new z60(handler, (byte) 0), null);
        this.d = new p21(this, true);
        this.i = new w21(nativeInstance);
    }

    @Override // e21
    public final void a(String str) {
        if (z31.a) {
            lk4.b("[BroadcastListener] ".concat(str));
        }
    }

    @Override // e21
    public final void c(l21 l21Var) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            int i = l21Var.d;
            if (i > 0 && !this.e.deliverListenerAudio(l21Var.a, l21Var.c, i)) {
                a("segment " + l21Var.a + " was not queued");
            }
            ArrayList arrayList = l21Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                o21 o21Var = (o21) obj;
                if (!this.i.a(l21Var.a, o21Var)) {
                    this.e.deliverListenerVideo(l21Var.a, o21Var.d, o21Var.e);
                }
            }
        }
    }

    @Override // e21
    public final void e(v11 v11Var) {
        this.c.b(v11Var);
    }

    @Override // e21
    public final void f() {
        boolean z;
        x21 x21Var = this.f;
        synchronized (this.g) {
            z = this.h;
        }
        if (z) {
            return;
        }
        x21Var.onRejoinRequested();
    }

    @Override // e21
    public final void g(long j, int i, long j2) {
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.e.playListenerAudio(j, j2 * 1000, i);
            this.i.d(j, i, j2);
        }
    }

    @Override // e21
    public final long h() {
        return System.nanoTime() / 1000000;
    }

    @Override // e21
    public final qi i(i21 i21Var, h21 h21Var) {
        return this.c.a(i21Var, new n(i21Var, h21Var, (byte) 28));
    }

    @Override // e21
    public final d21 j(Runnable runnable, long j) {
        y20 y20Var = new y20(this, runnable, (byte) 29);
        this.b.postDelayed(y20Var, Math.max(0L, j));
        return new n(this, y20Var, (byte) 27);
    }

    public final void k() {
        synchronized (this.g) {
            this.h = true;
        }
        w21 w21Var = this.i;
        w21Var.f = true;
        ArrayList arrayList = new ArrayList(w21Var.b.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w21Var.e((String) obj);
        }
        w21Var.e.clear();
        this.b.post(new lu0(this, (byte) 12));
    }

    @Override // e21
    public final void b(float f) {
    }

    @Override // e21
    public final void d(long j) {
    }
}
