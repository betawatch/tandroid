// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ bqd f;

    public /* synthetic */ xi1(Object obj, Context context, int i, long j, bqd bqdVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = bqdVar;
    }

    @Override // ege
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
                final bqd bqdVar = this.f;
                an.h3(new Runnable() { // from class: yi1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        d01 d01Var2 = d01Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    d01Var2.dismiss();
                                    kj1.R0(context, i, userFull2.starref_program, j, bqdVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    d01Var2.dismiss();
                                    kj1.R0(context, i, userFull2.starref_program, j, bqdVar, true);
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
                final bqd bqdVar2 = this.f;
                an.h3(new Runnable() { // from class: yi1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        d01 d01Var22 = d01Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    d01Var22.dismiss();
                                    kj1.R0(context2, i2, userFull22.starref_program, j2, bqdVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    d01Var22.dismiss();
                                    kj1.R0(context2, i2, userFull22.starref_program, j2, bqdVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((d01[]) obj2)[0].dismiss();
                kj1.S0(this.c, this.d, (c1c) obj, this.e, this.f);
                break;
        }
    }
}
