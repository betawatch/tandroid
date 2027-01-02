// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wla implements rg7 {
    public final ArrayList a;

    public wla(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((vla) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((vla) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((vla) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        d7i.f(!z);
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wla.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((wla) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
