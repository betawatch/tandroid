// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zpa implements ypa, ua1 {
    public final ypa a;
    public final String b;
    public final Set c;

    public zpa(ypa ypaVar) {
        Set set;
        ypaVar.getClass();
        this.a = ypaVar;
        this.b = ypaVar.a() + '?';
        if (ypaVar instanceof ua1) {
            set = ((ua1) ypaVar).b();
        } else {
            HashSet hashSet = new HashSet(ypaVar.f());
            int f = ypaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ypaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // ypa
    public final String a() {
        return this.b;
    }

    @Override // ua1
    public final Set b() {
        return this.c;
    }

    @Override // ypa
    public final boolean c() {
        return true;
    }

    @Override // ypa
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // ypa
    public final e5h e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zpa) {
            return g46.a(this.a, ((zpa) obj).a);
        }
        return false;
    }

    @Override // ypa
    public final int f() {
        return this.a.f();
    }

    @Override // ypa
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // ypa
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // ypa
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // ypa
    public final ypa i(int i) {
        return this.a.i(i);
    }

    @Override // ypa
    public final boolean isInline() {
        return this.a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
