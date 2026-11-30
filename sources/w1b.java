// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ trb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ w1b(d51 d51Var, int i, TL_stars.StarsSubscription starsSubscription, nx0[] nx0VarArr, long j, Activity activity, trb trbVar, boolean z, String str) {
        this.f = d51Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = nx0VarArr;
        this.e = j;
        this.r = activity;
        this.d = trbVar;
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
                d51 d51Var = (d51) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                nx0[] nx0VarArr = (nx0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!d51Var.R) {
                    int i = this.b;
                    e1b v = e1b.v(i, false);
                    long j = this.e;
                    vy vyVar = new vy((Object) d51Var, (Object) starsSubscription, i, (Object) nx0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        vyVar.run();
                        break;
                    } else {
                        new x2b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, vyVar, j).show();
                        break;
                    }
                }
                break;
            default:
                y3b y3bVar = (y3b) callback;
                a77 a77Var = (a77) obj3;
                cv1 cv1Var = (cv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!y3bVar.N1) {
                    long value = y3bVar.s1.getValue();
                    if ((y3bVar.L1 != null || (a77Var != null && cv1Var != null)) && y3bVar.R1 == null) {
                        int i2 = this.b;
                        if (!ef7.s1(i2).x2()) {
                            e1b v2 = e1b.v(i2, false);
                            nc7 nc7Var = new nc7((Object) y3bVar, value, (Object) v2, (Object) a77Var, (Object) cv1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                trb trbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new x2b(context, trbVar, value, 5, chat == null ? "" : chat.title, nc7Var, j2).show();
                                    break;
                                } else {
                                    new x2b(context, trbVar, value, 17, ig3.r(i2, j2), nc7Var, j2).show();
                                    break;
                                }
                            } else {
                                nc7Var.run();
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

    public /* synthetic */ w1b(y3b y3bVar, a77 a77Var, cv1 cv1Var, int i, boolean z, Context context, trb trbVar, long j, TLRPC.Chat chat) {
        this.f = y3bVar;
        this.h = a77Var;
        this.n = cv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = trbVar;
        this.e = j;
        this.s = chat;
    }
}
