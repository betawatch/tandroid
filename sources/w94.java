// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class w94 implements af6, g05, ov2, NativeLifecycleLock.NativePointerCallable, ux4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ w94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // ux4
    public final o41 a(v41 v41Var) {
        return v41Var.k(this.b);
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        sq8 sq8Var = (sq8) obj;
        switch (b) {
            case 3:
                sq8Var.V(z);
                break;
            case 4:
                sq8Var.o0(z);
                break;
            default:
                sq8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // af6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        fq8 fq8Var = (fq8) obj;
        switch (b) {
            case 0:
                fq8Var.v(z);
                break;
            default:
                fq8Var.h(z);
                break;
        }
    }

    @Override // g05
    public final Object k(Object obj) {
        Bundle m = eu2.m("afterSignup", this.b);
        yq6 yq6Var = new yq6();
        yq6Var.B0(m);
        return yq6Var;
    }
}
