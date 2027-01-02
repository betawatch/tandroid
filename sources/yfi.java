// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yfi {
    public final String a;
    public final String b;
    public final boolean c;

    public yfi(String str, String str2, boolean z) {
        c7i.f(str);
        this.a = str;
        c7i.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yfi)) {
            return false;
        }
        yfi yfiVar = (yfi) obj;
        return y5i.a(this.a, yfiVar.a) && y5i.a(this.b, yfiVar.b) && y5i.a(null, null) && this.c == yfiVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        c7i.h(null);
        throw null;
    }
}
