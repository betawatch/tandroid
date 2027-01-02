// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xub extends TLObject {
    public int anchor_msg_id;
    public long chat_instance;
    public int date;
    public ArrayList<wcc> entities;
    public int flags;
    public ylc from_id;
    public int id;
    public boolean invert_media;
    public fec media;
    public String message;
    public boolean noforwards;
    public boolean out;
    public ylc peer_id;
    public long receiver_id;
    public rqc reply_markup;
    public agc reply_to;
    public prc rich_message;
    public int top_msg_id;
    public boolean transcribed;
    public ArrayList<d2d> transcription_timestamps;
    public long via_bot_id;
    public boolean welcome;

    public static xub a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xub) TLObject.TLdeserialize("EphemeralMessage", i != -641278950 ? i != -584597783 ? i != -73705384 ? null : new yub() : new avb() : new zub(), inputSerializedData, i, z);
    }
}
