// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z35 {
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
            String str2 = swc.a;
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
    public final void b(ct7 ct7Var) {
        at7 at7Var;
        ct7Var.getClass();
        v06 p = x06.p();
        at7[] at7VarArr = ct7Var.a;
        int length = at7VarArr.length;
        int i = 0;
        while (true) {
            at7 at7Var2 = null;
            if (i >= length) {
                break;
            }
            at7 at7Var3 = at7VarArr[i];
            if (ur2.class.isAssignableFrom(at7Var3.getClass())) {
                at7 at7Var4 = (at7) ur2.class.cast(at7Var3);
                if (((ur2) at7Var4).c.equals("iTunSMPB")) {
                    at7Var2 = at7Var4;
                }
            }
            if (at7Var2 != null) {
                p.c(at7Var2);
            }
            i++;
        }
        zv4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((ur2) listIterator.next()).d)) {
                return;
            }
        }
        t20 t20Var = new t20((byte) 5);
        v06 p2 = x06.p();
        for (at7 at7Var5 : ct7Var.a) {
            if (j46.class.isAssignableFrom(at7Var5.getClass())) {
                at7Var = (at7) j46.class.cast(at7Var5);
            }
            at7Var = null;
            if (at7Var != null) {
                p2.c(at7Var);
            }
        }
        zv4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((j46) listIterator2.next()).d)) {
        }
    }
}
