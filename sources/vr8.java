// default package

import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vr8 implements fe, tpa, OnCompleteListener, af3, qfc, fw4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, k94, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ vr8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new fr2(str + obj + obj2);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtpParameters lambda$getParameters$0;
        String lambda$id$1;
        String lambda$id$6;
        RtpParameters lambda$getParameters$5;
        switch (this.a) {
            case 26:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 27:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 28:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            default:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
        }
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // k94
    public final h94[] f(Uri uri, Map map) {
        return new h94[]{new qd3()};
    }

    @Override // af3
    public final void g(kz8 kz8Var) {
        kz8Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // fw4
    public final Object j(Object obj) {
        int i = gg9.f2;
        return 0;
    }

    @Override // tpa
    public final void l(int i) {
        rha.X0 = i;
        rha.x();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        rha.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (f21.a) {
            fd4.b("Failed to get regid");
        }
        rha.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.e7;
                ieVar.dismiss();
                break;
            case 1:
                ieVar.dismiss();
                break;
            case 2:
            default:
                ieVar.dismiss();
                break;
            case 3:
                ieVar.dismiss();
                break;
        }
    }

    public /* synthetic */ vr8(Object obj, byte b) {
        this.a = b;
    }

    @Override // tpa
    public final void n() {
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
