// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wea {
    public final uwb a;
    public final yhc b;

    public wea(uwb uwbVar, yhc yhcVar) {
        uwbVar.getClass();
        yhcVar.getClass();
        this.a = uwbVar;
        this.b = yhcVar;
    }

    public final pea a(pea peaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = oib.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (peaVar == null || (str = peaVar.b) == null) ? lowerCase : str;
        int i = peaVar != null ? peaVar.c + 1 : 0;
        this.a.getClass();
        return new pea(uwb.a().b, lowerCase, str2, i);
    }
}
