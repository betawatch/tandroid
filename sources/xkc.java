// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xkc extends gs5 {
    public final String b;
    public final String c;

    public xkc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xkc.class != obj.getClass()) {
            return false;
        }
        xkc xkcVar = (xkc) obj;
        return this.a.equals(xkcVar.a) && Objects.equals(this.b, xkcVar.b) && this.c.equals(xkcVar.c);
    }

    public final int hashCode() {
        int h = zu2.h(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((h + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // gs5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
