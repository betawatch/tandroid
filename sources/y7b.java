// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y7b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cyb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ y7b(o61 o61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, cyb cybVar, boolean z, String str) {
        this.f = o61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = cybVar;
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
                    g7b v = g7b.v(i, false);
                    long j = this.e;
                    g00 g00Var = new g00((Object) o61Var, (Object) starsSubscription, i, (Object) vy0VarArr, j, (byte) 11);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        g00Var.run();
                        break;
                    } else {
                        new b9b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, g00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                dab dabVar = (dab) callback;
                db7 db7Var = (db7) obj3;
                gw1 gw1Var = (gw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!dabVar.J1) {
                    long value = dabVar.o1.getValue();
                    if ((dabVar.H1 != null || (db7Var != null && gw1Var != null)) && dabVar.N1 == null) {
                        int i2 = this.b;
                        if (!oj7.s1(i2).x2()) {
                            g7b v2 = g7b.v(i2, false);
                            wg7 wg7Var = new wg7((Object) dabVar, value, (Object) v2, (Object) db7Var, (Object) gw1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                cyb cybVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new b9b(context, cybVar, value, 5, chat == null ? "" : chat.title, wg7Var, j2).show();
                                    break;
                                } else {
                                    new b9b(context, cybVar, value, 17, si3.r(i2, j2), wg7Var, j2).show();
                                    break;
                                }
                            } else {
                                wg7Var.run();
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

    public /* synthetic */ y7b(dab dabVar, db7 db7Var, gw1 gw1Var, int i, boolean z, Context context, cyb cybVar, long j, TLRPC.Chat chat) {
        this.f = dabVar;
        this.h = db7Var;
        this.n = gw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = cybVar;
        this.e = j;
        this.s = chat;
    }
}
