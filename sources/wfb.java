// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wfb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static wfb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        wfb wfbVar = new wfb();
        wfbVar.a = tL_storyAlbum.album_id;
        wfbVar.b = tL_storyAlbum.title;
        wfbVar.c = tL_storyAlbum.icon_photo;
        wfbVar.d = tL_storyAlbum.icon_video;
        return wfbVar;
    }
}
