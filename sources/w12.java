// default package

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w12 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s12 s12Var = ((l) obj).n1.R3;
                Objects.requireNonNull(s12Var);
                an.h3(new sq1(s12Var, (byte) 19));
                break;
            case 1:
                m05 m05Var = (m05) obj;
                if (m05Var.J.get()) {
                    long j2 = m05Var.b;
                    if (j2 == 0) {
                        m05Var.b = j;
                    } else {
                        long j3 = j - j2;
                        int i = m05Var.a;
                        if (j3 >= 1000000000) {
                            m05Var.c = i;
                            m05Var.f = m05Var.e.getAndSet(0);
                            m05Var.a = 0;
                            m05Var.b = j;
                        } else {
                            m05Var.a = i + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(m05Var.d);
                    break;
                }
                break;
            case 2:
                ox6 ox6Var = (ox6) obj;
                ox6Var.j = false;
                ox6Var.e();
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
