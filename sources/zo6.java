// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zo6 extends qt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // qt5
    public final ym6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ty5 ty5Var = new ty5();
        ty5Var.g = wt2.n(1, 1, a);
        return ty5Var;
    }

    @Override // qt5
    public final char c() {
        return '$';
    }
}
