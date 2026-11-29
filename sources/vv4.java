// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vv4 {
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
            String str2 = ifc.a;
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
    public final void b(yh7 yh7Var) {
        wh7 wh7Var;
        yh7Var.getClass();
        hq5 p = kq5.p();
        wh7[] wh7VarArr = yh7Var.a;
        int length = wh7VarArr.length;
        int i = 0;
        while (true) {
            wh7 wh7Var2 = null;
            if (i >= length) {
                break;
            }
            wh7 wh7Var3 = wh7VarArr[i];
            if (ko2.class.isAssignableFrom(wh7Var3.getClass())) {
                wh7 wh7Var4 = (wh7) ko2.class.cast(wh7Var3);
                if (((ko2) wh7Var4).c.equals("iTunSMPB")) {
                    wh7Var2 = wh7Var4;
                }
            }
            if (wh7Var2 != null) {
                p.c(wh7Var2);
            }
            i++;
        }
        iq5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((ko2) listIterator.next()).d)) {
                return;
            }
        }
        vc3 vc3Var = new vc3((byte) 2);
        hq5 p2 = kq5.p();
        for (wh7 wh7Var5 : yh7Var.a) {
            if (lt5.class.isAssignableFrom(wh7Var5.getClass())) {
                wh7Var = (wh7) lt5.class.cast(wh7Var5);
            }
            wh7Var = null;
            if (wh7Var != null) {
                p2.c(wh7Var);
            }
        }
        iq5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((lt5) listIterator2.next()).d)) {
        }
    }
}
