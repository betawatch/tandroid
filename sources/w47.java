// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class w47 implements uv2, h57, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, kbc, hr5, CallAudioDevice.SamplesCallback, vm0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w47(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // hr5
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // uv2
    public final void accept(Object obj) {
        po8 po8Var = (po8) obj;
        switch (this.a) {
            case 0:
                po8Var.a0();
                break;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                po8Var.stop();
                break;
            case 2:
                po8Var.E();
                break;
            case 3:
                po8Var.a();
                break;
            case 5:
                po8Var.t();
                break;
            case 7:
                po8Var.b();
                break;
            case 8:
                po8Var.L0();
                break;
            case 9:
                po8Var.S();
                break;
            case 11:
                po8Var.K0();
                break;
            case 12:
                po8Var.J0();
                break;
        }
    }

    @Override // kbc
    public final Object apply(Object obj) {
        rl7 rl7Var = (rl7) obj;
        rl7Var.getClass();
        c59 c59Var = u49.a;
        c59Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c59Var.b(rl7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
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
            case 15:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 16:
                lambda$getId$11 = MediaStream.lambda$getId$11(j);
                return lambda$getId$11;
            case 17:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 18:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 19:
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
            case 21:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        boolean e = be6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return v2e.m(f, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Ol, iwbVar));
    }

    @Override // h57
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        switch (this.a) {
            case 1:
                q37Var.getClass();
                throw new ClassCastException();
            case 4:
                q37Var.getClass();
                throw new ClassCastException();
            case 6:
                q37Var.getClass();
                throw new ClassCastException();
            default:
                xsf xsfVar = q37Var.e;
                q37Var.q(p27Var);
                xsfVar.getClass();
                return rwe.c(new gia(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }
}
