// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zuf extends TLObject {
    public static final /* synthetic */ int i = 0;
    public String a;
    public r9c b;
    public ArrayList c;
    public int d;
    public String e;
    public boolean f;

    public static zuf a(double d, double d2, long j, int i2, int i3, int i4, int i5) {
        zuf zufVar = new zuf();
        s9c s9cVar = new s9c();
        zufVar.b = s9cVar;
        g4c g4cVar = new g4c((byte) 0);
        s9cVar.geo_point = g4cVar;
        s9cVar.access_hash = j;
        g4cVar.lat = d;
        g4cVar._long = d2;
        s9cVar.w = i2;
        s9cVar.h = i3;
        s9cVar.zoom = i4;
        s9cVar.scale = i5;
        zufVar.e = "image/png";
        zufVar.a = String.format(Locale.US, "maps_%.6f_%.6f_%d_%d_%d_%d.png", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        zufVar.c = new ArrayList();
        return zufVar;
    }

    public static zuf b(t0c t0cVar, int i2, int i3, int i4, int i5) {
        return a(t0cVar.lat, t0cVar._long, t0cVar.access_hash, i2, i3, i4, i5);
    }

    public static zuf c(f2d f2dVar) {
        if (f2dVar instanceof g2d) {
            zuf zufVar = new zuf();
            g2d g2dVar = (g2d) f2dVar;
            t9c t9cVar = new t9c();
            zufVar.b = t9cVar;
            String str = f2dVar.url;
            zufVar.a = str;
            t9cVar.url = str;
            t9cVar.access_hash = g2dVar.access_hash;
            zufVar.d = g2dVar.size;
            zufVar.e = g2dVar.mime_type;
            zufVar.c = g2dVar.attributes;
            return zufVar;
        }
        if (!(f2dVar instanceof h2d)) {
            return null;
        }
        zuf zufVar2 = new zuf();
        h2d h2dVar = (h2d) f2dVar;
        t9c t9cVar2 = new t9c();
        zufVar2.b = t9cVar2;
        String str2 = f2dVar.url;
        zufVar2.a = str2;
        t9cVar2.url = str2;
        t9cVar2.access_hash = h2dVar.access_hash;
        zufVar2.d = h2dVar.size;
        zufVar2.e = h2dVar.mime_type;
        zufVar2.c = h2dVar.attributes;
        zufVar2.f = true;
        return zufVar2;
    }
}
