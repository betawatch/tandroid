// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class z7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ule d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ z7b(w61 w61Var, int i, itc itcVar, dz0[] dz0VarArr, long j, Activity activity, ule uleVar, boolean z, String str) {
        this.f = w61Var;
        this.b = i;
        this.h = itcVar;
        this.n = dz0VarArr;
        this.e = j;
        this.r = activity;
        this.d = uleVar;
        this.c = z;
        this.s = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.s;
        boolean z = this.c;
        Object obj2 = this.n;
        Object obj3 = this.h;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                w61 w61Var = (w61) callback;
                itc itcVar = (itc) obj3;
                dz0[] dz0VarArr = (dz0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!w61Var.U) {
                    int i = this.b;
                    h7b v = h7b.v(i, false);
                    long j = this.e;
                    v00 v00Var = new v00((Object) w61Var, (Object) itcVar, i, (Object) dz0VarArr, j, (byte) 12);
                    if (v.f.amount >= itcVar.pricing.amount) {
                        v00Var.run();
                        break;
                    } else {
                        new a9b(activity, this.d, itcVar.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, v00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                cab cabVar = (cab) callback;
                dc7 dc7Var = (dc7) obj3;
                yv1 yv1Var = (yv1) obj2;
                bxb bxbVar = (bxb) obj;
                if (!cabVar.M1) {
                    long value = cabVar.r1.getValue();
                    if ((cabVar.K1 != null || (dc7Var != null && yv1Var != null)) && cabVar.Q1 == null) {
                        int i2 = this.b;
                        if (!mk7.w1(i2).B2()) {
                            h7b v2 = h7b.v(i2, false);
                            sh7 sh7Var = new sh7((Object) cabVar, value, (Object) v2, (Object) dc7Var, (Object) yv1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                ule uleVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new a9b(context, uleVar, value, 5, bxbVar == null ? "" : bxbVar.title, sh7Var, j2).show();
                                    break;
                                } else {
                                    new a9b(context, uleVar, value, 17, gj3.r(i2, j2), sh7Var, j2).show();
                                    break;
                                }
                            } else {
                                sh7Var.run();
                                break;
                            }
                        } else {
                            csg.b(i2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ z7b(cab cabVar, dc7 dc7Var, yv1 yv1Var, int i, boolean z, Context context, ule uleVar, long j, bxb bxbVar) {
        this.f = cabVar;
        this.h = dc7Var;
        this.n = yv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = uleVar;
        this.e = j;
        this.s = bxbVar;
    }
}
