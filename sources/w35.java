// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w35 {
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
            String str2 = ghe.a;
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
    public final void b(mt7 mt7Var) {
        kt7 kt7Var;
        mt7Var.getClass();
        r06 p = t06.p();
        kt7[] kt7VarArr = mt7Var.a;
        int length = kt7VarArr.length;
        int i = 0;
        while (true) {
            kt7 kt7Var2 = null;
            if (i >= length) {
                break;
            }
            kt7 kt7Var3 = kt7VarArr[i];
            if (or2.class.isAssignableFrom(kt7Var3.getClass())) {
                kt7 kt7Var4 = (kt7) or2.class.cast(kt7Var3);
                if (((or2) kt7Var4).c.equals("iTunSMPB")) {
                    kt7Var2 = kt7Var4;
                }
            }
            if (kt7Var2 != null) {
                p.c(kt7Var2);
            }
            i++;
        }
        vv4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((or2) listIterator.next()).d)) {
                return;
            }
        }
        r20 r20Var = new r20((byte) 5);
        r06 p2 = t06.p();
        for (kt7 kt7Var5 : mt7Var.a) {
            if (e46.class.isAssignableFrom(kt7Var5.getClass())) {
                kt7Var = (kt7) e46.class.cast(kt7Var5);
            }
            kt7Var = null;
            if (kt7Var != null) {
                p2.c(kt7Var);
            }
        }
        vv4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((e46) listIterator2.next()).d)) {
        }
    }
}
