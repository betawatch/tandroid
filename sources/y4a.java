// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y4a {
    public static ArrayList d;
    public final String a;
    public final String b;
    public final String c;

    public y4a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static y4a a() {
        ArrayList b = b();
        return b.isEmpty() ? new y4a("Google", "https://www.google.com/search?q=", "https://suggestqueries.google.com/complete/search?client=chrome&amp;q=") : (y4a) b.get(Utilities.j(goa.l0, b.size() - 1, 0));
    }

    public static ArrayList b() {
        if (d == null) {
            d = new ArrayList();
            int i = 1;
            while (true) {
                String c = c(hi6.N0("SearchEngine" + i + "Name"));
                if (c == null) {
                    break;
                }
                String c2 = c(hi6.N0("SearchEngine" + i + "SearchURL"));
                String c3 = c(hi6.N0("SearchEngine" + i + "AutocompleteURL"));
                c(hi6.N0("SearchEngine" + i + "PrivacyPolicyURL"));
                d.add(new y4a(c, c2, c3));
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
