// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zua {
    public final long a;
    public final long b;
    public final int c;

    public zua(long j, int i, long j2) {
        u4f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zua.class == obj.getClass()) {
            zua zuaVar = (zua) obj;
            if (this.a == zuaVar.a && this.b == zuaVar.b && this.c == zuaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = dkc.a;
        Locale locale = Locale.US;
        StringBuilder o = er8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
