// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z61 {
    public static final String c;
    public static final Set d;
    public static final z61 e;
    public static final z61 f;
    public final String a;
    public final String b;

    static {
        String a = s8f.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = a;
        String a2 = s8f.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String a3 = s8f.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(new z54("proto"), new z54("json"))));
        e = new z61(a, null);
        f = new z61(a2, a3);
    }

    public z61(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static z61 a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            jh6.j("Version marker missing from extras");
            return null;
        }
        String[] split = str.substring(2).split("\\Q\\\\E", 2);
        if (split.length != 2) {
            jh6.j("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            jh6.j("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = split[1];
        return new z61(str2, str3.isEmpty() ? null : str3);
    }
}
