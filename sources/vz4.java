// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vz4 {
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
            String str2 = t7f.a;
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
    public final void b(jm7 jm7Var) {
        hm7 hm7Var;
        jm7Var.getClass();
        bv5 p = dv5.p();
        hm7[] hm7VarArr = jm7Var.a;
        int length = hm7VarArr.length;
        int i = 0;
        while (true) {
            hm7 hm7Var2 = null;
            if (i >= length) {
                break;
            }
            hm7 hm7Var3 = hm7VarArr[i];
            if (zo2.class.isAssignableFrom(hm7Var3.getClass())) {
                hm7 hm7Var4 = (hm7) zo2.class.cast(hm7Var3);
                if (((zo2) hm7Var4).c.equals("iTunSMPB")) {
                    hm7Var2 = hm7Var4;
                }
            }
            if (hm7Var2 != null) {
                p.c(hm7Var2);
            }
            i++;
        }
        xr4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((zo2) listIterator.next()).d)) {
                return;
            }
        }
        c20 c20Var = new c20((byte) 5);
        bv5 p2 = dv5.p();
        for (hm7 hm7Var5 : jm7Var.a) {
            if (qy5.class.isAssignableFrom(hm7Var5.getClass())) {
                hm7Var = (hm7) qy5.class.cast(hm7Var5);
            }
            hm7Var = null;
            if (hm7Var != null) {
                p2.c(hm7Var);
            }
        }
        xr4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((qy5) listIterator2.next()).d)) {
        }
    }
}
