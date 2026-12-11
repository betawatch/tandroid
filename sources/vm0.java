// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vm0 implements wm0, td6, d37, sv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ vm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // sv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((fo8) obj).J(this.b, this.c);
                break;
            default:
                ((fo8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // d37
    public final void e(c27 c27Var, int i) {
        c27Var.c(i, this.b, this.c);
    }

    @Override // td6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((sn8) obj).M(this.b, this.c);
                break;
            default:
                ((sn8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
