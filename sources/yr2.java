// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class yr2 implements phe, fv2, ve, NativeLifecycleLock.NativeDisposer, b7e, k95, bl6 {
    public final /* synthetic */ byte a;

    @Override // b7e
    public final Object apply(Object obj) {
        md3.b.getClass();
        return u43.a.m((s43) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // k95, dke
    public final void c(ake akeVar) {
        rmf.e("DebugViewShaderProgram", "Exception caught by errorListener.", akeVar);
    }

    @Override // fv2
    public final List d(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // bl6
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

    public /* synthetic */ yr2(byte b) {
        this.a = b;
    }

    public /* synthetic */ yr2(nl nlVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
