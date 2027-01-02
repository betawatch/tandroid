// default package

import j$.util.Objects;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vla {
    public final long a;
    public final long b;
    public final int c;

    public vla(long j, int i, long j2) {
        d7i.f(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vla.class == obj.getClass()) {
            vla vlaVar = (vla) obj;
            if (this.a == vlaVar.a && this.b == vlaVar.b && this.c == vlaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ojf.a;
        Locale locale = Locale.US;
        StringBuilder o = qm8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
