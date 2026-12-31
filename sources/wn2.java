// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wn2 implements xjf, br2, te, NativeLifecycleLock.NativeDisposer, q9f, p25, mb6 {
    public final /* synthetic */ byte a;

    @Override // br2
    public final List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // q9f
    public final Object apply(Object obj) {
        c93.b.getClass();
        return l03.a.m((j03) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // p25
    public final void d(kmf kmfVar) {
        log.e("DebugViewShaderProgram", "Exception caught by errorListener.", kmfVar);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        dl dlVar = (dl) obj;
        switch (this.a) {
            case 21:
                dlVar.getClass();
                break;
            case 22:
                dlVar.getClass();
                break;
            case 23:
                dlVar.getClass();
                break;
            case 24:
                dlVar.getClass();
                break;
            case 25:
                dlVar.getClass();
                break;
            case 26:
                dlVar.getClass();
                break;
            case 27:
                dlVar.getClass();
                break;
            case 28:
                dlVar.getClass();
                break;
            default:
                dlVar.getClass();
                break;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        bfVar.dismiss();
    }

    public /* synthetic */ wn2(byte b) {
        this.a = b;
    }

    public /* synthetic */ wn2(cl clVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
