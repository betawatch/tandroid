// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xp7 extends qt5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override // qt5
    public final ym6 b() {
        this.d++;
        ym6 ym6Var = (ym6) this.b.d;
        if (ym6Var instanceof oqb) {
            oqb oqbVar = (oqb) ym6Var;
            if (oqbVar.g.endsWith(" ")) {
                String str = oqbVar.g;
                Matcher matcher = e.matcher(str);
                int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (end > 0) {
                    oqbVar.g = wt2.n(end, 0, str);
                }
                return end >= 2 ? new s44((byte) 1) : new s44((byte) 2);
            }
        }
        return new s44((byte) 2);
    }

    @Override // qt5
    public final char c() {
        return '\n';
    }
}
