// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm0 implements wm0, ue6, f47, ew2, NativeLifecycleLock.NativePointerCallable {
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
                ((lp8) obj).J(this.b, this.c);
                break;
            default:
                ((lp8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // f47
    public final void d(c37 c37Var, int i) {
        c37Var.c(i, this.b, this.c);
    }

    @Override // ue6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((yo8) obj).M(this.b, this.c);
                break;
            default:
                ((yo8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // wm0
    public final int m(cyb cybVar, boolean z) {
        return z ? this.b : this.c;
    }
}
