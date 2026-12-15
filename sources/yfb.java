// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yfb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static yfb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        yfb yfbVar = new yfb();
        yfbVar.a = tL_storyAlbum.album_id;
        yfbVar.b = tL_storyAlbum.title;
        yfbVar.c = tL_storyAlbum.icon_photo;
        yfbVar.d = tL_storyAlbum.icon_video;
        return yfbVar;
    }
}
