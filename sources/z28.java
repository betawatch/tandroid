// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z28 extends y1 {
    public final y28 a = new y28();
    public final ga6 b = new ga6();

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fe, code lost:
    
        if (r3 != r4) goto L55;
     */
    @Override // y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence) {
        int b;
        int i;
        ga6 ga6Var = this.b;
        StringBuilder sb = ga6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = np8.F(ga6Var.a);
            if (F == 0) {
                int c = z1f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    ga6Var.a = 2;
                    ga6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        ga6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = gze.b(i2, charSequence);
                if (b != -1) {
                    ga6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        ga6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && ga6Var.d.length() <= 999) {
                        String sb2 = ga6Var.d.toString();
                        Pattern pattern = w64.a;
                        String replaceAll = w64.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            ga6Var.e = replaceAll;
                            ga6Var.a = 3;
                            i2 = z1f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = z1f.c(i2, charSequence.length(), charSequence);
                int a = gze.a(c2, charSequence);
                if (a != -1) {
                    ga6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = z1f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        ga6Var.i = true;
                        sb.setLength(0);
                    }
                    ga6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = z1f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    ga6Var.a = 1;
                } else {
                    ga6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        ga6Var.g = charAt;
                    } else if (charAt == '(') {
                        ga6Var.g = ')';
                    }
                    if (ga6Var.g != 0) {
                        ga6Var.a = 5;
                        ga6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            ga6Var.h.append('\n');
                        }
                    } else {
                        ga6Var.a();
                        ga6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = gze.d(charSequence, i2, ga6Var.g);
                if (b != -1) {
                    ga6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        ga6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = z1f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            ga6Var.i = true;
                            ga6Var.a();
                            sb.setLength(0);
                            ga6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                ga6Var.a = 6;
                return;
            }
        }
    }

    @Override // y1
    public final boolean c() {
        return true;
    }

    @Override // y1
    public final void d() {
        if (this.b.b.length() == 0) {
            this.a.g();
        }
    }

    @Override // y1
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(mt5 mt5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            mt5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.h) {
            return null;
        }
        return hm2.a(nr3Var.b);
    }
}
