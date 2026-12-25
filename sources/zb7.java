// default package

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zb7 implements kc7, ly2, ic7, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ zb7(String str, int i, int i2, f67 f67Var) {
        this.a = (byte) 4;
    }

    @Override // ic7
    public final void a(pw8 pw8Var, s97 s97Var, List list) {
        switch (this.a) {
            case 2:
                pw8Var.w0(list);
                break;
            default:
                pw8Var.w0(list);
                break;
        }
    }

    @Override // ly2
    public final void accept(Object obj) {
        pw8 pw8Var = (pw8) obj;
        switch (this.a) {
            case 1:
                pw8Var.I();
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                pw8Var.stop();
                break;
            case 5:
                pw8Var.a0();
                break;
            case 7:
                pw8Var.E();
                break;
            case 8:
                pw8Var.d();
                break;
            case 10:
                pw8Var.t();
                break;
            case 12:
                pw8Var.a();
                break;
            case 13:
                pw8Var.L0();
                break;
            case 14:
                pw8Var.S();
                break;
            case 16:
                pw8Var.K0();
                break;
            case 17:
                pw8Var.J0();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        MediaSource.State lambda$state$1;
        String lambda$getId$11;
        Boolean lambda$enabled$2;
        MediaStreamTrack.State lambda$state$4;
        String lambda$kind$1;
        String lambda$id$0;
        switch (this.a) {
            case 20:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 21:
                lambda$getId$11 = MediaStream.lambda$getId$11(j);
                return lambda$getId$11;
            case 22:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 23:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 24:
                lambda$kind$1 = MediaStreamTrack.lambda$kind$1(j);
                return lambda$kind$1;
            default:
                lambda$id$0 = MediaStreamTrack.lambda$id$0(j);
                return lambda$id$0;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // kc7
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        switch (this.a) {
            case 0:
                h5g h5gVar = ta7Var.e;
                ta7Var.q(s97Var);
                h5gVar.getClass();
                return vaf.c(new csa(-6));
            case 4:
                ta7Var.getClass();
                throw new ClassCastException();
            case 6:
                ta7Var.getClass();
                throw new ClassCastException();
            case 9:
                ta7Var.getClass();
                throw new ClassCastException();
            case 11:
                ta7Var.getClass();
                throw new ClassCastException();
            default:
                h5g h5gVar2 = ta7Var.e;
                ta7Var.q(s97Var);
                h5gVar2.getClass();
                return vaf.c(new csa(-6));
        }
    }

    public /* synthetic */ zb7(byte b, Object obj, String str) {
        this.a = b;
    }

    public /* synthetic */ zb7(Object obj, byte b) {
        this.a = b;
    }

    public /* synthetic */ zb7(byte b) {
        this.a = b;
    }
}
