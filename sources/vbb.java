// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bcb b;

    public /* synthetic */ vbb(bcb bcbVar, byte b) {
        this.a = b;
        this.b = bcbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bcb bcbVar = this.b;
        switch (b) {
            case 0:
                bcbVar.b();
                break;
            case 1:
                lcb lcbVar = bcbVar.a;
                if (!bcbVar.u) {
                    bcbVar.v = false;
                    if (bcbVar.o) {
                        bcbVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min((currentTimeMillis - bcbVar.m) / 1000.0f, 0.25f);
                        float f = bcbVar.n + min;
                        bcbVar.n = f;
                        float f2 = bcbVar.j.f(f > cm.U1(0.1f, 1.0f, bcbVar.t), min);
                        float f3 = bcbVar.k.f(bcbVar.n > cm.U1(0.1f, 1.0f, bcbVar.t), min);
                        float f4 = bcbVar.i.f(bcbVar.j.b(0.5f), min);
                        float f5 = bcbVar.h.f(bcbVar.j.b(0.5f) && bcbVar.i.b(0.5f), min);
                        bcbVar.m = currentTimeMillis;
                        if (bcbVar.j.c() && bcbVar.i.c() && bcbVar.h.c() && !bcbVar.p) {
                            bcbVar.p = true;
                            cm.f3(new vbb(bcbVar, (byte) 2));
                        }
                        if (bcbVar.j.c() && bcbVar.i.c() && bcbVar.h.b(0.25f) && !bcbVar.q) {
                            bcbVar.q = true;
                            cm.f3(new vbb(bcbVar, (byte) 3));
                        }
                        gcb gcbVar = bcbVar.b;
                        if (gcbVar != null) {
                            xbb xbbVar = bcbVar.h;
                            wbb wbbVar = xbbVar.b;
                            float f6 = xbbVar.e - f5;
                            float f7 = f6 - 1.0f;
                            wbb wbbVar2 = xbbVar.i;
                            boolean z = wbbVar == wbbVar2;
                            wbb wbbVar3 = xbbVar.c;
                            boolean z2 = wbbVar3 == wbbVar2;
                            wbb wbbVar4 = xbbVar.d;
                            gcbVar.a(wbbVar, f7, z, wbbVar3, f6, z2, wbbVar4, f6 + 1.0f, wbbVar4 == wbbVar2);
                        }
                        gcb gcbVar2 = bcbVar.c;
                        if (gcbVar2 != null) {
                            xbb xbbVar2 = bcbVar.i;
                            wbb wbbVar5 = xbbVar2.b;
                            float f8 = xbbVar2.e - f4;
                            float f9 = f8 - 1.0f;
                            wbb wbbVar6 = xbbVar2.i;
                            boolean z3 = wbbVar5 == wbbVar6;
                            wbb wbbVar7 = xbbVar2.c;
                            boolean z4 = wbbVar7 == wbbVar6;
                            wbb wbbVar8 = xbbVar2.d;
                            gcbVar2.a(wbbVar5, f9, z3, wbbVar7, f8, z4, wbbVar8, f8 + 1.0f, wbbVar8 == wbbVar6);
                        }
                        gcb gcbVar3 = bcbVar.d;
                        if (gcbVar3 != null) {
                            xbb xbbVar3 = bcbVar.k;
                            wbb wbbVar9 = xbbVar3.b;
                            float f10 = xbbVar3.e - f3;
                            float f11 = f10 - 1.0f;
                            wbb wbbVar10 = xbbVar3.i;
                            boolean z5 = wbbVar9 == wbbVar10;
                            wbb wbbVar11 = xbbVar3.c;
                            boolean z6 = wbbVar11 == wbbVar10;
                            wbb wbbVar12 = xbbVar3.d;
                            gcbVar3.a(wbbVar9, f11, z5, wbbVar11, f10, z6, wbbVar12, f10 + 1.0f, wbbVar12 == wbbVar10);
                        }
                        lcbVar.g(0, ((acb) bcbVar.i.c).c, true);
                        ecb ecbVar = lcbVar.c;
                        xbb xbbVar4 = bcbVar.h;
                        wbb wbbVar13 = xbbVar4.b;
                        zbb zbbVar = (zbb) wbbVar13;
                        float f12 = xbbVar4.e - f5;
                        float f13 = f12 - 1.0f;
                        wbb wbbVar14 = xbbVar4.i;
                        boolean z7 = wbbVar13 == wbbVar14;
                        wbb wbbVar15 = xbbVar4.c;
                        zbb zbbVar2 = (zbb) wbbVar15;
                        boolean z8 = wbbVar15 == wbbVar14;
                        wbb wbbVar16 = xbbVar4.d;
                        zbb zbbVar3 = (zbb) wbbVar16;
                        float f14 = f12 + 1.0f;
                        boolean z9 = wbbVar16 == wbbVar14;
                        xbb xbbVar5 = bcbVar.j;
                        ybb ybbVar = (ybb) xbbVar5.b;
                        float f15 = xbbVar5.e - f2;
                        ybb ybbVar2 = (ybb) xbbVar5.c;
                        ybb ybbVar3 = (ybb) xbbVar5.d;
                        ecbVar.a = zbbVar;
                        ecbVar.b = zbbVar2;
                        ecbVar.c = zbbVar3;
                        ecbVar.d = f13;
                        ecbVar.e = f12;
                        ecbVar.f = f14;
                        ecbVar.h = z7;
                        ecbVar.n = z8;
                        ecbVar.r = z9;
                        ecbVar.s = ybbVar;
                        ecbVar.w = ybbVar2;
                        ecbVar.x = ybbVar3;
                        ecbVar.y = f15 - 1.0f;
                        ecbVar.H = f15;
                        ecbVar.I = f15 + 1.0f;
                        ecbVar.invalidate();
                        bcbVar.u = false;
                        bcbVar.b();
                        break;
                    }
                }
                break;
            case 2:
                bcbVar.o = false;
                bcbVar.a.c.c();
                u8b u8bVar = bcbVar.r;
                if (u8bVar != null) {
                    u8bVar.run();
                    break;
                }
                break;
            default:
                u8b u8bVar2 = bcbVar.s;
                if (u8bVar2 != null) {
                    u8bVar2.run();
                    break;
                }
                break;
        }
    }
}
