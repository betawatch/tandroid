// default package

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zo0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;

    public /* synthetic */ zo0(Collator collator, byte b) {
        this.a = b;
        this.b = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str;
        byte b = this.a;
        Collator collator = this.b;
        switch (b) {
            case 0:
                return collator.compare((String) obj, (String) obj2);
            case 1:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                char charAt = str2.charAt(0);
                char charAt2 = str3.charAt(0);
                if (charAt == '#') {
                    return 1;
                }
                if (charAt2 != '#') {
                    return collator.compare(str2, str3);
                }
                return -1;
            case 2:
                tu2 tu2Var = (tu2) obj;
                tu2 tu2Var2 = (tu2) obj2;
                String str4 = tu2Var.i;
                if (str4.length() == 0) {
                    str4 = tu2Var.j;
                }
                String str5 = tu2Var2.i;
                if (str5.length() == 0) {
                    str5 = tu2Var2.j;
                }
                return collator.compare(str4, str5);
            case 3:
                String str6 = "";
                if (obj instanceof w8d) {
                    w8d w8dVar = (w8d) obj;
                    str = wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                } else if (obj instanceof tu2) {
                    tu2 tu2Var3 = (tu2) obj;
                    w8d w8dVar2 = tu2Var3.m;
                    str = w8dVar2 != null ? wu2.m(0, w8dVar2.first_name, w8dVar2.last_name) : wu2.m(0, tu2Var3.i, tu2Var3.j);
                } else {
                    str = "";
                }
                if (obj2 instanceof w8d) {
                    w8d w8dVar3 = (w8d) obj2;
                    str6 = wu2.m(0, w8dVar3.first_name, w8dVar3.last_name);
                } else if (obj2 instanceof tu2) {
                    tu2 tu2Var4 = (tu2) obj2;
                    w8d w8dVar4 = tu2Var4.m;
                    str6 = w8dVar4 != null ? wu2.m(0, w8dVar4.first_name, w8dVar4.last_name) : wu2.m(0, tu2Var4.i, tu2Var4.j);
                }
                return collator.compare(str, str6);
            case 4:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                char charAt3 = str7.charAt(0);
                char charAt4 = str8.charAt(0);
                if (charAt3 == '#') {
                    return 1;
                }
                if (charAt4 != '#') {
                    return collator.compare(str7, str8);
                }
                return -1;
            case 5:
                String str9 = (String) obj;
                String str10 = (String) obj2;
                char charAt5 = str9.charAt(0);
                char charAt6 = str10.charAt(0);
                if (charAt5 == '#') {
                    return 1;
                }
                if (charAt6 != '#') {
                    return collator.compare(str9, str10);
                }
                return -1;
            default:
                String str11 = (String) obj;
                String str12 = (String) obj2;
                char charAt7 = str11.charAt(0);
                char charAt8 = str12.charAt(0);
                if (charAt7 == '#') {
                    return 1;
                }
                if (charAt8 != '#') {
                    return collator.compare(str11, str12);
                }
                return -1;
        }
    }
}
