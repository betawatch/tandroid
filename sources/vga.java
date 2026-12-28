// default package

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vga implements uga, q91 {
    public final uga a;
    public final String b;
    public final Set c;

    public vga(uga ugaVar) {
        Set set;
        ugaVar.getClass();
        this.a = ugaVar;
        this.b = ugaVar.a() + '?';
        if (ugaVar instanceof q91) {
            set = ((q91) ugaVar).b();
        } else {
            HashSet hashSet = new HashSet(ugaVar.f());
            int f = ugaVar.f();
            for (int i = 0; i < f; i++) {
                hashSet.add(ugaVar.g(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // uga
    public final String a() {
        return this.b;
    }

    @Override // q91
    public final Set b() {
        return this.c;
    }

    @Override // uga
    public final boolean c() {
        return true;
    }

    @Override // uga
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // uga
    public final gxh e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vga) {
            return uy5.a(this.a, ((vga) obj).a);
        }
        return false;
    }

    @Override // uga
    public final int f() {
        return this.a.f();
    }

    @Override // uga
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // uga
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // uga
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // uga
    public final uga i(int i) {
        return this.a.i(i);
    }

    @Override // uga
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
