// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z5b implements at7 {
    public final ArrayList a;

    public z5b(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((y5b) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((y5b) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((y5b) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        tjf.f(!z);
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z5b.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((z5b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
