// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vsa {
    public final ncc a;
    public final qyc b;

    public vsa(ncc nccVar, qyc qycVar) {
        nccVar.getClass();
        qycVar.getClass();
        this.a = nccVar;
        this.b = qycVar;
    }

    public final osa a(osa osaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = lxb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (osaVar == null || (str = osaVar.b) == null) ? lowerCase : str;
        int i = osaVar != null ? osaVar.c + 1 : 0;
        this.a.getClass();
        return new osa(lowerCase, str2, i, ncc.a().b);
    }
}
