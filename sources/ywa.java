// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ywa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ exa b;

    public /* synthetic */ ywa(exa exaVar, byte b) {
        this.a = b;
        this.b = exaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        exa exaVar = this.b;
        switch (b) {
            case 0:
                exaVar.b();
                break;
            case 1:
                oxa oxaVar = exaVar.a;
                if (!exaVar.u) {
                    exaVar.v = false;
                    if (exaVar.o) {
                        exaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - exaVar.m) / 1000.0f, 0.25f);
                        float f = exaVar.n + min;
                        exaVar.n = f;
                        float f2 = exaVar.j.f(f > hm.R1(0.1f, 1.0f, exaVar.t), min);
                        float f3 = exaVar.k.f(exaVar.n > hm.R1(0.1f, 1.0f, exaVar.t), min);
                        float f4 = exaVar.i.f(exaVar.j.b(0.5f), min);
                        float f5 = exaVar.h.f(exaVar.j.b(0.5f) && exaVar.i.b(0.5f), min);
                        exaVar.m = currentTimeMillis;
                        if (exaVar.j.c() && exaVar.i.c() && exaVar.h.c() && !exaVar.p) {
                            exaVar.p = true;
                            hm.c3(new ywa(exaVar, (byte) 2));
                        }
                        if (exaVar.j.c() && exaVar.i.c() && exaVar.h.b(0.25f) && !exaVar.q) {
                            exaVar.q = true;
                            hm.c3(new ywa(exaVar, (byte) 3));
                        }
                        jxa jxaVar = exaVar.b;
                        if (jxaVar != null) {
                            axa axaVar = exaVar.h;
                            zwa zwaVar = axaVar.b;
                            float f6 = axaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            zwa zwaVar2 = axaVar.i;
                            boolean z = zwaVar == zwaVar2;
                            zwa zwaVar3 = axaVar.c;
                            boolean z2 = zwaVar3 == zwaVar2;
                            zwa zwaVar4 = axaVar.d;
                            jxaVar.a(zwaVar, f7, z, zwaVar3, f6, z2, zwaVar4, f6 + 1.0f, zwaVar4 == zwaVar2);
                        }
                        jxa jxaVar2 = exaVar.c;
                        if (jxaVar2 != null) {
                            axa axaVar2 = exaVar.i;
                            zwa zwaVar5 = axaVar2.b;
                            float f8 = axaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            zwa zwaVar6 = axaVar2.i;
                            boolean z3 = zwaVar5 == zwaVar6;
                            zwa zwaVar7 = axaVar2.c;
                            boolean z4 = zwaVar7 == zwaVar6;
                            zwa zwaVar8 = axaVar2.d;
                            jxaVar2.a(zwaVar5, f9, z3, zwaVar7, f8, z4, zwaVar8, f8 + 1.0f, zwaVar8 == zwaVar6);
                        }
                        jxa jxaVar3 = exaVar.d;
                        if (jxaVar3 != null) {
                            axa axaVar3 = exaVar.k;
                            zwa zwaVar9 = axaVar3.b;
                            float f10 = axaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            zwa zwaVar10 = axaVar3.i;
                            boolean z5 = zwaVar9 == zwaVar10;
                            zwa zwaVar11 = axaVar3.c;
                            boolean z6 = zwaVar11 == zwaVar10;
                            zwa zwaVar12 = axaVar3.d;
                            jxaVar3.a(zwaVar9, f11, z5, zwaVar11, f10, z6, zwaVar12, f10 + 1.0f, zwaVar12 == zwaVar10);
                        }
                        oxaVar.g(0, ((dxa) exaVar.i.c).c, true);
                        hxa hxaVar = oxaVar.c;
                        axa axaVar4 = exaVar.h;
                        zwa zwaVar13 = axaVar4.b;
                        cxa cxaVar = (cxa) zwaVar13;
                        float f12 = axaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        zwa zwaVar14 = axaVar4.i;
                        boolean z7 = zwaVar13 == zwaVar14;
                        zwa zwaVar15 = axaVar4.c;
                        cxa cxaVar2 = (cxa) zwaVar15;
                        boolean z8 = zwaVar15 == zwaVar14;
                        zwa zwaVar16 = axaVar4.d;
                        cxa cxaVar3 = (cxa) zwaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = zwaVar16 == zwaVar14;
                        axa axaVar5 = exaVar.j;
                        bxa bxaVar = (bxa) axaVar5.b;
                        float f15 = axaVar5.e - f2;
                        bxa bxaVar2 = (bxa) axaVar5.c;
                        bxa bxaVar3 = (bxa) axaVar5.d;
                        hxaVar.a = cxaVar;
                        hxaVar.b = cxaVar2;
                        hxaVar.c = cxaVar3;
                        hxaVar.d = f13;
                        hxaVar.e = f12;
                        hxaVar.f = f14;
                        hxaVar.h = z7;
                        hxaVar.n = z8;
                        hxaVar.r = z9;
                        hxaVar.s = bxaVar;
                        hxaVar.w = bxaVar2;
                        hxaVar.x = bxaVar3;
                        hxaVar.y = f15 - 1.0f;
                        hxaVar.E = f15;
                        hxaVar.F = f15 + 1.0f;
                        hxaVar.invalidate();
                        exaVar.u = false;
                        exaVar.b();
                        break;
                    }
                }
                break;
            case 2:
                exaVar.o = false;
                exaVar.a.c.c();
                eua euaVar = exaVar.r;
                if (euaVar != null) {
                    euaVar.run();
                    break;
                }
                break;
            default:
                eua euaVar2 = exaVar.s;
                if (euaVar2 != null) {
                    euaVar2.run();
                    break;
                }
                break;
        }
    }
}
