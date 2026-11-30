// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eya b;

    public /* synthetic */ yxa(eya eyaVar, byte b) {
        this.a = b;
        this.b = eyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eya eyaVar = this.b;
        switch (b) {
            case 0:
                eyaVar.b();
                break;
            case 1:
                oya oyaVar = eyaVar.a;
                if (!eyaVar.u) {
                    eyaVar.v = false;
                    if (eyaVar.o) {
                        eyaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - eyaVar.m) / 1000.0f, 0.25f);
                        float f = eyaVar.n + min;
                        eyaVar.n = f;
                        float f2 = eyaVar.j.f(f > hl.S1(0.1f, 1.0f, eyaVar.t), min);
                        float f3 = eyaVar.k.f(eyaVar.n > hl.S1(0.1f, 1.0f, eyaVar.t), min);
                        float f4 = eyaVar.i.f(eyaVar.j.b(0.5f), min);
                        float f5 = eyaVar.h.f(eyaVar.j.b(0.5f) && eyaVar.i.b(0.5f), min);
                        eyaVar.m = currentTimeMillis;
                        if (eyaVar.j.c() && eyaVar.i.c() && eyaVar.h.c() && !eyaVar.p) {
                            eyaVar.p = true;
                            hl.d3(new yxa(eyaVar, (byte) 2));
                        }
                        if (eyaVar.j.c() && eyaVar.i.c() && eyaVar.h.b(0.25f) && !eyaVar.q) {
                            eyaVar.q = true;
                            hl.d3(new yxa(eyaVar, (byte) 3));
                        }
                        jya jyaVar = eyaVar.b;
                        if (jyaVar != null) {
                            aya ayaVar = eyaVar.h;
                            zxa zxaVar = ayaVar.b;
                            float f6 = ayaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            zxa zxaVar2 = ayaVar.i;
                            boolean z = zxaVar == zxaVar2;
                            zxa zxaVar3 = ayaVar.c;
                            boolean z2 = zxaVar3 == zxaVar2;
                            zxa zxaVar4 = ayaVar.d;
                            jyaVar.a(zxaVar, f7, z, zxaVar3, f6, z2, zxaVar4, f6 + 1.0f, zxaVar4 == zxaVar2);
                        }
                        jya jyaVar2 = eyaVar.c;
                        if (jyaVar2 != null) {
                            aya ayaVar2 = eyaVar.i;
                            zxa zxaVar5 = ayaVar2.b;
                            float f8 = ayaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            zxa zxaVar6 = ayaVar2.i;
                            boolean z3 = zxaVar5 == zxaVar6;
                            zxa zxaVar7 = ayaVar2.c;
                            boolean z4 = zxaVar7 == zxaVar6;
                            zxa zxaVar8 = ayaVar2.d;
                            jyaVar2.a(zxaVar5, f9, z3, zxaVar7, f8, z4, zxaVar8, f8 + 1.0f, zxaVar8 == zxaVar6);
                        }
                        jya jyaVar3 = eyaVar.d;
                        if (jyaVar3 != null) {
                            aya ayaVar3 = eyaVar.k;
                            zxa zxaVar9 = ayaVar3.b;
                            float f10 = ayaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            zxa zxaVar10 = ayaVar3.i;
                            boolean z5 = zxaVar9 == zxaVar10;
                            zxa zxaVar11 = ayaVar3.c;
                            boolean z6 = zxaVar11 == zxaVar10;
                            zxa zxaVar12 = ayaVar3.d;
                            jyaVar3.a(zxaVar9, f11, z5, zxaVar11, f10, z6, zxaVar12, f10 + 1.0f, zxaVar12 == zxaVar10);
                        }
                        oyaVar.g(0, ((dya) eyaVar.i.c).c, true);
                        hya hyaVar = oyaVar.c;
                        aya ayaVar4 = eyaVar.h;
                        zxa zxaVar13 = ayaVar4.b;
                        cya cyaVar = (cya) zxaVar13;
                        float f12 = ayaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        zxa zxaVar14 = ayaVar4.i;
                        boolean z7 = zxaVar13 == zxaVar14;
                        zxa zxaVar15 = ayaVar4.c;
                        cya cyaVar2 = (cya) zxaVar15;
                        boolean z8 = zxaVar15 == zxaVar14;
                        zxa zxaVar16 = ayaVar4.d;
                        cya cyaVar3 = (cya) zxaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = zxaVar16 == zxaVar14;
                        aya ayaVar5 = eyaVar.j;
                        bya byaVar = (bya) ayaVar5.b;
                        float f15 = ayaVar5.e - f2;
                        bya byaVar2 = (bya) ayaVar5.c;
                        bya byaVar3 = (bya) ayaVar5.d;
                        hyaVar.a = cyaVar;
                        hyaVar.b = cyaVar2;
                        hyaVar.c = cyaVar3;
                        hyaVar.d = f13;
                        hyaVar.e = f12;
                        hyaVar.f = f14;
                        hyaVar.h = z7;
                        hyaVar.n = z8;
                        hyaVar.r = z9;
                        hyaVar.s = byaVar;
                        hyaVar.w = byaVar2;
                        hyaVar.x = byaVar3;
                        hyaVar.y = f15 - 1.0f;
                        hyaVar.E = f15;
                        hyaVar.F = f15 + 1.0f;
                        hyaVar.invalidate();
                        eyaVar.u = false;
                        eyaVar.b();
                        break;
                    }
                }
                break;
            case 2:
                eyaVar.o = false;
                eyaVar.a.c.c();
                dva dvaVar = eyaVar.r;
                if (dvaVar != null) {
                    dvaVar.run();
                    break;
                }
                break;
            default:
                dva dvaVar2 = eyaVar.s;
                if (dvaVar2 != null) {
                    dvaVar2.run();
                    break;
                }
                break;
        }
    }
}
