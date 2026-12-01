// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class xl0 implements yl0, fb6, a17, ru2, NativeLifecycleLock.NativePointerCallable {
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
                ((el8) obj).J(this.b, this.c);
                break;
            default:
                ((el8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // a17
    public final void b(zz6 zz6Var, int i) {
        zz6Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((rk8) obj).M(this.b, this.c);
                break;
            default:
                ((rk8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // yl0
    public final int m(atb atbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
