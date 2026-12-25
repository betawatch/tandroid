// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vd8 extends x1 {
    public final ud8 a = new ud8();
    public final nj6 b = new nj6();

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
        nj6 nj6Var = this.b;
        StringBuilder sb = nj6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = k09.F(nj6Var.a);
            if (F == 0) {
                int c = uif.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    nj6Var.a = 2;
                    nj6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        nj6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = tff.b(i2, charSequence);
                if (b != -1) {
                    nj6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        nj6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && nj6Var.d.length() <= 999) {
                        String sb2 = nj6Var.d.toString();
                        Pattern pattern = ub4.a;
                        String replaceAll = ub4.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            nj6Var.e = replaceAll;
                            nj6Var.a = 3;
                            i2 = uif.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = uif.c(i2, charSequence.length(), charSequence);
                int a = tff.a(c2, charSequence);
                if (a != -1) {
                    nj6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = uif.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        nj6Var.i = true;
                        sb.setLength(0);
                    }
                    nj6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = uif.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    nj6Var.a = 1;
                } else {
                    nj6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        nj6Var.g = charAt;
                    } else if (charAt == '(') {
                        nj6Var.g = ')';
                    }
                    if (nj6Var.g != 0) {
                        nj6Var.a = 5;
                        nj6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            nj6Var.h.append('\n');
                        }
                    } else {
                        nj6Var.a();
                        nj6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = tff.d(charSequence, i2, nj6Var.g);
                if (b != -1) {
                    nj6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        nj6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = uif.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            nj6Var.i = true;
                            nj6Var.a();
                            sb.setLength(0);
                            nj6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                nj6Var.a = 6;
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
    public final hn0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(d26 d26Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            d26Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final fp2 h(gw3 gw3Var) {
        if (gw3Var.h) {
            return null;
        }
        return fp2.a(gw3Var.b);
    }
}
