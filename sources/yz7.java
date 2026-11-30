// default package

import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yz7 extends y1 {
    public final xz7 a = new xz7();
    public final m76 b = new m76();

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
        m76 m76Var = this.b;
        StringBuilder sb = m76Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int F = km8.F(m76Var.a);
            if (F == 0) {
                int c = eye.c(i2, charSequence.length(), charSequence);
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    m76Var.a = 2;
                    m76Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        m76Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (F == 1) {
                b = hve.b(i2, charSequence);
                if (b != -1) {
                    m76Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        m76Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && m76Var.d.length() <= 999) {
                        String sb2 = m76Var.d.toString();
                        Pattern pattern = d54.a;
                        String replaceAll = d54.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            m76Var.e = replaceAll;
                            m76Var.a = 3;
                            i2 = eye.c(b + 2, charSequence.length(), charSequence);
                        }
                    }
                }
                i2 = -1;
            } else if (F == 2) {
                int c2 = eye.c(i2, charSequence.length(), charSequence);
                int a = hve.a(c2, charSequence);
                if (a != -1) {
                    m76Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = eye.c(a, charSequence.length(), charSequence);
                    if (i2 >= charSequence.length()) {
                        m76Var.i = true;
                        sb.setLength(0);
                    }
                    m76Var.a = 4;
                }
                i2 = -1;
            } else if (F == 3) {
                i2 = eye.c(i2, charSequence.length(), charSequence);
                if (i2 >= charSequence.length()) {
                    m76Var.a = 1;
                } else {
                    m76Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        m76Var.g = charAt;
                    } else if (charAt == '(') {
                        m76Var.g = ')';
                    }
                    if (m76Var.g != 0) {
                        m76Var.a = 5;
                        m76Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            m76Var.h.append('\n');
                        }
                    } else {
                        m76Var.a();
                        m76Var.a = 1;
                    }
                }
            } else if (F == 4) {
                b = hve.d(charSequence, i2, m76Var.g);
                if (b != -1) {
                    m76Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        m76Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = eye.c(b + 1, charSequence.length(), charSequence);
                        if (i2 == charSequence.length()) {
                            m76Var.i = true;
                            m76Var.a();
                            sb.setLength(0);
                            m76Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (F == 5) {
                return;
            }
            if (i2 == -1) {
                m76Var.a = 6;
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
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(sq5 sq5Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            sq5Var.a(sb.toString(), this.a);
        }
    }

    @Override // y1
    public final zk2 h(wp3 wp3Var) {
        if (wp3Var.h) {
            return null;
        }
        return zk2.a(wp3Var.b);
    }
}
