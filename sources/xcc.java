// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xcc extends wcc {
    @Override // wcc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.button_id = inputSerializedData.readInt32(z);
        bnc a = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        ArrayList<bnc> arrayList = new ArrayList<>(1);
        arrayList.add(a);
        this.peers = arrayList;
    }
}
