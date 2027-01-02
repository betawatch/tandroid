// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wme extends TLMethod {
    private int flags;
    public boolean forwards_first;
    public int id;
    public boolean just_contacts;
    public int limit;
    public boolean newest_first;
    public String offset;
    public r2c peer;
    public String q;
    public boolean reactions_first;
    public boolean unlocks_first;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qtd stdVar;
        if (i != 1189722604) {
            stdVar = i != 1507299269 ? null : new rtd();
        } else {
            stdVar = new std();
            stdVar.views_count = 0;
            stdVar.forwards_count = 0;
            stdVar.chats = new ArrayList<>();
        }
        return (qtd) TLObject.TLdeserialize("stories.StoryViewsList", stdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.getStoryViewsList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2127707223);
        int flag = TLObject.setFlag(this.flags, 1, this.just_contacts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.reactions_first);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.forwards_first);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.unlocks_first);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.newest_first);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 2, this.q != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.q);
        }
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
