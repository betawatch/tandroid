// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class yab {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static yab a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        yab yabVar = new yab();
        yabVar.a = tL_storyAlbum.album_id;
        yabVar.b = tL_storyAlbum.title;
        yabVar.c = tL_storyAlbum.icon_photo;
        yabVar.d = tL_storyAlbum.icon_video;
        return yabVar;
    }
}
