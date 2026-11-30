// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v64 implements ha6, fw4, xt2, NativeLifecycleLock.NativePointerCallable, tt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ v64(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        yj8 yj8Var = (yj8) obj;
        switch (b) {
            case 3:
                yj8Var.V(z);
                break;
            case 4:
                yj8Var.o0(z);
                break;
            default:
                yj8Var.v(z);
                break;
        }
    }

    @Override // tt4
    public final w21 b(e31 e31Var) {
        return e31Var.k(this.b);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // ha6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        lj8 lj8Var = (lj8) obj;
        switch (b) {
            case 0:
                lj8Var.v(z);
                break;
            default:
                lj8Var.h(z);
                break;
        }
    }

    @Override // fw4
    public final Object k(Object obj) {
        Bundle l = ls2.l("afterSignup", this.b);
        ol6 ol6Var = new ol6();
        ol6Var.s0(l);
        return ol6Var;
    }
}
