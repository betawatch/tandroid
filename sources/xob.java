// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xob implements Vector.TLDeserializer, qr5, NativeLifecycleLock.NativeDisposer, nd, gwb, hwb, k36, wcc, ks2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xob(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void c(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void d(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        rcc lambda$getComponents$0;
        rcc lambda$getComponents$1;
        switch (this.a) {
            case 28:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(rn2Var);
                return lambda$getComponents$0;
            default:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(rn2Var);
                return lambda$getComponents$1;
        }
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.k0 instanceof q94) || (imageReceiver.T instanceof q94) || (imageReceiver.b0 instanceof q94) || (imageReceiver.n0 instanceof q94)) {
            imageReceiver.p1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_stories.MediaArea.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_toncenter.onrampMethodAvailability.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_folderPeer.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.PeerLocated.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override // hwb
    public final void e(int i, View view) {
        x9c x9cVar = (x9c) view;
        ShapeDrawable shapeDrawable = x9cVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            x9cVar.j0.invalidateSelf();
        }
    }

    @Override // gwb
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((x9c) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // k36
    public final void l(Exception exc) {
        ef4.g(exc, true);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 20:
                qdVar.dismiss();
                break;
            default:
                qdVar.dismiss();
                break;
        }
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // wcc
    public final void a(Exception exc) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }
}
