// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0b b;

    public /* synthetic */ vza(b0b b0bVar, byte b) {
        this.a = b;
        this.b = b0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b0b b0bVar = this.b;
        switch (b) {
            case 0:
                b0bVar.b();
                break;
            case 1:
                l0b l0bVar = b0bVar.a;
                if (!b0bVar.u) {
                    b0bVar.v = false;
                    if (b0bVar.o) {
                        b0bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - b0bVar.m) / 1000.0f, 0.25f);
                        float f = b0bVar.n + min;
                        b0bVar.n = f;
                        float f2 = b0bVar.j.f(f > ol.S1(0.1f, 1.0f, b0bVar.t), min);
                        float f3 = b0bVar.k.f(b0bVar.n > ol.S1(0.1f, 1.0f, b0bVar.t), min);
                        float f4 = b0bVar.i.f(b0bVar.j.b(0.5f), min);
                        float f5 = b0bVar.h.f(b0bVar.j.b(0.5f) && b0bVar.i.b(0.5f), min);
                        b0bVar.m = currentTimeMillis;
                        if (b0bVar.j.c() && b0bVar.i.c() && b0bVar.h.c() && !b0bVar.p) {
                            b0bVar.p = true;
                            ol.d3(new vza(b0bVar, (byte) 2));
                        }
                        if (b0bVar.j.c() && b0bVar.i.c() && b0bVar.h.b(0.25f) && !b0bVar.q) {
                            b0bVar.q = true;
                            ol.d3(new vza(b0bVar, (byte) 3));
                        }
                        g0b g0bVar = b0bVar.b;
                        if (g0bVar != null) {
                            xza xzaVar = b0bVar.h;
                            wza wzaVar = xzaVar.b;
                            float f6 = xzaVar.e - f5;
                            float f7 = f6 - 1.0f;
                            wza wzaVar2 = xzaVar.i;
                            boolean z = wzaVar == wzaVar2;
                            wza wzaVar3 = xzaVar.c;
                            boolean z2 = wzaVar3 == wzaVar2;
                            wza wzaVar4 = xzaVar.d;
                            g0bVar.a(wzaVar, f7, z, wzaVar3, f6, z2, wzaVar4, f6 + 1.0f, wzaVar4 == wzaVar2);
                        }
                        g0b g0bVar2 = b0bVar.c;
                        if (g0bVar2 != null) {
                            xza xzaVar2 = b0bVar.i;
                            wza wzaVar5 = xzaVar2.b;
                            float f8 = xzaVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            wza wzaVar6 = xzaVar2.i;
                            boolean z3 = wzaVar5 == wzaVar6;
                            wza wzaVar7 = xzaVar2.c;
                            boolean z4 = wzaVar7 == wzaVar6;
                            wza wzaVar8 = xzaVar2.d;
                            g0bVar2.a(wzaVar5, f9, z3, wzaVar7, f8, z4, wzaVar8, f8 + 1.0f, wzaVar8 == wzaVar6);
                        }
                        g0b g0bVar3 = b0bVar.d;
                        if (g0bVar3 != null) {
                            xza xzaVar3 = b0bVar.k;
                            wza wzaVar9 = xzaVar3.b;
                            float f10 = xzaVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            wza wzaVar10 = xzaVar3.i;
                            boolean z5 = wzaVar9 == wzaVar10;
                            wza wzaVar11 = xzaVar3.c;
                            boolean z6 = wzaVar11 == wzaVar10;
                            wza wzaVar12 = xzaVar3.d;
                            g0bVar3.a(wzaVar9, f11, z5, wzaVar11, f10, z6, wzaVar12, f10 + 1.0f, wzaVar12 == wzaVar10);
                        }
                        l0bVar.g(0, ((a0b) b0bVar.i.c).c, true);
                        e0b e0bVar = l0bVar.c;
                        xza xzaVar4 = b0bVar.h;
                        wza wzaVar13 = xzaVar4.b;
                        zza zzaVar = (zza) wzaVar13;
                        float f12 = xzaVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        wza wzaVar14 = xzaVar4.i;
                        boolean z7 = wzaVar13 == wzaVar14;
                        wza wzaVar15 = xzaVar4.c;
                        zza zzaVar2 = (zza) wzaVar15;
                        boolean z8 = wzaVar15 == wzaVar14;
                        wza wzaVar16 = xzaVar4.d;
                        zza zzaVar3 = (zza) wzaVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = wzaVar16 == wzaVar14;
                        xza xzaVar5 = b0bVar.j;
                        yza yzaVar = (yza) xzaVar5.b;
                        float f15 = xzaVar5.e - f2;
                        yza yzaVar2 = (yza) xzaVar5.c;
                        yza yzaVar3 = (yza) xzaVar5.d;
                        e0bVar.a = zzaVar;
                        e0bVar.b = zzaVar2;
                        e0bVar.c = zzaVar3;
                        e0bVar.d = f13;
                        e0bVar.e = f12;
                        e0bVar.f = f14;
                        e0bVar.h = z7;
                        e0bVar.n = z8;
                        e0bVar.r = z9;
                        e0bVar.s = yzaVar;
                        e0bVar.w = yzaVar2;
                        e0bVar.x = yzaVar3;
                        e0bVar.y = f15 - 1.0f;
                        e0bVar.E = f15;
                        e0bVar.F = f15 + 1.0f;
                        e0bVar.invalidate();
                        b0bVar.u = false;
                        b0bVar.b();
                        break;
                    }
                }
                break;
            case 2:
                b0bVar.o = false;
                b0bVar.a.c.c();
                axa axaVar = b0bVar.r;
                if (axaVar != null) {
                    axaVar.run();
                    break;
                }
                break;
            default:
                axa axaVar2 = b0bVar.s;
                if (axaVar2 != null) {
                    axaVar2.run();
                    break;
                }
                break;
        }
    }
}
