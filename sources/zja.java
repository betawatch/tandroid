// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zja {
    public final upe a;
    public final acf b;

    public zja(upe upeVar, acf acfVar) {
        upeVar.getClass();
        acfVar.getClass();
        this.a = upeVar;
        this.b = acfVar;
    }

    public final sja a(sja sjaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = qnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (sjaVar == null || (str = sjaVar.b) == null) ? lowerCase : str;
        int i = sjaVar != null ? sjaVar.c + 1 : 0;
        this.a.getClass();
        return new sja(lowerCase, str2, i, upe.a().b);
    }
}
