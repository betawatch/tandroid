// default package

import android.graphics.Bitmap;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class wtb implements NativeLifecycleLock.NativeDisposer, ed, krb, lrb, f06, Vector.TLDeserializer, z7c, cr2, yj0, hyc {
    public final /* synthetic */ byte a;

    public /* synthetic */ wtb(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void g() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void j(String str, Throwable th) {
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

    @Override // yj0
    public final Object a(Bitmap bitmap) {
        int i = 0;
        switch (this.a) {
            case 25:
                if (bitmap == null || bitmap.isRecycled()) {
                    return null;
                }
                Bitmap E = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                E.setHasAlpha(false);
                return E;
            case 26:
                if (bitmap != null && !bitmap.isRecycled()) {
                    int height = bitmap.getHeight();
                    i = Utilities.averageBitmapColor(bitmap, 0, (height * 9) / 10, bitmap.getWidth(), height);
                    break;
                }
                break;
            default:
                if (bitmap != null && !bitmap.isRecycled()) {
                    i = Utilities.averageBitmapColor(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 10);
                    break;
                }
                break;
        }
        return Integer.valueOf(i);
    }

    @Override // hyc
    public final InputStream b() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        v7c lambda$getComponents$0;
        v7c lambda$getComponents$1;
        v7c lambda$getComponents$2;
        switch (this.a) {
            case 11:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(jm2Var);
                return lambda$getComponents$0;
            case 12:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(jm2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(jm2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // lrb
    public final void d(int i, View view) {
        c5c c5cVar = (c5c) view;
        ShapeDrawable shapeDrawable = c5cVar.f0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            c5cVar.f0.invalidateSelf();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 9:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            default:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 2:
                TimestampAligner.lambda$dispose$1(j);
                break;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                break;
        }
    }

    @Override // krb
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((c5c) view).f0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // f06
    public final void l(Exception exc) {
        yc4.g(exc, true);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 3:
                hdVar.dismiss();
                break;
            case 4:
                hdVar.dismiss();
                break;
            case 24:
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }

    @Override // z7c
    public final void e(Exception exc) {
    }
}
