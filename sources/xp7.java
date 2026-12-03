// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
