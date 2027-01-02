// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v7a implements u7a, z81 {
    public final u7a a;
    public final String b;
    public final Set c;

    public v7a(u7a u7aVar) {
        Set set;
        u7aVar.getClass();
        this.a = u7aVar;
        this.b = u7aVar.a() + '?';
        if (u7aVar instanceof z81) {
            set = ((z81) u7aVar).b();
        } else {
            HashSet hashSet = new HashSet(u7aVar.f());
            int f = u7aVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(u7aVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // u7a
    public final String a() {
        return this.b;
    }

    @Override // z81
    public final Set b() {
        return this.c;
    }

    @Override // u7a
    public final boolean c() {
        return true;
    }

    @Override // u7a
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // u7a
    public final lai e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v7a) {
            return mt5.a(this.a, ((v7a) obj).a);
        }
        return false;
    }

    @Override // u7a
    public final int f() {
        return this.a.f();
    }

    @Override // u7a
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // u7a
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // u7a
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // u7a
    public final u7a i(int i) {
        return this.a.i(i);
    }

    @Override // u7a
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
