// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zs3 extends TLRPC.TL_document {
    public final hsc a;
    public final TLRPC.Document b;
    public final zie c;
    public final yie d;

    public zs3(hsc hscVar) {
        this.a = hscVar;
        zie Q0 = aje.Q0(aje.p0(hscVar));
        this.c = Q0;
        Q0.getClass();
        yie yieVar = new yie();
        zie.g(yieVar, hscVar);
        yieVar.b = Q0;
        this.d = yieVar;
        s1d s1dVar = hscVar.wallpaper;
        if (!(s1dVar instanceof w1d)) {
            this.id = -2147483648L;
            this.dc_id = TLObject.FLAG_31;
            return;
        }
        TLRPC.Document document = ((w1d) s1dVar).document;
        this.b = document;
        this.id = document.id;
        this.access_hash = document.access_hash;
        this.file_reference = document.file_reference;
        this.user_id = document.user_id;
        this.date = document.date;
        this.file_name = document.file_name;
        this.mime_type = document.mime_type;
        this.size = document.size;
        this.thumbs = document.thumbs;
        this.version = document.version;
        this.dc_id = document.dc_id;
        this.key = document.key;
        this.iv = document.iv;
        this.attributes = document.attributes;
    }
}
