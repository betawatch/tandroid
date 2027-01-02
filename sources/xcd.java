// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xcd extends TLObject {
    public ArrayList<ycd> attributes = new ArrayList<>();
    public String author;
    public nic cached_page;
    public String description;
    public String display_url;
    public String displayedText;
    public dsb document;
    public int embed_height;
    public String embed_url;
    public int embed_width;
    public int flags;
    public int hash;
    public long id;
    public TLRPC.Photo photo;
    public String site_name;
    public String title;
    public String type;
    public String url;
    public boolean video_cover_photo;

    public static xcd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        xcd lddVar;
        switch (i) {
            case -2054908813:
                lddVar = new ldd();
                break;
            case -1558273867:
                lddVar = new pdd();
                lddVar.hash = 0;
                break;
            case -1328464313:
                lddVar = new mdd();
                break;
            case -981018084:
                lddVar = new ndd();
                break;
            case -897446185:
                lddVar = new qdd();
                lddVar.hash = 0;
                break;
            case TLRPC.TL_webPageUrlPending.constructor /* -736472729 */:
                lddVar = new TLRPC.TL_webPageUrlPending();
                break;
            case hdd.constructor /* -392411726 */:
                lddVar = new hdd();
                break;
            case -350980120:
                lddVar = new jdd();
                break;
            case TLRPC.TL_webPage_layer107.constructor /* -94051982 */:
                lddVar = new TLRPC.TL_webPage_layer107();
                break;
            case 555358088:
                lddVar = new idd();
                break;
            case 1594340540:
                lddVar = new odd();
                break;
            case 1930545681:
                lddVar = new kdd();
                break;
            default:
                lddVar = null;
                break;
        }
        return (xcd) TLObject.TLdeserialize("WebPage", lddVar, inputSerializedData, i, z);
    }
}
