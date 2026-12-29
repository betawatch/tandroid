// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wyf extends TLObject {
    public static final /* synthetic */ int i = 0;
    public String a;
    public icc b;
    public ArrayList c;
    public int d;
    public String e;
    public boolean f;

    public static wyf a(double d, double d2, long j, int i2, int i3, int i4, int i5) {
        wyf wyfVar = new wyf();
        jcc jccVar = new jcc();
        wyfVar.b = jccVar;
        x6c x6cVar = new x6c((byte) 0);
        jccVar.geo_point = x6cVar;
        jccVar.access_hash = j;
        x6cVar.lat = d;
        x6cVar._long = d2;
        jccVar.w = i2;
        jccVar.h = i3;
        jccVar.zoom = i4;
        jccVar.scale = i5;
        wyfVar.e = "image/png";
        wyfVar.a = String.format(Locale.US, "maps_%.6f_%.6f_%d_%d_%d_%d.png", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        wyfVar.c = new ArrayList();
        return wyfVar;
    }

    public static wyf b(k3c k3cVar, int i2, int i3, int i4, int i5) {
        return a(k3cVar.lat, k3cVar._long, k3cVar.access_hash, i2, i3, i4, i5);
    }

    public static wyf c(z4d z4dVar) {
        if (z4dVar instanceof a5d) {
            wyf wyfVar = new wyf();
            a5d a5dVar = (a5d) z4dVar;
            kcc kccVar = new kcc();
            wyfVar.b = kccVar;
            String str = z4dVar.url;
            wyfVar.a = str;
            kccVar.url = str;
            kccVar.access_hash = a5dVar.access_hash;
            wyfVar.d = a5dVar.size;
            wyfVar.e = a5dVar.mime_type;
            wyfVar.c = a5dVar.attributes;
            return wyfVar;
        }
        if (!(z4dVar instanceof b5d)) {
            return null;
        }
        wyf wyfVar2 = new wyf();
        b5d b5dVar = (b5d) z4dVar;
        kcc kccVar2 = new kcc();
        wyfVar2.b = kccVar2;
        String str2 = z4dVar.url;
        wyfVar2.a = str2;
        kccVar2.url = str2;
        kccVar2.access_hash = b5dVar.access_hash;
        wyfVar2.d = b5dVar.size;
        wyfVar2.e = b5dVar.mime_type;
        wyfVar2.c = b5dVar.attributes;
        wyfVar2.f = true;
        return wyfVar2;
    }
}
