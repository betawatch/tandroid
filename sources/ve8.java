// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ve8 extends x1 {
    public final ue8 a = new ue8();
    public final pj6 b = new pj6();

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
        pj6 pj6Var = this.b;
        StringBuilder sb = pj6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = j19.F(pj6Var.a);
            if (F == 0) {
                int c = ckf.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    pj6Var.a = 2;
                    pj6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        pj6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = bhf.b(i2, charSequence);
                if (b != -1) {
                    pj6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        pj6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && pj6Var.d.length() <= 999) {
                        String sb2 = pj6Var.d.toString();
                        Pattern pattern = wb4.a;
                        String replaceAll = wb4.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            pj6Var.e = replaceAll;
                            pj6Var.a = 3;
                            i2 = ckf.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = ckf.c(i2, charSequence.length(), charSequence);
                int a = bhf.a(c2, charSequence);
                if (a != -1) {
                    pj6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = ckf.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        pj6Var.i = true;
                        sb.setLength(0);
                    }
                    pj6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = ckf.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    pj6Var.a = 1;
                } else {
                    pj6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        pj6Var.g = charAt;
                    } else if (charAt == '(') {
                        pj6Var.g = ')';
                    }
                    if (pj6Var.g != 0) {
                        pj6Var.a = 5;
                        pj6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            pj6Var.h.append('\n');
                        }
                    } else {
                        pj6Var.a();
                        pj6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = bhf.d(charSequence, i2, pj6Var.g);
                if (b != -1) {
                    pj6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        pj6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = ckf.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            pj6Var.i = true;
                            pj6Var.a();
                            sb.setLength(0);
                            pj6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                pj6Var.a = 6;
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
    public final in0 e() {
        return this.a;
    }

    @Override // x1
    public final void g(h26 h26Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            h26Var.a(sb.toString(), this.a);
        }
    }

    @Override // x1
    public final hp2 h(iw3 iw3Var) {
        if (iw3Var.h) {
            return null;
        }
        return hp2.a(iw3Var.b);
    }
}
