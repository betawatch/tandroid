// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class xea {
    public final wwb a;
    public final bic b;

    public xea(wwb wwbVar, bic bicVar) {
        wwbVar.getClass();
        bicVar.getClass();
        this.a = wwbVar;
        this.b = bicVar;
    }

    public final qea a(qea qeaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = pib.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (qeaVar == null || (str = qeaVar.b) == null) ? lowerCase : str;
        int i = qeaVar != null ? qeaVar.c + 1 : 0;
        this.a.getClass();
        return new qea(wwb.a().b, lowerCase, str2, i);
    }
}
