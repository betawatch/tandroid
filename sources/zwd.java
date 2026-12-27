// default package

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zwd implements NativeLifecycleLock.NativeDisposer, ve, nsd, osd, yb6, Vector.TLDeserializer, t9e, ev2, g45, s2f {
    public final /* synthetic */ byte a;

    public /* synthetic */ zwd(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void f() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void j(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // s2f
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // osd
    public final void d(int i, View view) {
        m6e m6eVar = (m6e) view;
        ShapeDrawable shapeDrawable = m6eVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            m6eVar.m0.invalidateSelf();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 7:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 0:
                TimestampAligner.lambda$dispose$1(j);
                break;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                break;
        }
    }

    @Override // nsd
    public final int e(View view) {
        ShapeDrawable shapeDrawable = ((m6e) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // g45
    public final Object k(Object obj) {
        int i = iee.W1;
        return 0;
    }

    @Override // yb6
    public final void n(Exception exc) {
        mk4.g(exc, true);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 1:
                dfVar.dismiss();
                break;
            case 2:
                dfVar.dismiss();
                break;
            case 24:
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                break;
        }
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        p9e lambda$getComponents$0;
        p9e lambda$getComponents$1;
        p9e lambda$getComponents$2;
        switch (this.a) {
            case 9:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(jq2Var);
                return lambda$getComponents$0;
            case 10:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(jq2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(jq2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // t9e
    public final void c(Exception exc) {
    }
}
