// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zpa {
    public final long a;
    public final long b;
    public final int c;

    public zpa(long j, int i, long j2) {
        yye.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zpa.class == obj.getClass()) {
            zpa zpaVar = (zpa) obj;
            if (this.a == zpaVar.a && this.b == zpaVar.b && this.c == zpaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = xec.a;
        Locale locale = Locale.US;
        StringBuilder o = km8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
