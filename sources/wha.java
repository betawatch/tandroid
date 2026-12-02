// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wha extends zha {
    public final /* synthetic */ byte f;
    public final /* synthetic */ aia g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wha(aia aiaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = aiaVar;
    }

    @Override // zha
    public final void a() {
        byte b = this.f;
        aia aiaVar = this.g;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                double atan2 = Math.atan2(rhaVar.c - rhaVar.j, rhaVar.b - rhaVar.i) + 3.141592653589793d;
                rha rhaVar2 = aiaVar.h;
                double d = rhaVar2.k / 5.5f;
                float cos = rhaVar2.b + ((float) (Math.cos(atan2) * d));
                float sin = aiaVar.h.c + ((float) (Math.sin(atan2) * d));
                this.d = cos;
                this.e = sin;
                break;
            case 1:
                rha rhaVar3 = aiaVar.h;
                float f = rhaVar3.b + rhaVar3.d;
                float f2 = rhaVar3.c;
                this.d = f;
                this.e = f2;
                break;
            case 2:
                rha rhaVar4 = aiaVar.h;
                float min = Math.min(rhaVar4.d, rhaVar4.e);
                rha rhaVar5 = aiaVar.h;
                float f3 = (0.95105654f * min) + rhaVar5.b;
                float f4 = ((-0.309017f) * min) + rhaVar5.c;
                this.d = f3;
                this.e = f4;
                break;
            case 3:
                rha rhaVar6 = aiaVar.h;
                float f5 = rhaVar6.b;
                float abs = rhaVar6.c - Math.abs(rhaVar6.e);
                this.d = f5;
                this.e = abs;
                break;
            case 4:
                rha rhaVar7 = aiaVar.h;
                float f6 = rhaVar7.i;
                float f7 = rhaVar7.j;
                rhaVar7.i = f6;
                rhaVar7.j = f7;
                this.d = f6;
                this.e = f7;
                break;
            default:
                rha rhaVar8 = aiaVar.h;
                this.d = rhaVar8.b;
                this.e = rhaVar8.c;
                break;
        }
    }

    @Override // zha
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        aia aiaVar = this.g;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                double atan2 = Math.atan2(rhaVar.c - rhaVar.j, rhaVar.b - rhaVar.i) + 1.5707963267948966d;
                rha rhaVar2 = aiaVar.h;
                float a = (aze.a(rhaVar2.b, rhaVar2.c, rhaVar2.i, rhaVar2.j) * 5.5f) / 2.0f;
                rha rhaVar3 = aiaVar.h;
                float f3 = rhaVar3.b;
                float f4 = rhaVar3.c;
                aiaVar.getClass();
                rhaVar3.k = Math.min(a, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                rha rhaVar4 = aiaVar.h;
                float a2 = aze.a(rhaVar4.b, rhaVar4.c, f, f2);
                rhaVar4.e = a2;
                rhaVar4.d = a2;
                return;
            case 2:
                rha rhaVar5 = aiaVar.h;
                float a3 = aze.a(rhaVar5.b, rhaVar5.c, f, f2);
                rhaVar5.e = a3;
                rhaVar5.d = a3;
                aiaVar.h.h = (float) ((((float) Math.atan2(r0.c - f2, f - r0.b)) - 0.3141592653589793d) + r0.h);
                a();
                return;
            case 3:
                aiaVar.h.h = (float) ((((float) Math.atan2(r12.c - f2, f - r12.b)) - 1.5707963267948966d) + r12.h);
                while (i < aiaVar.m.size()) {
                    zha zhaVar = (zha) aiaVar.m.get(i);
                    if (zhaVar instanceof yha) {
                        zhaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                rha rhaVar6 = aiaVar.h;
                rhaVar6.i = f;
                rhaVar6.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = rhaVar6.c;
                float f6 = rhaVar6.e;
                float f7 = f5 - f6;
                if (f2 > f7 && f2 < f5 + f6) {
                    float f8 = rhaVar6.b;
                    if (f <= f8) {
                        float f9 = f8 - rhaVar6.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + rhaVar6.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = rhaVar6.b;
                float f12 = rhaVar6.d;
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
                rhaVar6.i = f;
                rhaVar6.j = f2;
                return;
        }
        while (i < aiaVar.m.size()) {
            zha zhaVar2 = (zha) aiaVar.m.get(i);
            if (zhaVar2 != this) {
                zhaVar2.a();
            }
            i++;
        }
        rha rhaVar7 = aiaVar.h;
        rhaVar7.b = f;
        rhaVar7.c = f2;
        this.d = f;
        this.e = f2;
    }

    public /* synthetic */ wha(aia aiaVar, byte b) {
        this.f = b;
        this.g = aiaVar;
    }
}
