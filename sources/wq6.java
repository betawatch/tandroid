// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wq6 extends iv5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // iv5
    public final uo6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        l06 l06Var = new l06();
        l06Var.g = ku2.m(1, 1, a);
        return l06Var;
    }

    @Override // iv5
    public final char c() {
        return '$';
    }
}
