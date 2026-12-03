// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0b b;

    public /* synthetic */ wza(c0b c0bVar, byte b) {
        this.a = b;
        this.b = c0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c0b c0bVar = this.b;
        switch (b) {
            case 0:
                c0bVar.b();
                break;
            case 1:
                m0b m0bVar = c0bVar.a;
                if (!c0bVar.u) {
                    c0bVar.v = false;
                    if (c0bVar.o) {
                        c0bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - c0bVar.m) / 1000.0f, 0.25f);
                        float f = c0bVar.n + min;
                        c0bVar.n = f;
                        float f2 = c0bVar.j.f(f > pl.T1(0.1f, 1.0f, c0bVar.t), min);
                        float f3 = c0bVar.k.f(c0bVar.n > pl.T1(0.1f, 1.0f, c0bVar.t), min);
                        float f4 = c0bVar.i.f(c0bVar.j.b(0.5f), min);
                        float f5 = c0bVar.h.f(c0bVar.j.b(0.5f) && c0bVar.i.b(0.5f), min);
                        c0bVar.m = currentTimeMillis;
                        if (c0bVar.j.c() && c0bVar.i.c() && c0bVar.h.c() && !c0bVar.p) {
                            c0bVar.p = true;
                            pl.e3(new wza(c0bVar, (byte) 2));
                        }
                        if (c0bVar.j.c() && c0bVar.i.c() && c0bVar.h.b(0.25f) && !c0bVar.q) {
                            c0bVar.q = true;
                            pl.e3(new wza(c0bVar, (byte) 3));
                        }
                        h0b h0bVar = c0bVar.b;
                        if (h0bVar != null) {
                            yza yzaVar = c0bVar.h;
                            xza xzaVar = yzaVar.b;
                            float f6 = yzaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            xza xzaVar2 = yzaVar.i;
                            boolean z = xzaVar == xzaVar2;
                            xza xzaVar3 = yzaVar.c;
                            boolean z2 = xzaVar3 == xzaVar2;
                            xza xzaVar4 = yzaVar.d;
                            h0bVar.a(xzaVar, f7, z, xzaVar3, f6, z2, xzaVar4, f6 + 1.0f, xzaVar4 == xzaVar2);
                        }
                        h0b h0bVar2 = c0bVar.c;
                        if (h0bVar2 != null) {
                            yza yzaVar2 = c0bVar.i;
                            xza xzaVar5 = yzaVar2.b;
                            float f8 = yzaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            xza xzaVar6 = yzaVar2.i;
                            boolean z3 = xzaVar5 == xzaVar6;
                            xza xzaVar7 = yzaVar2.c;
                            boolean z4 = xzaVar7 == xzaVar6;
                            xza xzaVar8 = yzaVar2.d;
                            h0bVar2.a(xzaVar5, f9, z3, xzaVar7, f8, z4, xzaVar8, f8 + 1.0f, xzaVar8 == xzaVar6);
                        }
                        h0b h0bVar3 = c0bVar.d;
                        if (h0bVar3 != null) {
                            yza yzaVar3 = c0bVar.k;
                            xza xzaVar9 = yzaVar3.b;
                            float f10 = yzaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            xza xzaVar10 = yzaVar3.i;
                            boolean z5 = xzaVar9 == xzaVar10;
                            xza xzaVar11 = yzaVar3.c;
                            boolean z6 = xzaVar11 == xzaVar10;
                            xza xzaVar12 = yzaVar3.d;
                            h0bVar3.a(xzaVar9, f11, z5, xzaVar11, f10, z6, xzaVar12, f10 + 1.0f, xzaVar12 == xzaVar10);
                        }
                        m0bVar.g(0, ((b0b) c0bVar.i.c).c, true);
                        f0b f0bVar = m0bVar.c;
                        yza yzaVar4 = c0bVar.h;
                        xza xzaVar13 = yzaVar4.b;
                        a0b a0bVar = (a0b) xzaVar13;
                        float f12 = yzaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        xza xzaVar14 = yzaVar4.i;
                        boolean z7 = xzaVar13 == xzaVar14;
                        xza xzaVar15 = yzaVar4.c;
                        a0b a0bVar2 = (a0b) xzaVar15;
                        boolean z8 = xzaVar15 == xzaVar14;
                        xza xzaVar16 = yzaVar4.d;
                        a0b a0bVar3 = (a0b) xzaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = xzaVar16 == xzaVar14;
                        yza yzaVar5 = c0bVar.j;
                        zza zzaVar = (zza) yzaVar5.b;
                        float f15 = yzaVar5.e - f2;
                        zza zzaVar2 = (zza) yzaVar5.c;
                        zza zzaVar3 = (zza) yzaVar5.d;
                        f0bVar.a = a0bVar;
                        f0bVar.b = a0bVar2;
                        f0bVar.c = a0bVar3;
                        f0bVar.d = f13;
                        f0bVar.e = f12;
                        f0bVar.f = f14;
                        f0bVar.h = z7;
                        f0bVar.n = z8;
                        f0bVar.r = z9;
                        f0bVar.s = zzaVar;
                        f0bVar.w = zzaVar2;
                        f0bVar.x = zzaVar3;
                        f0bVar.y = f15 - 1.0f;
                        f0bVar.E = f15;
                        f0bVar.F = f15 + 1.0f;
                        f0bVar.invalidate();
                        c0bVar.u = false;
                        c0bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                c0bVar.o = false;
                c0bVar.a.c.c();
                bxa bxaVar = c0bVar.r;
                if (bxaVar != null) {
                    bxaVar.run();
                    break;
                }
                break;
            default:
                bxa bxaVar2 = c0bVar.s;
                if (bxaVar2 != null) {
                    bxaVar2.run();
                    break;
                }
                break;
        }
    }
}
