// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wsd extends TLObject {
    public qzc enabled_notifications;
    public hzc followers;
    public jzc followers_graph;
    public jzc growth_graph;
    public jzc interactions_graph;
    public jzc iv_interactions_graph;
    public jzc languages_graph;
    public jzc mute_graph;
    public jzc new_followers_by_source_graph;
    public izc period;
    public jzc reactions_by_emotion_graph;
    public hzc reactions_per_post;
    public hzc reactions_per_story;
    public ArrayList<woc> recent_posts_interactions;
    public hzc shares_per_post;
    public hzc shares_per_story;
    public jzc story_interactions_graph;
    public jzc story_reactions_by_emotion_graph;
    public jzc top_hours_graph;
    public jzc views_by_source_graph;
    public hzc views_per_post;
    public hzc views_per_story;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stats.broadcastStats";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.period = (izc) TLObject.TLdeserialize("statsDateRangeDays", -1237848657 != readInt32 ? null : new izc(), inputSerializedData, readInt32, z);
        this.followers = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_post = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_post = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_post = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_story = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_story = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_story = hzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        this.enabled_notifications = (qzc) TLObject.TLdeserialize("statsPercentValue", -875679776 == readInt322 ? new qzc() : null, inputSerializedData, readInt322, z);
        this.growth_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.followers_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mute_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.interactions_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.iv_interactions_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_by_source_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_followers_by_source_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_by_emotion_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_interactions_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_reactions_by_emotion_graph = jzc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.recent_posts_interactions = Vector.deserialize(inputSerializedData, new isd((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(963421692);
        this.period.serializeToStream(outputSerializedData);
        this.followers.serializeToStream(outputSerializedData);
        this.views_per_post.serializeToStream(outputSerializedData);
        this.shares_per_post.serializeToStream(outputSerializedData);
        this.reactions_per_post.serializeToStream(outputSerializedData);
        this.views_per_story.serializeToStream(outputSerializedData);
        this.shares_per_story.serializeToStream(outputSerializedData);
        this.reactions_per_story.serializeToStream(outputSerializedData);
        this.enabled_notifications.serializeToStream(outputSerializedData);
        this.growth_graph.serializeToStream(outputSerializedData);
        this.followers_graph.serializeToStream(outputSerializedData);
        this.mute_graph.serializeToStream(outputSerializedData);
        this.top_hours_graph.serializeToStream(outputSerializedData);
        this.interactions_graph.serializeToStream(outputSerializedData);
        this.iv_interactions_graph.serializeToStream(outputSerializedData);
        this.views_by_source_graph.serializeToStream(outputSerializedData);
        this.new_followers_by_source_graph.serializeToStream(outputSerializedData);
        this.languages_graph.serializeToStream(outputSerializedData);
        this.reactions_by_emotion_graph.serializeToStream(outputSerializedData);
        this.story_interactions_graph.serializeToStream(outputSerializedData);
        this.story_reactions_by_emotion_graph.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.recent_posts_interactions);
    }
}
