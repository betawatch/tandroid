// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ywa {
    public final long a;
    public final long b;
    public final int c;

    public ywa(long j, int i, long j2) {
        a7f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ywa.class == obj.getClass()) {
            ywa ywaVar = (ywa) obj;
            if (this.a == ywaVar.a && this.b == ywaVar.b && this.c == ywaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = gmc.a;
        Locale locale = Locale.US;
        StringBuilder o = zs8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
