// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yw2 implements vd, NativeLifecycleLock.NativeDisposer, edc, re6 {
    public final /* synthetic */ byte a;

    @Override // edc
    public final Object apply(Object obj) {
        kb3.b.getClass();
        return u23.a.u((s23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // re6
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
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }

    public /* synthetic */ yw2(byte b) {
        this.a = b;
    }

    public /* synthetic */ yw2(ok okVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
