// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wy4 {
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
            String str2 = smc.a;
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
    public final void b(nm7 nm7Var) {
        lm7 lm7Var;
        nm7Var.getClass();
        yu5 p = bv5.p();
        lm7[] lm7VarArr = nm7Var.a;
        int length = lm7VarArr.length;
        int i = 0;
        while (true) {
            lm7 lm7Var2 = null;
            if (i >= length) {
                break;
            }
            lm7 lm7Var3 = lm7VarArr[i];
            if (pp2.class.isAssignableFrom(lm7Var3.getClass())) {
                lm7 lm7Var4 = (lm7) pp2.class.cast(lm7Var3);
                if (((pp2) lm7Var4).c.equals("iTunSMPB")) {
                    lm7Var2 = lm7Var4;
                }
            }
            if (lm7Var2 != null) {
                p.c(lm7Var2);
            }
            i++;
        }
        zu5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((pp2) listIterator.next()).d)) {
                return;
            }
        }
        je3 je3Var = new je3((byte) 2);
        yu5 p2 = bv5.p();
        for (lm7 lm7Var5 : nm7Var.a) {
            if (cy5.class.isAssignableFrom(lm7Var5.getClass())) {
                lm7Var = (lm7) cy5.class.cast(lm7Var5);
            }
            lm7Var = null;
            if (lm7Var != null) {
                p2.c(lm7Var);
            }
        }
        zu5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((cy5) listIterator2.next()).d)) {
        }
    }
}
