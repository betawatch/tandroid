// default package

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt3 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, EglThread.ReleaseMonitor, iv4, vx4, Vector.TLDeserializer, v8c, js2, yb6, zb6, md, Continuation {
    public final /* synthetic */ byte a;

    public /* synthetic */ xt3(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void e(String str) {
        throw new IOException(str);
    }

    public static /* synthetic */ void f(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void g(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 12:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                e66 e66Var = ExecutorsRegistrar.a;
                return lec.a;
        }
    }

    @Override // iv4
    public final t31 a(b41 b41Var) {
        return b41Var.k(false);
    }

    @Override // v8c
    public final Object apply(Object obj) {
        gfa gfaVar = (gfa) obj;
        String P = hfa.b.P(gfaVar);
        P.getClass();
        gfaVar.getClass();
        Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
        byte[] bytes = P.getBytes(ll1.a);
        bytes.getClass();
        return bytes;
    }

    @Override // zb6
    public final void b(Object obj, cn4 cn4Var) {
        ((gl8) obj).c(new fl8(cn4Var));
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

    @Override // yb6
    public final void invoke(Object obj) {
        gl8 gl8Var = (gl8) obj;
        switch (this.a) {
            case 17:
                gl8Var.F(new f84(2, new pr2("Player release timed out."), 1003));
                break;
            default:
                gl8Var.onRenderedFirstFrame();
                break;
        }
    }

    @Override // vx4
    public final Object j(Object obj) {
        int i = r44.U2;
        return 0;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        pdVar.dismiss();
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
            case 21:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    public /* synthetic */ xt3(Object obj, byte b) {
        this.a = b;
    }
}
