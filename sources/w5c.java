// default package

import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class w5c implements b06, NativeLifecycleLock.NativeDisposer, we, k9c, l9c, gc6, Vector.TLDeserializer, pqc, mv2, l45, um0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w5c(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void e() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void i(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void k(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void m(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void o() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // um0
    public final Object a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        Bitmap E = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
        E.setHasAlpha(false);
        return E;
    }

    @Override // l9c
    public final void d(int i, View view) {
        inc incVar = (inc) view;
        ShapeDrawable shapeDrawable = incVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            incVar.m0.invalidateSelf();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 11:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 4:
                TimestampAligner.lambda$dispose$1(j);
                break;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                break;
        }
    }

    @Override // k9c
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((inc) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // gc6
    public final void j(Exception exc) {
        tk4.g(exc, true);
    }

    @Override // l45
    public final Object l(Object obj) {
        int i = evc.W1;
        return 0;
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.n0 instanceof cf4) || (imageReceiver.W instanceof cf4) || (imageReceiver.e0 instanceof cf4) || (imageReceiver.q0 instanceof cf4)) {
            imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        lqc lambda$getComponents$0;
        lqc lambda$getComponents$1;
        lqc lambda$getComponents$2;
        switch (this.a) {
            case 13:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(rq2Var);
                return lambda$getComponents$0;
            case 14:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(rq2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(rq2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 5:
                efVar.dismiss();
                break;
            case 6:
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    @Override // pqc
    public final void c(Exception exc) {
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
