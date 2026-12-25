// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xua extends ava {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bva g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xua(bva bvaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = bvaVar;
    }

    @Override // ava
    public final void a() {
        byte b = this.f;
        bva bvaVar = this.g;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                double atan2 = Math.atan2(suaVar.c - suaVar.j, suaVar.b - suaVar.i) + 3.141592653589793d;
                sua suaVar2 = bvaVar.h;
                double d = suaVar2.k / 5.5f;
                float cos = suaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = bvaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                sua suaVar3 = bvaVar.h;
                float f = suaVar3.b + suaVar3.d;
                float f2 = suaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                sua suaVar4 = bvaVar.h;
                float min = Math.min(suaVar4.d, suaVar4.e);
                sua suaVar5 = bvaVar.h;
                float f3 = (0.95105654f * min) + suaVar5.b;
                float f4 = ((-0.309017f) * min) + suaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                sua suaVar6 = bvaVar.h;
                float f5 = suaVar6.b;
                float abs = suaVar6.c - Math.abs(suaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                sua suaVar7 = bvaVar.h;
                float f6 = suaVar7.i;
                float f7 = suaVar7.j;
                suaVar7.i = f6;
                suaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                sua suaVar8 = bvaVar.h;
                this.d = suaVar8.b;
                this.e = suaVar8.c;
                break;
        }
    }

    @Override // ava
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        bva bvaVar = this.g;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                double atan2 = Math.atan2(suaVar.c - suaVar.j, suaVar.b - suaVar.i) + 1.5707963267948966d;
                sua suaVar2 = bvaVar.h;
                float a = (hgf.a(suaVar2.b, suaVar2.c, suaVar2.i, suaVar2.j) * 5.5f) / 2.0f;
                sua suaVar3 = bvaVar.h;
                float f3 = suaVar3.b;
                float f4 = suaVar3.c;
                bvaVar.getClass();
                suaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                sua suaVar4 = bvaVar.h;
                float a2 = hgf.a(suaVar4.b, suaVar4.c, f, f2);
                suaVar4.e = a2;
                suaVar4.d = a2;
                return;
            case 2:
                sua suaVar5 = bvaVar.h;
                float a3 = hgf.a(suaVar5.b, suaVar5.c, f, f2);
                suaVar5.e = a3;
                suaVar5.d = a3;
                bvaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                bvaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < bvaVar.m.size()) {
                    ava avaVar = (ava) bvaVar.m.get(i);
                    if (avaVar instanceof zua) {
                        avaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                sua suaVar6 = bvaVar.h;
                suaVar6.i = f;
                suaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = suaVar6.c;
                float f6 = suaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = suaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - suaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + suaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = suaVar6.b;
                float f12 = suaVar6.d;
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
                suaVar6.i = f;
                suaVar6.j = f2;
                return;
        }
        while (i < bvaVar.m.size()) {
            ava avaVar2 = (ava) bvaVar.m.get(i);
            if (avaVar2 != this) {
                avaVar2.a();
            }
            i++;
        }
        sua suaVar7 = bvaVar.h;
        suaVar7.b = f;
        suaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ xua(bva bvaVar, byte b) {
        this.f = b;
        this.g = bvaVar;
    }
}
