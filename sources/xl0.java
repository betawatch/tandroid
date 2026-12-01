// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xl0 implements yl0, fb6, b17, ru2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ xl0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ru2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((cl8) obj).J(this.b, this.c);
                break;
            default:
                ((cl8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // b17
    public final void e(a07 a07Var, int i) {
        a07Var.c(i, this.b, this.c);
    }

    @Override // fb6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((pk8) obj).M(this.b, this.c);
                break;
            default:
                ((pk8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // yl0
    public final int l(ysb ysbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
