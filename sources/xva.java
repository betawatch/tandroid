// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xva implements vl7 {
    public final ArrayList a;

    public xva(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((wva) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((wva) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((wva) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        p5f.f(!z);
    }

    @Override // vl7
    public final ur4 a() {
        return null;
    }

    @Override // vl7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xva.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xva) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // vl7
    public final void b(ez6 ez6Var) {
    }
}
