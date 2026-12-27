// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class xr2 implements dge, ev2, ve, NativeLifecycleLock.NativeDisposer, p5e, j95, zk6 {
    public final /* synthetic */ byte a;

    @Override // p5e
    public final Object apply(Object obj) {
        ld3.b.getClass();
        return t43.a.m((r43) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // j95, oie
    public final void c(lie lieVar) {
        flf.e("DebugViewShaderProgram", "Exception caught by errorListener.", lieVar);
    }

    @Override // ev2
    public final List d(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // zk6
    public final void invoke(Object obj) {
        ol olVar = (ol) obj;
        switch (this.a) {
            case 21:
                olVar.getClass();
                break;
            case 22:
                olVar.getClass();
                break;
            case 23:
                olVar.getClass();
                break;
            case 24:
                olVar.getClass();
                break;
            case 25:
                olVar.getClass();
                break;
            case 26:
                olVar.getClass();
                break;
            case 27:
                olVar.getClass();
                break;
            case 28:
                olVar.getClass();
                break;
            default:
                olVar.getClass();
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        dfVar.dismiss();
    }

    public /* synthetic */ xr2(byte b) {
        this.a = b;
    }

    public /* synthetic */ xr2(nl nlVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
