// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xab {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static xab a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        xab xabVar = new xab();
        xabVar.a = tL_storyAlbum.album_id;
        xabVar.b = tL_storyAlbum.title;
        xabVar.c = tL_storyAlbum.icon_photo;
        xabVar.d = tL_storyAlbum.icon_video;
        return xabVar;
    }
}
