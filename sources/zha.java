// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zha {
    public final g0c a;
    public final mlc b;

    public zha(g0c g0cVar, mlc mlcVar) {
        g0cVar.getClass();
        mlcVar.getClass();
        this.a = g0cVar;
        this.b = mlcVar;
    }

    public final sha a(sha shaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = zlb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (shaVar == null || (str = shaVar.b) == null) ? lowerCase : str;
        int i = shaVar != null ? shaVar.c + 1 : 0;
        this.a.getClass();
        return new sha(lowerCase, str2, i, g0c.a().b);
    }
}
