// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wz4 {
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
            String str2 = lbf.a;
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
    public final void b(on7 on7Var) {
        mn7 mn7Var;
        on7Var.getClass();
        dv5 p = fv5.p();
        mn7[] mn7VarArr = on7Var.a;
        int length = mn7VarArr.length;
        int i = 0;
        while (true) {
            mn7 mn7Var2 = null;
            if (i >= length) {
                break;
            }
            mn7 mn7Var3 = mn7VarArr[i];
            if (ap2.class.isAssignableFrom(mn7Var3.getClass())) {
                mn7 mn7Var4 = (mn7) ap2.class.cast(mn7Var3);
                if (((ap2) mn7Var4).c.equals("iTunSMPB")) {
                    mn7Var2 = mn7Var4;
                }
            }
            if (mn7Var2 != null) {
                p.c(mn7Var2);
            }
            i++;
        }
        yr4 listIterator = p.g().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((ap2) listIterator.next()).d)) {
                return;
            }
        }
        c20 c20Var = new c20((byte) 5);
        dv5 p2 = fv5.p();
        for (mn7 mn7Var5 : on7Var.a) {
            if (ry5.class.isAssignableFrom(mn7Var5.getClass())) {
                mn7Var = (mn7) ry5.class.cast(mn7Var5);
            }
            mn7Var = null;
            if (mn7Var != null) {
                p2.c(mn7Var);
            }
        }
        yr4 listIterator2 = p2.g().listIterator(0);
        while (listIterator2.hasNext() && !a(((ry5) listIterator2.next()).d)) {
        }
    }
}
