// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z3a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public z3a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static z3a a() {
        ArrayList b = b();
        return b.isEmpty() ? new z3a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (z3a) b.get(Utilities.j(bna.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(kh6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(kh6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(kh6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(kh6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new z3a(c, c2, c3));
                i++;
            }
        }
        return d;
    }

    public static String c(String str) {
        if (str.startsWith("LOC_ERR") || "reserved".equals(str)) {
            return null;
        }
        return str;
    }
}
