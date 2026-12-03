// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xa1 {
    public ArrayList a;
    public String b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    public final String a(String str) {
        String str2;
        String str3;
        String str4;
        String str5 = null;
        if (str.startsWith(this.b)) {
            str4 = this.b;
            str3 = str.substring(str4.length());
        } else {
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    str2 = null;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                str2 = (String) obj;
                if (str.startsWith(str2)) {
                    break;
                }
            }
            if (str2 != null) {
                str3 = str.substring(str2.length());
                str4 = null;
                str5 = str2;
            } else {
                str3 = str;
                str4 = null;
            }
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            String a = ((hx9) obj2).a(str3, str4, str5, true);
            if (a != null) {
                return a;
            }
        }
        ArrayList arrayList3 = this.e;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            String a2 = ((hx9) obj3).a(str3, str4, str5, false);
            if (a2 != null) {
                return a2;
            }
        }
        return (str4 == null || str3.length() == 0) ? str : en4.x(str4, " ", str3);
    }
}
