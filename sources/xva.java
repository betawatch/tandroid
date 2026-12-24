// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xva extends awa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bwa g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xva(bwa bwaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = bwaVar;
    }

    @Override // awa
    public final void a() {
        byte b = this.f;
        bwa bwaVar = this.g;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                double atan2 = Math.atan2(svaVar.c - svaVar.j, svaVar.b - svaVar.i) + 3.141592653589793d;
                sva svaVar2 = bwaVar.h;
                double d = svaVar2.k / 5.5f;
                float cos = svaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = bwaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                sva svaVar3 = bwaVar.h;
                float f = svaVar3.b + svaVar3.d;
                float f2 = svaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                sva svaVar4 = bwaVar.h;
                float min = Math.min(svaVar4.d, svaVar4.e);
                sva svaVar5 = bwaVar.h;
                float f3 = (0.95105654f * min) + svaVar5.b;
                float f4 = ((-0.309017f) * min) + svaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                sva svaVar6 = bwaVar.h;
                float f5 = svaVar6.b;
                float abs = svaVar6.c - Math.abs(svaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                sva svaVar7 = bwaVar.h;
                float f6 = svaVar7.i;
                float f7 = svaVar7.j;
                svaVar7.i = f6;
                svaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                sva svaVar8 = bwaVar.h;
                this.d = svaVar8.b;
                this.e = svaVar8.c;
                break;
        }
    }

    @Override // awa
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        bwa bwaVar = this.g;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                double atan2 = Math.atan2(svaVar.c - svaVar.j, svaVar.b - svaVar.i) + 1.5707963267948966d;
                sva svaVar2 = bwaVar.h;
                float a = (phf.a(svaVar2.b, svaVar2.c, svaVar2.i, svaVar2.j) * 5.5f) / 2.0f;
                sva svaVar3 = bwaVar.h;
                float f3 = svaVar3.b;
                float f4 = svaVar3.c;
                bwaVar.getClass();
                svaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                sva svaVar4 = bwaVar.h;
                float a2 = phf.a(svaVar4.b, svaVar4.c, f, f2);
                svaVar4.e = a2;
                svaVar4.d = a2;
                return;
            case 2:
                sva svaVar5 = bwaVar.h;
                float a3 = phf.a(svaVar5.b, svaVar5.c, f, f2);
                svaVar5.e = a3;
                svaVar5.d = a3;
                bwaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                bwaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < bwaVar.m.size()) {
                    awa awaVar = (awa) bwaVar.m.get(i);
                    if (awaVar instanceof zva) {
                        awaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                sva svaVar6 = bwaVar.h;
                svaVar6.i = f;
                svaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = svaVar6.c;
                float f6 = svaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = svaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - svaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + svaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = svaVar6.b;
                float f12 = svaVar6.d;
                if (f > f11 - f12 && f < f11 + f12) {
                    if (f2 <= f5 && f2 > f7) {
                        this.e = f7;
                        f2 = f7;
                    } else if (f2 > f5) {
                        float f13 = f5 + f6;
                        if (f2 < f13) {
                            this.e = f13;
                            f2 = f13;
                        }
                    }
                }
                svaVar6.i = f;
                svaVar6.j = f2;
                return;
        }
        while (i < bwaVar.m.size()) {
            awa awaVar2 = (awa) bwaVar.m.get(i);
            if (awaVar2 != this) {
                awaVar2.a();
            }
            i++;
        }
        sva svaVar7 = bwaVar.h;
        svaVar7.b = f;
        svaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ xva(bwa bwaVar, byte b) {
        this.f = b;
        this.g = bwaVar;
    }
}
