// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vrb implements Vector.TLDeserializer, au5, NativeLifecycleLock.NativeDisposer, vd, fzb, gzb, t56 {
    public final /* synthetic */ byte a;

    public /* synthetic */ vrb(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void a() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void b(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void c(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_stories.PeerStories.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.TL_recentStory.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_stories.StoryViews.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_stories.MediaArea.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_toncenter.onrampMethodAvailability.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_folderPeer.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.PeerLocated.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override // gzb
    public final void e(int i, View view) {
        vcc vccVar = (vcc) view;
        ShapeDrawable shapeDrawable = vccVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            vccVar.j0.invalidateSelf();
        }
    }

    @Override // fzb
    public final int g(View view) {
        ShapeDrawable shapeDrawable = ((vcc) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // t56
    public final void k(Exception exc) {
        cg4.g(exc, true);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 23:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.k0 instanceof oa4) || (imageReceiver.T instanceof oa4) || (imageReceiver.b0 instanceof oa4) || (imageReceiver.n0 instanceof oa4)) {
            imageReceiver.p1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }
}
