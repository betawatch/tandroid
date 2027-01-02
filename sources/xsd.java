// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xsd extends TLObject {
    public jzc actions_graph;
    public jzc growth_graph;
    public jzc languages_graph;
    public hzc members;
    public jzc members_graph;
    public hzc messages;
    public jzc messages_graph;
    public jzc new_members_by_source_graph;
    public izc period;
    public hzc posters;
    public ArrayList<nzc> top_admins;
    public jzc top_hours_graph;
    public ArrayList<ozc> top_inviters;
    public ArrayList<pzc> top_posters;
    public ArrayList<w8d> users;
    public hzc viewers;
    public jzc weekdays_graph;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stats.megagroupStats";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.period = (izc) TLObject.TLdeserialize("statsDateRangeDays", -1237848657 != readInt32 ? null : new izc(), inputSerializedData, readInt32, z);
        this.members = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.viewers = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.posters = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.growth_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.members_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_members_by_source_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.actions_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.weekdays_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_posters = Vector.deserialize(inputSerializedData, new isd((byte) 6), z);
        this.top_admins = Vector.deserialize(inputSerializedData, new isd((byte) 7), z);
        this.top_inviters = Vector.deserialize(inputSerializedData, new isd((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-276825834);
        this.period.serializeToStream(outputSerializedData);
        this.members.serializeToStream(outputSerializedData);
        this.messages.serializeToStream(outputSerializedData);
        this.viewers.serializeToStream(outputSerializedData);
        this.posters.serializeToStream(outputSerializedData);
        this.growth_graph.serializeToStream(outputSerializedData);
        this.members_graph.serializeToStream(outputSerializedData);
        this.new_members_by_source_graph.serializeToStream(outputSerializedData);
        this.languages_graph.serializeToStream(outputSerializedData);
        this.messages_graph.serializeToStream(outputSerializedData);
        this.actions_graph.serializeToStream(outputSerializedData);
        this.top_hours_graph.serializeToStream(outputSerializedData);
        this.weekdays_graph.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.top_posters);
        Vector.serialize(outputSerializedData, this.top_admins);
        Vector.serialize(outputSerializedData, this.top_inviters);
        Vector.serialize(outputSerializedData, this.users);
    }
}
