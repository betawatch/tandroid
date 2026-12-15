// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yxb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ v7b(o61 o61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, yxb yxbVar, boolean z, String str) {
        this.f = o61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = yxbVar;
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
                o61 o61Var = (o61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                vy0[] vy0VarArr = (vy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!o61Var.R) {
                    int i = this.b;
                    d7b v = d7b.v(i, false);
                    long j = this.e;
                    g00 g00Var = new g00((Object) o61Var, (Object) starsSubscription, i, (Object) vy0VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        g00Var.run();
                        break;
                    } else {
                        new y8b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, g00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                aab aabVar = (aab) callback;
                ab7 ab7Var = (ab7) obj3;
                gw1 gw1Var = (gw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!aabVar.J1) {
                    long value = aabVar.o1.getValue();
                    if ((aabVar.H1 != null || (ab7Var != null && gw1Var != null)) && aabVar.N1 == null) {
                        int i2 = this.b;
                        if (!lj7.s1(i2).x2()) {
                            d7b v2 = d7b.v(i2, false);
                            tg7 tg7Var = new tg7((Object) aabVar, value, (Object) v2, (Object) ab7Var, (Object) gw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                yxb yxbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new y8b(context, yxbVar, value, 5, chat == null ? "" : chat.title, tg7Var, j2).show();
                                    break;
                                } else {
                                    new y8b(context, yxbVar, value, 17, si3.r(i2, j2), tg7Var, j2).show();
                                    break;
                                }
                            } else {
                                tg7Var.run();
                                break;
                            }
                        } else {
                            i5.b(i2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ v7b(aab aabVar, ab7 ab7Var, gw1 gw1Var, int i, boolean z, Context context, yxb yxbVar, long j, TLRPC.Chat chat) {
        this.f = aabVar;
        this.h = ab7Var;
        this.n = gw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = yxbVar;
        this.e = j;
        this.s = chat;
    }
}
