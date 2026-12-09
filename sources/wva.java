// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wva {
    public final long a;
    public final long b;
    public final int c;

    public wva(long j, int i, long j2) {
        p5f.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wva.class == obj.getClass()) {
            wva wvaVar = (wva) obj;
            if (this.a == wvaVar.a && this.b == wvaVar.b && this.c == wvaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = wkc.a;
        Locale locale = Locale.US;
        StringBuilder o = js8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
