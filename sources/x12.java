// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x12 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t12 t12Var = ((l) obj).n1.R3;
                Objects.requireNonNull(t12Var);
                an.h3(new tq1(t12Var, (byte) 19));
                break;
            case 1:
                n05 n05Var = (n05) obj;
                if (n05Var.J.get()) {
                    long j2 = n05Var.b;
                    if (j2 == 0) {
                        n05Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = n05Var.a;
                        if (j3 >= 1000000000) {
                            n05Var.c = i;
                            n05Var.f = n05Var.e.getAndSet(0);
                            n05Var.a = 0;
                            n05Var.b = j;
                        } else {
                            n05Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(n05Var.d);
                    break;
                }
                break;
            case 2:
                vx6 vx6Var = (vx6) obj;
                vx6Var.j = false;
                vx6Var.e();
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
