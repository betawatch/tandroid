// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d4b b;

    public /* synthetic */ x3b(d4b d4bVar, byte b) {
        this.a = b;
        this.b = d4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d4b d4bVar = this.b;
        switch (b) {
            case 0:
                d4bVar.b();
                break;
            case 1:
                o4b o4bVar = d4bVar.a;
                if (!d4bVar.u) {
                    d4bVar.v = false;
                    if (d4bVar.o) {
                        d4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - d4bVar.m) / 1000.0f, 0.25f);
                        float f = d4bVar.n + min;
                        d4bVar.n = f;
                        float f2 = d4bVar.j.f(f > bm.U1(0.1f, 1.0f, d4bVar.t), min);
                        float f3 = d4bVar.k.f(d4bVar.n > bm.U1(0.1f, 1.0f, d4bVar.t), min);
                        float f4 = d4bVar.i.f(d4bVar.j.b(0.5f), min);
                        float f5 = d4bVar.h.f(d4bVar.j.b(0.5f) && d4bVar.i.b(0.5f), min);
                        d4bVar.m = currentTimeMillis;
                        if (d4bVar.j.c() && d4bVar.i.c() && d4bVar.h.c() && !d4bVar.p) {
                            d4bVar.p = true;
                            bm.f3(new x3b(d4bVar, (byte) 2));
                        }
                        if (d4bVar.j.c() && d4bVar.i.c() && d4bVar.h.b(0.25f) && !d4bVar.q) {
                            d4bVar.q = true;
                            bm.f3(new x3b(d4bVar, (byte) 3));
                        }
                        i4b i4bVar = d4bVar.b;
                        if (i4bVar != null) {
                            z3b z3bVar = d4bVar.h;
                            y3b y3bVar = z3bVar.b;
                            float f6 = z3bVar.e - f5;
                            float f7 = f6 - 1.0f;
                            y3b y3bVar2 = z3bVar.i;
                            boolean z = y3bVar == y3bVar2;
                            y3b y3bVar3 = z3bVar.c;
                            boolean z2 = y3bVar3 == y3bVar2;
                            y3b y3bVar4 = z3bVar.d;
                            i4bVar.a(y3bVar, f7, z, y3bVar3, f6, z2, y3bVar4, f6 + 1.0f, y3bVar4 == y3bVar2);
                        }
                        i4b i4bVar2 = d4bVar.c;
                        if (i4bVar2 != null) {
                            z3b z3bVar2 = d4bVar.i;
                            y3b y3bVar5 = z3bVar2.b;
                            float f8 = z3bVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            y3b y3bVar6 = z3bVar2.i;
                            boolean z3 = y3bVar5 == y3bVar6;
                            y3b y3bVar7 = z3bVar2.c;
                            boolean z4 = y3bVar7 == y3bVar6;
                            y3b y3bVar8 = z3bVar2.d;
                            i4bVar2.a(y3bVar5, f9, z3, y3bVar7, f8, z4, y3bVar8, f8 + 1.0f, y3bVar8 == y3bVar6);
                        }
                        i4b i4bVar3 = d4bVar.d;
                        if (i4bVar3 != null) {
                            z3b z3bVar3 = d4bVar.k;
                            y3b y3bVar9 = z3bVar3.b;
                            float f10 = z3bVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            y3b y3bVar10 = z3bVar3.i;
                            boolean z5 = y3bVar9 == y3bVar10;
                            y3b y3bVar11 = z3bVar3.c;
                            boolean z6 = y3bVar11 == y3bVar10;
                            y3b y3bVar12 = z3bVar3.d;
                            i4bVar3.a(y3bVar9, f11, z5, y3bVar11, f10, z6, y3bVar12, f10 + 1.0f, y3bVar12 == y3bVar10);
                        }
                        o4bVar.g(0, ((c4b) d4bVar.i.c).c, true);
                        g4b g4bVar = o4bVar.c;
                        z3b z3bVar4 = d4bVar.h;
                        y3b y3bVar13 = z3bVar4.b;
                        b4b b4bVar = (b4b) y3bVar13;
                        float f12 = z3bVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        y3b y3bVar14 = z3bVar4.i;
                        boolean z7 = y3bVar13 == y3bVar14;
                        y3b y3bVar15 = z3bVar4.c;
                        b4b b4bVar2 = (b4b) y3bVar15;
                        boolean z8 = y3bVar15 == y3bVar14;
                        y3b y3bVar16 = z3bVar4.d;
                        b4b b4bVar3 = (b4b) y3bVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = y3bVar16 == y3bVar14;
                        z3b z3bVar5 = d4bVar.j;
                        a4b a4bVar = (a4b) z3bVar5.b;
                        float f15 = z3bVar5.e - f2;
                        a4b a4bVar2 = (a4b) z3bVar5.c;
                        a4b a4bVar3 = (a4b) z3bVar5.d;
                        g4bVar.a = b4bVar;
                        g4bVar.b = b4bVar2;
                        g4bVar.c = b4bVar3;
                        g4bVar.d = f13;
                        g4bVar.e = f12;
                        g4bVar.f = f14;
                        g4bVar.h = z7;
                        g4bVar.n = z8;
                        g4bVar.r = z9;
                        g4bVar.s = a4bVar;
                        g4bVar.w = a4bVar2;
                        g4bVar.x = a4bVar3;
                        g4bVar.y = f15 - 1.0f;
                        g4bVar.E = f15;
                        g4bVar.F = f15 + 1.0f;
                        g4bVar.invalidate();
                        d4bVar.u = false;
                        d4bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                d4bVar.o = false;
                d4bVar.a.c.c();
                a1b a1bVar = d4bVar.r;
                if (a1bVar != null) {
                    a1bVar.run();
                    break;
                }
                break;
            default:
                a1b a1bVar2 = d4bVar.s;
                if (a1bVar2 != null) {
                    a1bVar2.run();
                    break;
                }
                break;
        }
    }
}
