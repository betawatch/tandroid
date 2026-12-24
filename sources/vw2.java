// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class vw2 implements vd, NativeLifecycleLock.NativeDisposer, xfc, gf6 {
    public final /* synthetic */ byte a;

    @Override // xfc
    public final Object apply(Object obj) {
        fb3.b.getClass();
        return s23.a.t((q23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // gf6
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        switch (this.a) {
            case 17:
                pkVar.getClass();
                break;
            case 18:
                pkVar.getClass();
                break;
            case 19:
                pkVar.getClass();
                break;
            case 20:
                pkVar.getClass();
                break;
            case 21:
                pkVar.getClass();
                break;
            case 22:
                pkVar.getClass();
                break;
            case 23:
                pkVar.getClass();
                break;
            case 24:
                pkVar.getClass();
                break;
            case 25:
                pkVar.getClass();
                break;
            case 26:
                pkVar.getClass();
                break;
            case 27:
                pkVar.getClass();
                break;
            case 28:
                pkVar.getClass();
                break;
            default:
                pkVar.getClass();
                break;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        deVar.dismiss();
    }

    public /* synthetic */ vw2(byte b) {
        this.a = b;
    }

    public /* synthetic */ vw2(ok okVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
