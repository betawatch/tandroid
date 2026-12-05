// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vx4 {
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
            String str2 = wjc.a;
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
    public final void b(lk7 lk7Var) {
        jk7 jk7Var;
        lk7Var.getClass();
        os5 p = rs5.p();
        jk7[] jk7VarArr = lk7Var.a;
        int length = jk7VarArr.length;
        int i = 0;
        while (true) {
            jk7 jk7Var2 = null;
            if (i >= length) {
                break;
            }
            jk7 jk7Var3 = jk7VarArr[i];
            if (uo2.class.isAssignableFrom(jk7Var3.getClass())) {
                jk7 jk7Var4 = (jk7) uo2.class.cast(jk7Var3);
                if (((uo2) jk7Var4).c.equals("iTunSMPB")) {
                    jk7Var2 = jk7Var4;
                }
            }
            if (jk7Var2 != null) {
                p.c(jk7Var2);
            }
            i++;
        }
        ps5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((uo2) listIterator.next()).d)) {
                return;
            }
        }
        md3 md3Var = new md3((byte) 2);
        os5 p2 = rs5.p();
        for (jk7 jk7Var5 : lk7Var.a) {
            if (uv5.class.isAssignableFrom(jk7Var5.getClass())) {
                jk7Var = (jk7) uv5.class.cast(jk7Var5);
            }
            jk7Var = null;
            if (jk7Var != null) {
                p2.c(jk7Var);
            }
        }
        ps5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((uv5) listIterator2.next()).d)) {
        }
    }
}
