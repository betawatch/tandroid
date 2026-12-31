// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ wue f;

    public /* synthetic */ xg1(Object obj, Context context, int i, long j, wue wueVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = wueVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final sy0 sy0Var = (sy0) obj2;
                final t8d t8dVar = (t8d) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final wue wueVar = this.f;
                pm.h3(new Runnable() { // from class: bh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        sy0 sy0Var2 = sy0Var;
                        t8d t8dVar2 = t8dVar;
                        switch (b3) {
                            case 0:
                                if (t8dVar2 != null && t8dVar2.starref_program != null) {
                                    sy0Var2.dismiss();
                                    mh1.R0(context, i, t8dVar2.starref_program, j, wueVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (t8dVar2 != null && t8dVar2.starref_program != null) {
                                    sy0Var2.dismiss();
                                    mh1.R0(context, i, t8dVar2.starref_program, j, wueVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final sy0 sy0Var2 = (sy0) obj2;
                final t8d t8dVar2 = (t8d) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final wue wueVar2 = this.f;
                pm.h3(new Runnable() { // from class: bh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        sy0 sy0Var22 = sy0Var2;
                        t8d t8dVar22 = t8dVar2;
                        switch (b32) {
                            case 0:
                                if (t8dVar22 != null && t8dVar22.starref_program != null) {
                                    sy0Var22.dismiss();
                                    mh1.R0(context2, i2, t8dVar22.starref_program, j2, wueVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (t8dVar22 != null && t8dVar22.starref_program != null) {
                                    sy0Var22.dismiss();
                                    mh1.R0(context2, i2, t8dVar22.starref_program, j2, wueVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((sy0[]) obj2)[0].dismiss();
                mh1.S0(this.c, this.d, (iub) obj, this.e, this.f);
                break;
        }
    }
}
