// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wn5 {
    public final fs4 a;
    public final String b;
    public final String c;

    public wn5(fs4 fs4Var, String str, String str2) {
        es4 a = fs4Var.a();
        a.a = null;
        a.l = null;
        this.a = new fs4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn5)) {
            return false;
        }
        wn5 wn5Var = (wn5) obj;
        return this.a.equals(wn5Var.a) && Objects.equals(this.b, wn5Var.b) && Objects.equals(this.c, wn5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
