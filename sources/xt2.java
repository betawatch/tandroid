// default package

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xt2 implements yu3 {
    public final /* synthetic */ byte a;
    public String b;

    public xt2(String str) {
        this.a = (byte) 2;
        str.getClass();
        this.b = str;
    }

    public static xt2 d(h48 h48Var) {
        String str;
        h48Var.O(2);
        int A = h48Var.A();
        int i = A >> 1;
        byte b = 1;
        int A2 = ((A & 1) << 5) | ((h48Var.A() >> 3) & 31);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(A2 < 10 ? ".0" : ".");
        sb.append(A2);
        return new xt2(sb.toString(), b);
    }

    public static CharSequence e(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // yu3
    public final int a(int i) {
        return -1;
    }

    @Override // yu3
    public final boolean b(int i) {
        return false;
    }

    public final void c(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(e(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(e(it.next()));
                }
            }
        } catch (IOException e) {
            xi7.j(e);
        }
    }

    @Override // yu3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // yu3
    public final int length() {
        return this.b.length();
    }

    @Override // yu3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return this.b;
            case 4:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ xt2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
