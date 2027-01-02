// default package

import j$.util.Objects;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w17 {
    public static final yp5 f;
    public static final ok1 g;
    public static final HashMap h;
    public static final w17 i;
    public static final o53 j;
    public final String a;
    public final String b;
    public final yp5 c;
    public String d;
    public int e;

    static {
        yp5 yp5Var;
        String c = k1h.c(StandardCharsets.UTF_8.name());
        kg4 kg4Var = new kg4();
        inh.a("charset", c);
        wo2 wo2Var = (wo2) kg4Var.a;
        if (wo2Var == null) {
            wo2Var = wo2.b();
            kg4Var.a = wo2Var;
        }
        sp5 sp5Var = (sp5) wo2Var.get("charset");
        if (sp5Var == null) {
            sn4 sn4Var = xp5.b;
            inh.b(4, "expectedSize");
            sp5Var = new vp5(4);
            wo2 wo2Var2 = (wo2) kg4Var.a;
            if (wo2Var2 == null) {
                wo2Var2 = wo2.b();
                kg4Var.a = wo2Var2;
            }
            wo2Var2.put("charset", sp5Var);
        }
        sp5Var.a(c);
        wo2 wo2Var3 = (wo2) kg4Var.a;
        if (wo2Var3 == null) {
            yp5Var = k24.h;
        } else {
            Collection entrySet = wo2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                yp5Var = k24.h;
            } else {
                to2 to2Var = (to2) entrySet;
                yq yqVar = new yq(to2Var.b.size(), (byte) 6);
                Iterator it = to2Var.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    da9 g2 = ((vp5) entry.getValue()).g();
                    yqVar.N(key, g2);
                    i2 += g2.d;
                }
                yp5Var = new yp5(yqVar.g(true), i2);
            }
        }
        f = yp5Var;
        pk1 pk1Var = pk1.d;
        pk1 pk1Var2 = pk1.e;
        pk1Var2.getClass();
        uk1 uk1Var = new uk1(pk1Var2);
        pk1Var.getClass();
        g = new ok1(new ok1(new ok1(pk1Var, uk1Var), new sk1(' ', (byte) 1)), vk1.a("()<>@,;:\\\"/[]?=").c());
        vk1.a("\"\\\r").c().getClass();
        vk1.a(" \t\r\n");
        h = new HashMap();
        a("*", "*");
        a("text", "*");
        a("image", "*");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "*");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "*");
        a("application", "*");
        a("font", "*");
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", "html");
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "avif");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "mp4");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "mpeg");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "ogg");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "webm");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "l16");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "l24");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "basic");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "aac");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "vorbis");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "x-ms-wma");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "x-ms-wax");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "vnd.rn-realaudio");
        a(MediaStreamTrack.AUDIO_TRACK_KIND, "vnd.wave");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "mp4");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "mpeg");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "ogg");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "quicktime");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "webm");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "x-ms-wmv");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "x-flv");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "3gpp");
        a(MediaStreamTrack.VIDEO_TRACK_KIND, "3gpp2");
        b("application", "xml");
        b("application", "atom+xml");
        a("application", "x-bzip2");
        b("application", "dart");
        a("application", "vnd.apple.pkpass");
        a("application", "vnd.ms-fontobject");
        a("application", "epub+zip");
        a("application", "x-www-form-urlencoded");
        a("application", "pkcs12");
        a("application", "binary");
        a("application", "cbor");
        a("application", "geo+json");
        a("application", "x-gzip");
        a("application", "hal+json");
        b("application", "javascript");
        a("application", "jose");
        a("application", "jose+json");
        i = b("application", "json");
        a("application", "jwt");
        b("application", "manifest+json");
        a("application", "vnd.google-earth.kml+xml");
        a("application", "vnd.google-earth.kmz");
        a("application", "mbox");
        a("application", "x-apple-aspen-config");
        a("application", "vnd.ms-excel");
        a("application", "vnd.ms-outlook");
        a("application", "vnd.ms-powerpoint");
        a("application", "msword");
        a("application", "dash+xml");
        a("application", "wasm");
        a("application", "x-nacl");
        a("application", "x-pnacl");
        a("application", "octet-stream");
        a("application", "ogg");
        a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a("application", "vnd.oasis.opendocument.graphics");
        a("application", "vnd.oasis.opendocument.presentation");
        a("application", "vnd.oasis.opendocument.spreadsheet");
        a("application", "vnd.oasis.opendocument.text");
        b("application", "opensearchdescription+xml");
        a("application", "pdf");
        a("application", "postscript");
        a("application", "protobuf");
        b("application", "rdf+xml");
        b("application", "rtf");
        a("application", "font-sfnt");
        a("application", "x-shockwave-flash");
        a("application", "vnd.sketchup.skp");
        b("application", "soap+xml");
        a("application", "x-tar");
        a("application", "font-woff");
        a("application", "font-woff2");
        b("application", "xhtml+xml");
        b("application", "xrd+xml");
        a("application", "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        j = new o53(new se3("; "), (byte) 22);
    }

    public w17(String str, String str2, yp5 yp5Var) {
        this.a = str;
        this.b = str2;
        this.c = yp5Var;
    }

    public static void a(String str, String str2) {
        w17 w17Var = new w17(str, str2, k24.h);
        h.put(w17Var, w17Var);
    }

    public static w17 b(String str, String str2) {
        w17 w17Var = new w17(str, str2, f);
        h.put(w17Var, w17Var);
        StandardCharsets.UTF_8.getClass();
        return w17Var;
    }

    public final sm6 c() {
        return new sm6(this.c.a(), new l36(new p41((byte) 13), (byte) 7));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w17)) {
            return false;
        }
        w17 w17Var = (w17) obj;
        return this.a.equals(w17Var.a) && this.b.equals(w17Var.b) && c().equals(w17Var.c());
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int hash = Objects.hash(this.a, this.b, c());
        this.e = hash;
        return hash;
    }

    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        yp5 yp5Var = this.c;
        if (yp5Var.l() != 0) {
            sb.append("; ");
            Collection g2 = new ek7(yp5Var, new l36(new p41((byte) 12), (byte) 22)).g();
            o53 o53Var = j;
            o53Var.getClass();
            try {
                o53Var.Z(sb, g2.iterator());
            } catch (IOException e) {
                ig7.j(e);
                return null;
            }
        }
        String sb2 = sb.toString();
        this.d = sb2;
        return sb2;
    }
}
