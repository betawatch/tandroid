// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vha extends yha {
    public final /* synthetic */ byte f;
    public final /* synthetic */ zha g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vha(zha zhaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = zhaVar;
    }

    @Override // yha
    public final void a() {
        byte b = this.f;
        zha zhaVar = this.g;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                double atan2 = Math.atan2(qhaVar.c - qhaVar.j, qhaVar.b - qhaVar.i) + 3.141592653589793d;
                qha qhaVar2 = zhaVar.h;
                double d = qhaVar2.k / 5.5f;
                float cos = qhaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = zhaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                qha qhaVar3 = zhaVar.h;
                float f = qhaVar3.b + qhaVar3.d;
                float f2 = qhaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                qha qhaVar4 = zhaVar.h;
                float min = Math.min(qhaVar4.d, qhaVar4.e);
                qha qhaVar5 = zhaVar.h;
                float f3 = (0.95105654f * min) + qhaVar5.b;
                float f4 = ((-0.309017f) * min) + qhaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                qha qhaVar6 = zhaVar.h;
                float f5 = qhaVar6.b;
                float abs = qhaVar6.c - Math.abs(qhaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                qha qhaVar7 = zhaVar.h;
                float f6 = qhaVar7.i;
                float f7 = qhaVar7.j;
                qhaVar7.i = f6;
                qhaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                qha qhaVar8 = zhaVar.h;
                this.d = qhaVar8.b;
                this.e = qhaVar8.c;
                break;
        }
    }

    @Override // yha
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        zha zhaVar = this.g;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                double atan2 = Math.atan2(qhaVar.c - qhaVar.j, qhaVar.b - qhaVar.i) + 1.5707963267948966d;
                qha qhaVar2 = zhaVar.h;
                float a = (zye.a(qhaVar2.b, qhaVar2.c, qhaVar2.i, qhaVar2.j) * 5.5f) / 2.0f;
                qha qhaVar3 = zhaVar.h;
                float f3 = qhaVar3.b;
                float f4 = qhaVar3.c;
                zhaVar.getClass();
                qhaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                qha qhaVar4 = zhaVar.h;
                float a2 = zye.a(qhaVar4.b, qhaVar4.c, f, f2);
                qhaVar4.e = a2;
                qhaVar4.d = a2;
                return;
            case 2:
                qha qhaVar5 = zhaVar.h;
                float a3 = zye.a(qhaVar5.b, qhaVar5.c, f, f2);
                qhaVar5.e = a3;
                qhaVar5.d = a3;
                zhaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                zhaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < zhaVar.m.size()) {
                    yha yhaVar = (yha) zhaVar.m.get(i);
                    if (yhaVar instanceof xha) {
                        yhaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                qha qhaVar6 = zhaVar.h;
                qhaVar6.i = f;
                qhaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = qhaVar6.c;
                float f6 = qhaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = qhaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - qhaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + qhaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = qhaVar6.b;
                float f12 = qhaVar6.d;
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
                qhaVar6.i = f;
                qhaVar6.j = f2;
                return;
        }
        while (i < zhaVar.m.size()) {
            yha yhaVar2 = (yha) zhaVar.m.get(i);
            if (yhaVar2 != this) {
                yhaVar2.a();
            }
            i++;
        }
        qha qhaVar7 = zhaVar.h;
        qhaVar7.b = f;
        qhaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ vha(zha zhaVar, byte b) {
        this.f = b;
        this.g = zhaVar;
    }
}
