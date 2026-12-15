// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm0 implements wm0, pe6, z37, ew2, NativeLifecycleLock.NativePointerCallable {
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
                ((fp8) obj).J(this.b, this.c);
                break;
            default:
                ((fp8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // z37
    public final void d(w27 w27Var, int i) {
        w27Var.c(i, this.b, this.c);
    }

    @Override // pe6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((so8) obj).M(this.b, this.c);
                break;
            default:
                ((so8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // wm0
    public final int m(rxb rxbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
