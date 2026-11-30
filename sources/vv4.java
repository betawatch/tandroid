// default package

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
            String str2 = egc.a;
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
    public final void b(fi7 fi7Var) {
        di7 di7Var;
        fi7Var.getClass();
        pq5 p = sq5.p();
        di7[] di7VarArr = fi7Var.a;
        int length = di7VarArr.length;
        int i = 0;
        while (true) {
            di7 di7Var2 = null;
            if (i >= length) {
                break;
            }
            di7 di7Var3 = di7VarArr[i];
            if (on2.class.isAssignableFrom(di7Var3.getClass())) {
                di7 di7Var4 = (di7) on2.class.cast(di7Var3);
                if (((on2) di7Var4).c.equals("iTunSMPB")) {
                    di7Var2 = di7Var4;
                }
            }
            if (di7Var2 != null) {
                p.c(di7Var2);
            }
            i++;
        }
        qq5 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((on2) listIterator.next()).d)) {
                return;
            }
        }
        zb3 zb3Var = new zb3((byte) 2);
        pq5 p2 = sq5.p();
        for (di7 di7Var5 : fi7Var.a) {
            if (tt5.class.isAssignableFrom(di7Var5.getClass())) {
                di7Var = (di7) tt5.class.cast(di7Var5);
            }
            di7Var = null;
            if (di7Var != null) {
                p2.c(di7Var);
            }
        }
        qq5 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((tt5) listIterator2.next()).d)) {
        }
    }
}
