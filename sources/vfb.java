// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vfb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static vfb a(TL_stories.TL_storyAlbum tL_storyAlbum) {
        vfb vfbVar = new vfb();
        vfbVar.a = tL_storyAlbum.album_id;
        vfbVar.b = tL_storyAlbum.title;
        vfbVar.c = tL_storyAlbum.icon_photo;
        vfbVar.d = tL_storyAlbum.icon_video;
        return vfbVar;
    }
}
