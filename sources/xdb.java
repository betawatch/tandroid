// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xdb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static xdb a(xrc xrcVar) {
        xdb xdbVar = new xdb();
        xdbVar.a = xrcVar.album_id;
        xdbVar.b = xrcVar.title;
        xdbVar.c = xrcVar.icon_photo;
        xdbVar.d = xrcVar.icon_video;
        return xdbVar;
    }
}
