// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v5c extends u5c {
    @Override // u5c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        w7c a = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        r4c r4cVar = new r4c();
        r4cVar.user_id = a.user_id;
        r4cVar.access_hash = a.access_hash;
        this.peer = r4cVar;
        this.story_id = inputSerializedData.readInt32(z);
    }
}
