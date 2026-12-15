// default package

import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wia {
    public static final via Companion = new via();
    public static final z86[] d = {null, null, m3f.a(new qp8())};
    public final aja a;
    public final z1c b;
    public final Map c;

    public /* synthetic */ wia(int i, aja ajaVar, z1c z1cVar, Map map) {
        if (1 != (i & 1)) {
            j7f.a(i, 1, uia.a.d());
            throw null;
        }
        this.a = ajaVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = z1cVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static wia a(wia wiaVar, aja ajaVar, z1c z1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            ajaVar = wiaVar.a;
        }
        if ((i & 2) != 0) {
            z1cVar = wiaVar.b;
        }
        if ((i & 4) != 0) {
            map = wiaVar.c;
        }
        wiaVar.getClass();
        ajaVar.getClass();
        return new wia(ajaVar, z1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wia)) {
            return false;
        }
        wia wiaVar = (wia) obj;
        return gy5.a(this.a, wiaVar.a) && gy5.a(this.b, wiaVar.b) && gy5.a(this.c, wiaVar.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        z1c z1cVar = this.b;
        int hashCode2 = (hashCode + (z1cVar == null ? 0 : z1cVar.hashCode())) * 31;
        Map map = this.c;
        return hashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public wia(aja ajaVar, z1c z1cVar, Map map) {
        ajaVar.getClass();
        this.a = ajaVar;
        this.b = z1cVar;
        this.c = map;
    }
}
