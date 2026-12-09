// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class y87 implements n94 {
    public final n94 a;
    public final fac b;

    public y87(n94 n94Var, fac facVar) {
        this.a = n94Var;
        this.b = facVar;
    }

    @Override // n94
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // n94
    public final void b(long j, long j2, long j3, List list, cs6[] cs6VarArr) {
        this.a.b(j, j2, j3, list, cs6VarArr);
    }

    @Override // n94
    public final fac c() {
        return this.b;
    }

    @Override // n94
    public final int d() {
        return this.a.d();
    }

    @Override // n94
    public final int e(ur4 ur4Var) {
        return this.a.u(this.b.a(ur4Var));
    }

    @Override // n94
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof y87)) {
            return this.b.equals(((y87) obj).b);
        }
        return false;
    }

    @Override // n94
    public final void f() {
        this.a.f();
    }

    @Override // n94
    public final boolean g(long j, pj2 pj2Var, List list) {
        return this.a.g(j, pj2Var, list);
    }

    @Override // n94
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // n94
    public final ur4 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // n94
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // n94
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // n94
    public final void l() {
        this.a.l();
    }

    @Override // n94
    public final int length() {
        return this.a.length();
    }

    @Override // n94
    public final int m() {
        return this.a.m();
    }

    @Override // n94
    public final ur4 n() {
        return this.b.d[this.a.m()];
    }

    @Override // n94
    public final int o() {
        return this.a.o();
    }

    @Override // n94
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // n94
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // n94
    public final Object r() {
        return this.a.r();
    }

    @Override // n94
    public final void s() {
        this.a.s();
    }

    @Override // n94
    public final void t() {
        this.a.t();
    }

    @Override // n94
    public final int u(int i) {
        return this.a.u(i);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y87) {
            return this.a.equals(((y87) obj).a);
        }
        return false;
    }
}
