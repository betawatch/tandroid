// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z0d {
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
        StringBuilder l = bxb.l(i, "?account=", "&id=");
        l.append(document.id);
        l.append("&hash=");
        l.append(document.access_hash);
        l.append("&dc=");
        l.append(document.dc_id);
        l.append("&size=");
        l.append(document.size);
        l.append("&mime=");
        l.append(URLEncoder.encode(document.mime_type, "UTF-8"));
        l.append("&rid=");
        l.append(i2);
        l.append("&name=");
        l.append(URLEncoder.encode(mk4.D(document), "UTF-8"));
        l.append("&reference=");
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        l.append(Utilities.f(bArr));
        return Uri.parse("tg://" + mk4.t(null, document) + l.toString());
    }

    public static z0d d(int i, TLRPC.Document document, TLRPC.Document document2, int i2, boolean z) {
        String str;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        String str2;
        z0d z0dVar = new z0d();
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= document.attributes.size()) {
                tL_documentAttributeVideo = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) documentAttribute;
                break;
            }
            i3++;
        }
        if (tL_documentAttributeVideo != null && (str2 = tL_documentAttributeVideo.video_codec) != null) {
            str = str2.toLowerCase();
        }
        z0dVar.a = i;
        z0dVar.g = document;
        z0dVar.c = document.id;
        z0dVar.d = a(i, i2, document);
        if (document2 != null) {
            z0dVar.h = document2;
            z0dVar.e = document2.id;
            z0dVar.f = a(i, i2, document2);
        }
        z0dVar.m = str;
        long j = document.size;
        z0dVar.k = j;
        if (tL_documentAttributeVideo != null) {
            double d = tL_documentAttributeVideo.duration;
            z0dVar.i = tL_documentAttributeVideo.w;
            z0dVar.j = tL_documentAttributeVideo.h;
            z0dVar.l = j / d;
        }
        return z0dVar;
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
            mk4.I(this.a);
            File M = mk4.M(this.g, null, false, z);
            if (zk4.e(M)) {
                this.d = Uri.fromFile(M);
            } else {
                mk4.I(this.a);
                File M2 = mk4.M(this.g, null, true, z);
                if (zk4.e(M2)) {
                    this.d = Uri.fromFile(M2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        mk4.I(this.a);
        File M3 = mk4.M(this.h, null, false, z);
        if (zk4.e(M3)) {
            this.f = Uri.fromFile(M3);
            return;
        }
        mk4.I(this.a);
        File M4 = mk4.M(this.h, null, true, z);
        if (zk4.e(M4)) {
            this.f = Uri.fromFile(M4);
        }
    }
}
