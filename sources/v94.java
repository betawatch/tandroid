// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class v94 implements we6, f05, nv2, NativeLifecycleLock.NativePointerCallable, tx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ v94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // tx4
    public final n41 a(u41 u41Var) {
        return u41Var.k(this.b);
    }

    @Override // nv2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ap8 ap8Var = (ap8) obj;
        switch (b) {
            case 3:
                ap8Var.V(z);
                break;
            case 4:
                ap8Var.o0(z);
                break;
            default:
                ap8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // we6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        no8 no8Var = (no8) obj;
        switch (b) {
            case 0:
                no8Var.v(z);
                break;
            default:
                no8Var.h(z);
                break;
        }
    }

    @Override // f05
    public final Object k(Object obj) {
        Bundle m = du2.m("afterSignup", this.b);
        dq6 dq6Var = new dq6();
        dq6Var.B0(m);
        return dq6Var;
    }
}
