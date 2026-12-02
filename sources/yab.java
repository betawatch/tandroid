// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
