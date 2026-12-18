// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x25 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = ovc.a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.a = parseInt;
            this.b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r0.apply(r6) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(es7 es7Var) {
        cs7 cs7Var;
        es7Var.getClass();
        sz5 p = uz5.p();
        cs7[] cs7VarArr = es7Var.a;
        int length = cs7VarArr.length;
        int i = 0;
        while (true) {
            cs7 cs7Var2 = null;
            if (i >= length) {
                break;
            }
            cs7 cs7Var3 = cs7VarArr[i];
            if (tq2.class.isAssignableFrom(cs7Var3.getClass())) {
                cs7 cs7Var4 = (cs7) tq2.class.cast(cs7Var3);
                if (((tq2) cs7Var4).c.equals("iTunSMPB")) {
                    cs7Var2 = cs7Var4;
                }
            }
            if (cs7Var2 != null) {
                p.c(cs7Var2);
            }
            i++;
        }
        xu4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((tq2) listIterator.next()).d)) {
                return;
            }
        }
        t10 t10Var = new t10((byte) 5);
        sz5 p2 = uz5.p();
        for (cs7 cs7Var5 : es7Var.a) {
            if (f36.class.isAssignableFrom(cs7Var5.getClass())) {
                cs7Var = (cs7) f36.class.cast(cs7Var5);
            }
            cs7Var = null;
            if (cs7Var != null) {
                p2.c(cs7Var);
            }
        }
        xu4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((f36) listIterator2.next()).d)) {
        }
    }
}
