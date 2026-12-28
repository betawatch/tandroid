// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zid extends TLObject {
    public static final /* synthetic */ int a = 0;
    public vac coordinates;
    public TL_wallet.nftItem nft;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.cardSticker";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = vac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft = TL_wallet.nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-218035014);
        this.coordinates.serializeToStream(outputSerializedData);
        this.nft.serializeToStream(outputSerializedData);
    }
}
