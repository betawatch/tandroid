// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y6b implements ot7 {
    public final ArrayList a;

    public y6b(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((x6b) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((x6b) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((x6b) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        alf.f(!z);
    }

    @Override // ot7
    public final ix4 a() {
        return null;
    }

    @Override // ot7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y6b.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((y6b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // ot7
    public final void b(y67 y67Var) {
    }
}
