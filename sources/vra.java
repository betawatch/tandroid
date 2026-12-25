// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vra {
    public final cbc a;
    public final ixc b;

    public vra(cbc cbcVar, ixc ixcVar) {
        cbcVar.getClass();
        ixcVar.getClass();
        this.a = cbcVar;
        this.b = ixcVar;
    }

    public final ora a(ora oraVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = nwb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (oraVar == null || (str = oraVar.b) == null) ? lowerCase : str;
        int i = oraVar != null ? oraVar.c + 1 : 0;
        this.a.getClass();
        return new ora(lowerCase, str2, i, cbc.a().b);
    }
}
