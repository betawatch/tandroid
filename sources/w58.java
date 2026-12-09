// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class w58 extends y1 {
    public final v58 a = new v58();
    public final cc6 b = new cc6();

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
        cc6 cc6Var = this.b;
        StringBuilder sb = cc6Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = js8.F(cc6Var.a);
            if (F == 0) {
                int c = w4f.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    cc6Var.a = 2;
                    cc6Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        cc6Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = y1f.b(i2, charSequence);
                if (b != -1) {
                    cc6Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        cc6Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && cc6Var.d.length() <= 999) {
                        String sb2 = cc6Var.d.toString();
                        Pattern pattern = e74.a;
                        String replaceAll = e74.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            cc6Var.e = replaceAll;
                            cc6Var.a = 3;
                            i2 = w4f.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = w4f.c(i2, charSequence.length(), charSequence);
                int a = y1f.a(c2, charSequence);
                if (a != -1) {
                    cc6Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = w4f.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        cc6Var.i = true;
                        sb.setLength(0);
                    }
                    cc6Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = w4f.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    cc6Var.a = 1;
                } else {
                    cc6Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        cc6Var.g = charAt;
                    } else if (charAt == '(') {
                        cc6Var.g = ')';
                    }
                    if (cc6Var.g != 0) {
                        cc6Var.a = 5;
                        cc6Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            cc6Var.h.append('\n');
                        }
                    } else {
                        cc6Var.a();
                        cc6Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = y1f.d(charSequence, i2, cc6Var.g);
                if (b != -1) {
                    cc6Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        cc6Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = w4f.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            cc6Var.i = true;
                            cc6Var.a();
                            sb.setLength(0);
                            cc6Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                cc6Var.a = 6;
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
    public final ql0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(gv5 gv5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            gv5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final qm2 h(xr3 xr3Var) {
        if (xr3Var.h) {
            return null;
        }
        return qm2.a(xr3Var.b);
    }
}
