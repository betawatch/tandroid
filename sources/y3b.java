// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4b b;

    public /* synthetic */ y3b(e4b e4bVar, byte b) {
        this.a = b;
        this.b = e4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e4b e4bVar = this.b;
        switch (b) {
            case 0:
                e4bVar.b();
                break;
            case 1:
                p4b p4bVar = e4bVar.a;
                if (!e4bVar.u) {
                    e4bVar.v = false;
                    if (e4bVar.o) {
                        e4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - e4bVar.m) / 1000.0f, 0.25f);
                        float f = e4bVar.n + min;
                        e4bVar.n = f;
                        float f2 = e4bVar.j.f(f > bm.U1(0.1f, 1.0f, e4bVar.t), min);
                        float f3 = e4bVar.k.f(e4bVar.n > bm.U1(0.1f, 1.0f, e4bVar.t), min);
                        float f4 = e4bVar.i.f(e4bVar.j.b(0.5f), min);
                        float f5 = e4bVar.h.f(e4bVar.j.b(0.5f) && e4bVar.i.b(0.5f), min);
                        e4bVar.m = currentTimeMillis;
                        if (e4bVar.j.c() && e4bVar.i.c() && e4bVar.h.c() && !e4bVar.p) {
                            e4bVar.p = true;
                            bm.f3(new y3b(e4bVar, (byte) 2));
                        }
                        if (e4bVar.j.c() && e4bVar.i.c() && e4bVar.h.b(0.25f) && !e4bVar.q) {
                            e4bVar.q = true;
                            bm.f3(new y3b(e4bVar, (byte) 3));
                        }
                        j4b j4bVar = e4bVar.b;
                        if (j4bVar != null) {
                            a4b a4bVar = e4bVar.h;
                            z3b z3bVar = a4bVar.b;
                            float f6 = a4bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            z3b z3bVar2 = a4bVar.i;
                            boolean z = z3bVar == z3bVar2;
                            z3b z3bVar3 = a4bVar.c;
                            boolean z2 = z3bVar3 == z3bVar2;
                            z3b z3bVar4 = a4bVar.d;
                            j4bVar.a(z3bVar, f7, z, z3bVar3, f6, z2, z3bVar4, f6 + 1.0f, z3bVar4 == z3bVar2);
                        }
                        j4b j4bVar2 = e4bVar.c;
                        if (j4bVar2 != null) {
                            a4b a4bVar2 = e4bVar.i;
                            z3b z3bVar5 = a4bVar2.b;
                            float f8 = a4bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            z3b z3bVar6 = a4bVar2.i;
                            boolean z3 = z3bVar5 == z3bVar6;
                            z3b z3bVar7 = a4bVar2.c;
                            boolean z4 = z3bVar7 == z3bVar6;
                            z3b z3bVar8 = a4bVar2.d;
                            j4bVar2.a(z3bVar5, f9, z3, z3bVar7, f8, z4, z3bVar8, f8 + 1.0f, z3bVar8 == z3bVar6);
                        }
                        j4b j4bVar3 = e4bVar.d;
                        if (j4bVar3 != null) {
                            a4b a4bVar3 = e4bVar.k;
                            z3b z3bVar9 = a4bVar3.b;
                            float f10 = a4bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            z3b z3bVar10 = a4bVar3.i;
                            boolean z5 = z3bVar9 == z3bVar10;
                            z3b z3bVar11 = a4bVar3.c;
                            boolean z6 = z3bVar11 == z3bVar10;
                            z3b z3bVar12 = a4bVar3.d;
                            j4bVar3.a(z3bVar9, f11, z5, z3bVar11, f10, z6, z3bVar12, f10 + 1.0f, z3bVar12 == z3bVar10);
                        }
                        p4bVar.g(0, ((d4b) e4bVar.i.c).c, true);
                        h4b h4bVar = p4bVar.c;
                        a4b a4bVar4 = e4bVar.h;
                        z3b z3bVar13 = a4bVar4.b;
                        c4b c4bVar = (c4b) z3bVar13;
                        float f12 = a4bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        z3b z3bVar14 = a4bVar4.i;
                        boolean z7 = z3bVar13 == z3bVar14;
                        z3b z3bVar15 = a4bVar4.c;
                        c4b c4bVar2 = (c4b) z3bVar15;
                        boolean z8 = z3bVar15 == z3bVar14;
                        z3b z3bVar16 = a4bVar4.d;
                        c4b c4bVar3 = (c4b) z3bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = z3bVar16 == z3bVar14;
                        a4b a4bVar5 = e4bVar.j;
                        b4b b4bVar = (b4b) a4bVar5.b;
                        float f15 = a4bVar5.e - f2;
                        b4b b4bVar2 = (b4b) a4bVar5.c;
                        b4b b4bVar3 = (b4b) a4bVar5.d;
                        h4bVar.a = c4bVar;
                        h4bVar.b = c4bVar2;
                        h4bVar.c = c4bVar3;
                        h4bVar.d = f13;
                        h4bVar.e = f12;
                        h4bVar.f = f14;
                        h4bVar.h = z7;
                        h4bVar.n = z8;
                        h4bVar.r = z9;
                        h4bVar.s = b4bVar;
                        h4bVar.w = b4bVar2;
                        h4bVar.x = b4bVar3;
                        h4bVar.y = f15 - 1.0f;
                        h4bVar.E = f15;
                        h4bVar.F = f15 + 1.0f;
                        h4bVar.invalidate();
                        e4bVar.u = false;
                        e4bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                e4bVar.o = false;
                e4bVar.a.c.c();
                b1b b1bVar = e4bVar.r;
                if (b1bVar != null) {
                    b1bVar.run();
                    break;
                }
                break;
            default:
                b1b b1bVar2 = e4bVar.s;
                if (b1bVar2 != null) {
                    b1bVar2.run();
                    break;
                }
                break;
        }
    }
}
