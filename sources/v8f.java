// default package

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class v8f implements yve, zve, r26, Vector.TLDeserializer, pcf, ar2, NativeLifecycleLock.NativeDisposer, qx4, te, r4g {
    public final /* synthetic */ byte a;

    public /* synthetic */ v8f(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void e() {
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

    public static /* synthetic */ void l(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // r4g
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // zve
    public final void b(int i, View view) {
        b9f b9fVar = (b9f) view;
        ShapeDrawable shapeDrawable = b9fVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            b9fVar.m0.invalidateSelf();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 7:
                return toc.a(inputSerializedData, i, z);
            case 18:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override // yve
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((b9f) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // qx4
    public final Object k(Object obj) {
        int i = ugf.W1;
        return 0;
    }

    @Override // r26
    public final void m(Exception exc) {
        qe4.g(exc, true);
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        lcf lambda$getComponents$0;
        lcf lambda$getComponents$1;
        lcf lambda$getComponents$2;
        switch (this.a) {
            case 9:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(hm2Var);
                return lambda$getComponents$0;
            case 10:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(hm2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(hm2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 24:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // pcf
    public final void c(Exception exc) {
    }
}
