// default package

import android.net.Uri;
import java.io.File;
import java.net.URLEncoder;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class znf {
    public int a;
    public boolean b;
    public long c;
    public Uri d;
    public long e;
    public Uri f;
    public dsb g;
    public dsb h;
    public int i;
    public int j;
    public long k;
    public double l;
    public String m;

    public static Uri a(int i, int i2, dsb dsbVar) {
        StringBuilder m = dja.m(i, "?account=", "&id=");
        m.append(dsbVar.id);
        m.append("&hash=");
        m.append(dsbVar.access_hash);
        m.append("&dc=");
        m.append(dsbVar.dc_id);
        m.append("&size=");
        m.append(dsbVar.size);
        m.append("&mime=");
        m.append(URLEncoder.encode(dsbVar.mime_type, "UTF-8"));
        m.append("&rid=");
        m.append(i2);
        m.append("&name=");
        m.append(URLEncoder.encode(sc4.D(dsbVar), "UTF-8"));
        m.append("&reference=");
        byte[] bArr = dsbVar.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        m.append(Utilities.f(bArr));
        return Uri.parse("tg://" + sc4.t(null, dsbVar) + m.toString());
    }

    public static znf d(int i, dsb dsbVar, dsb dsbVar2, int i2, boolean z) {
        String str;
        psb psbVar;
        String str2;
        znf znfVar = new znf();
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= dsbVar.attributes.size()) {
                psbVar = null;
                break;
            }
            esb esbVar = dsbVar.attributes.get(i3);
            if (esbVar instanceof psb) {
                psbVar = (psb) esbVar;
                break;
            }
            i3++;
        }
        if (psbVar != null && (str2 = psbVar.video_codec) != null) {
            str = str2.toLowerCase();
        }
        znfVar.a = i;
        znfVar.g = dsbVar;
        znfVar.c = dsbVar.id;
        znfVar.d = a(i, i2, dsbVar);
        if (dsbVar2 != null) {
            znfVar.h = dsbVar2;
            znfVar.e = dsbVar2.id;
            znfVar.f = a(i, i2, dsbVar2);
        }
        znfVar.m = str;
        long j = dsbVar.size;
        znfVar.k = j;
        if (psbVar != null) {
            double d = psbVar.duration;
            znfVar.i = psbVar.w;
            znfVar.j = psbVar.h;
            znfVar.l = j / d;
        }
        return znfVar;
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
            sc4.I(this.a);
            File M = sc4.M(this.g, null, false, z);
            if (fd4.e(M)) {
                this.d = Uri.fromFile(M);
            } else {
                sc4.I(this.a);
                File M2 = sc4.M(this.g, null, true, z);
                if (fd4.e(M2)) {
                    this.d = Uri.fromFile(M2);
                }
            }
        }
        if (c() || this.h == null) {
            return;
        }
        sc4.I(this.a);
        File M3 = sc4.M(this.h, null, false, z);
        if (fd4.e(M3)) {
            this.f = Uri.fromFile(M3);
            return;
        }
        sc4.I(this.a);
        File M4 = sc4.M(this.h, null, true, z);
        if (fd4.e(M4)) {
            this.f = Uri.fromFile(M4);
        }
    }
}
