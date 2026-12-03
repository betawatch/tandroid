// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xp7 extends rt5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // rt5
    public final zm6 b() {
        this.d++;
        zm6 zm6Var = (zm6) this.b.d;
        if (zm6Var instanceof oqb) {
            oqb oqbVar = (oqb) zm6Var;
            if (oqbVar.g.endsWith(" ")) {
                String str = oqbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    oqbVar.g = zt2.m(end, 0, str);
                }
                return end >= 2 ? new t44((byte) 1) : new t44((byte) 2);
            }
        }
        return new t44((byte) 2);
    }

    @Override // rt5
    public final char c() {
        return '\n';
    }
}
