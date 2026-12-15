// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm0 implements wm0, re6, c47, ew2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ vm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ew2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((ip8) obj).J(this.b, this.c);
                break;
            default:
                ((ip8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // c47
    public final void d(z27 z27Var, int i) {
        z27Var.c(i, this.b, this.c);
    }

    @Override // re6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((vo8) obj).M(this.b, this.c);
                break;
            default:
                ((vo8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // wm0
    public final int m(yxb yxbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
