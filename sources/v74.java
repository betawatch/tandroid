// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class v74 implements mb6, qx4, zt2, NativeLifecycleLock.NativePointerCallable, ev4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ v74(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // ev4
    public final c41 a(j41 j41Var) {
        return j41Var.k(this.b);
    }

    @Override // zt2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        yl8 yl8Var = (yl8) obj;
        switch (b) {
            case 3:
                yl8Var.V(z);
                break;
            case 4:
                yl8Var.o0(z);
                break;
            default:
                yl8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ll8 ll8Var = (ll8) obj;
        switch (b) {
            case 0:
                ll8Var.v(z);
                break;
            default:
                ll8Var.h(z);
                break;
        }
    }

    @Override // qx4
    public final Object k(Object obj) {
        Bundle m = os2.m("afterSignup", this.b);
        hn6 hn6Var = new hn6();
        hn6Var.A0(m);
        return hn6Var;
    }
}
