// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zy1 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zy1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vy1 vy1Var = ((l) obj).n1.R3;
                Objects.requireNonNull(vy1Var);
                pm.h3(new ro1(vy1Var, (byte) 19));
                break;
            case 1:
                yt4 yt4Var = (yt4) obj;
                if (yt4Var.J.get()) {
                    long j2 = yt4Var.b;
                    if (j2 == 0) {
                        yt4Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = yt4Var.a;
                        if (j3 >= 1000000000) {
                            yt4Var.c = i;
                            yt4Var.f = yt4Var.e.getAndSet(0);
                            yt4Var.a = 0;
                            yt4Var.b = j;
                        } else {
                            yt4Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(yt4Var.d);
                    break;
                }
                break;
            case 2:
                lo6 lo6Var = (lo6) obj;
                lo6Var.j = false;
                lo6Var.e();
                break;
            case 3:
                ((Runnable) obj).run();
                break;
            case 4:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                break;
            default:
                z zVar = (z) obj;
                zVar.J = false;
                long j4 = zVar.v;
                if (!zVar.A && j4 != 0 && zVar.o.compareAndSet(false, true)) {
                    boolean z = zVar.L && (zVar.r.getAndSet(false) || zVar.q.get());
                    boolean z2 = zVar.L && zVar.p.getAndSet(false);
                    if (z2) {
                        zVar.c0 = j;
                    }
                    zVar.Z = SystemClock.uptimeMillis();
                    if (!zVar.a0) {
                        zVar.a0 = true;
                        zVar.a.postDelayed(zVar.b0, 5000L);
                    }
                    zVar.c.j(j4, (j - zVar.m) / 1000000.0f, z2, z, zVar.n.getAndSet(false));
                    break;
                }
                break;
        }
    }
}
