// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wt5 extends TLRPC.PhotoSize {
    public final TLRPC.Photo a;
    public final w8c b;

    public wt5(TLRPC.Photo photo) {
        this.a = photo;
        w8c w8cVar = new w8c((byte) 0);
        w8cVar.id = photo.id;
        w8cVar.file_reference = photo.file_reference;
        w8cVar.access_hash = photo.access_hash;
        this.b = w8cVar;
    }
}
