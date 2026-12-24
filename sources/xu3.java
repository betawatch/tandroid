// default package

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.DtmfSender;
import org.webrtc.EglThread;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class xu3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, xw4, kz4, Vector.TLDeserializer, xfc, ct2, gf6, hf6, vd, Continuation, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ xu3(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void e(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 11:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                m96 m96Var = ExecutorsRegistrar.a;
                return ilc.a;
        }
    }

    @Override // xw4
    public final b41 a(j41 j41Var) {
        return j41Var.k(false);
    }

    @Override // xfc
    public final Object apply(Object obj) {
        yka ykaVar = (yka) obj;
        String t = zka.b.t(ykaVar);
        t.getClass();
        ykaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = t.getBytes(tl1.a);
        bytes.getClass();
        return bytes;
    }

    @Override // hf6
    public final void c(Object obj, go4 go4Var) {
        ((oq8) obj).d(new nq8(go4Var));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Integer lambda$interToneGap$4;
        lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
        return lambda$interToneGap$4;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageReplyHeader.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // gf6
    public final void invoke(Object obj) {
        oq8 oq8Var = (oq8) obj;
        switch (this.a) {
            case 16:
                oq8Var.F(new a94(2, new is2("Player release timed out."), 1003));
                break;
            default:
                oq8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // kz4
    public final Object k(Object obj) {
        int i = n54.T2;
        return 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // org.webrtc.EglThread.ReleaseMonitor
    public final boolean onRelease(EglThread eglThread) {
        boolean lambda$create$1;
        lambda$create$1 = EglThread.lambda$create$1(eglThread);
        return lambda$create$1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i;
        switch (this.a) {
            case 20:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        deVar.dismiss();
    }

    public /* synthetic */ xu3(Object obj, byte b) {
        this.a = b;
    }
}
