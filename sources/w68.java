// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w68 extends x1 {
    public final v68 a = new v68();
    public final ed6 b = new ed6();

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fe, code lost:
    
        if (r3 != r4) goto L55;
     */
    @Override // x1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence) {
        int b;
        int i;
        ed6 ed6Var = this.b;
        StringBuilder sb = ed6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = vs8.F(ed6Var.a);
            if (F == 0) {
                int c = juh.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    ed6Var.a = 2;
                    ed6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        ed6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = yqh.b(i2, charSequence);
                if (b != -1) {
                    ed6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        ed6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && ed6Var.d.length() <= 999) {
                        String sb2 = ed6Var.d.toString();
                        Pattern pattern = a84.a;
                        String replaceAll = a84.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            ed6Var.e = replaceAll;
                            ed6Var.a = 3;
                            i2 = juh.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = juh.c(i2, charSequence.length(), charSequence);
                int a = yqh.a(c2, charSequence);
                if (a != -1) {
                    ed6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = juh.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        ed6Var.i = true;
                        sb.setLength(0);
                    }
                    ed6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = juh.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    ed6Var.a = 1;
                } else {
                    ed6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        ed6Var.g = charAt;
                    } else if (charAt == '(') {
                        ed6Var.g = ')';
                    }
                    if (ed6Var.g != 0) {
                        ed6Var.a = 5;
                        ed6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            ed6Var.h.append('\n');
                        }
                    } else {
                        ed6Var.a();
                        ed6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = yqh.d(charSequence, i2, ed6Var.g);
                if (b != -1) {
                    ed6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        ed6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = juh.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            ed6Var.i = true;
                            ed6Var.a();
                            sb.setLength(0);
                            ed6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                ed6Var.a = 6;
                return;
            }
        }
    }

    @Override // x1
    public final boolean c() {
        return true;
    }

    @Override // x1
    public final void d() {
        if (this.b.b.length() == 0) {
            this.a.g();
        }
    }

    @Override // x1
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(jw5 jw5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            jw5Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final km2 h(bt3 bt3Var) {
        if (bt3Var.h) {
            return null;
        }
        return km2.a(bt3Var.b);
    }
}
