// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm0 implements wm0, se6, d47, ew2, NativeLifecycleLock.NativePointerCallable {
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
                ((jp8) obj).J(this.b, this.c);
                break;
            default:
                ((jp8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // d47
    public final void d(a37 a37Var, int i) {
        a37Var.c(i, this.b, this.c);
    }

    @Override // se6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((wo8) obj).M(this.b, this.c);
                break;
            default:
                ((wo8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // wm0
    public final int m(ayb aybVar, boolean z) {
        return z ? this.b : this.c;
    }
}
