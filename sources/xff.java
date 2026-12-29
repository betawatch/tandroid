// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xff {
    public int a;
    public boolean b;
    public long c;
    public Uri d;
    public long e;
    public Uri f;
    public TLRPC.Document g;
    public TLRPC.Document h;
    public int i;
    public int j;
    public long k;
    public double l;
    public String m;

    public static Uri a(int i, int i2, TLRPC.Document document) {
        StringBuilder m = mob.m(i, "?account=", "&id=");
        m.append(document.id);
        m.append("&hash=");
        m.append(document.access_hash);
        m.append("&dc=");
        m.append(document.dc_id);
        m.append("&size=");
        m.append(document.size);
        m.append("&mime=");
        m.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        m.append("&rid=");
        m.append(i2);
        m.append("&name=");
        m.append(URLEncoder.encode(pg4.D(document), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        return Uri.parse("tg://" + pg4.t(null, document) + m.toString());
    }

    public static xff d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        b1c b1cVar;
        String str2;
        xff xffVar = new xff();
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= document.attributes.size()) {
                b1cVar = null;
                break;
            }
            u0c u0cVar = document.attributes.get(i3);
            if (u0cVar instanceof b1c) {
                b1cVar = (b1c) u0cVar;
                break;
            }
            i3++;
        }
        if (b1cVar != null && (str2 = b1cVar.video_codec) != null) {
            str = str2.toLowerCase();
        }
        xffVar.a = i;
        xffVar.g = document;
        xffVar.c = document.id;
        xffVar.d = a(i, i2, document);
        if (document2 != null) {
            xffVar.h = document2;
            xffVar.e = document2.id;
            xffVar.f = a(i, i2, document2);
        }
        xffVar.m = str;
        long j = document.size;
        xffVar.k = j;
        if (b1cVar != null) {
            double d = b1cVar.duration;
            xffVar.i = b1cVar.w;
            xffVar.j = b1cVar.h;
            xffVar.l = j / d;
        }
        return xffVar;
    }

    public final boolean b() {
        Uri uri = this.d;
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public final boolean c() {
        Uri uri = this.f;
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public final void e(boolean z) {
        if (!b() && this.g != null) {
            pg4.I(this.a);
            File M = pg4.M(this.g, null, false, z);
            if (ch4.e(M)) {
                this.d = Uri.fromFile(M);
            } else {
                pg4.I(this.a);
                File M2 = pg4.M(this.g, null, true, z);
                if (ch4.e(M2)) {
                    this.d = Uri.fromFile(M2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        pg4.I(this.a);
        File M3 = pg4.M(this.h, null, false, z);
        if (ch4.e(M3)) {
            this.f = Uri.fromFile(M3);
            return;
        }
        pg4.I(this.a);
        File M4 = pg4.M(this.h, null, true, z);
        if (ch4.e(M4)) {
            this.f = Uri.fromFile(M4);
        }
    }
}
