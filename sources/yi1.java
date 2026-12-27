// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yi1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ krd f;

    public /* synthetic */ yi1(Object obj, Context context, int i, long j, krd krdVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = krdVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final d01 d01Var = (d01) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final krd krdVar = this.f;
                an.h3(new Runnable() { // from class: zi1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        d01 d01Var2 = d01Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    d01Var2.dismiss();
                                    lj1.R0(context, i, userFull2.starref_program, j, krdVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    d01Var2.dismiss();
                                    lj1.R0(context, i, userFull2.starref_program, j, krdVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final d01 d01Var2 = (d01) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final krd krdVar2 = this.f;
                an.h3(new Runnable() { // from class: zi1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        d01 d01Var22 = d01Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    d01Var22.dismiss();
                                    lj1.R0(context2, i2, userFull22.starref_program, j2, krdVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    d01Var22.dismiss();
                                    lj1.R0(context2, i2, userFull22.starref_program, j2, krdVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((d01[]) obj2)[0].dismiss();
                lj1.S0(this.c, this.d, (j2c) obj, this.e, this.f);
                break;
        }
    }
}
