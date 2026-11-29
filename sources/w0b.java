// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0b implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wqb d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ w0b(c61 c61Var, int i, TL_stars.StarsSubscription starsSubscription, my0[] my0VarArr, long j, Activity activity, wqb wqbVar, boolean z, String str) {
        this.f = c61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = my0VarArr;
        this.e = j;
        this.r = activity;
        this.d = wqbVar;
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
                c61 c61Var = (c61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                my0[] my0VarArr = (my0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!c61Var.R) {
                    int i = this.b;
                    e0b v = e0b.v(i, false);
                    long j = this.e;
                    vz vzVar = new vz((Object) c61Var, (Object) starsSubscription, i, (Object) my0VarArr, j, (byte) 12);
                    if (v.f.amount >= starsSubscription.pricing.amount) {
                        vzVar.run();
                        break;
                    } else {
                        new x1b(activity, this.d, starsSubscription.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, vzVar, j).show();
                        break;
                    }
                }
                break;
            default:
                y2b y2bVar = (y2b) callback;
                s67 s67Var = (s67) obj3;
                zv1 zv1Var = (zv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!y2bVar.N1) {
                    long value = y2bVar.s1.getValue();
                    if ((y2bVar.L1 != null || (s67Var != null && zv1Var != null)) && y2bVar.R1 == null) {
                        int i2 = this.b;
                        if (!ye7.t1(i2).y2()) {
                            e0b v2 = e0b.v(i2, false);
                            ic7 ic7Var = new ic7((Object) y2bVar, value, (Object) v2, (Object) s67Var, (Object) zv1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                wqb wqbVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new x1b(context, wqbVar, value, 5, chat == null ? "" : chat.title, ic7Var, j2).show();
                                    break;
                                } else {
                                    new x1b(context, wqbVar, value, 17, fh3.r(i2, j2), ic7Var, j2).show();
                                    break;
                                }
                            } else {
                                ic7Var.run();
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

    public /* synthetic */ w0b(y2b y2bVar, s67 s67Var, zv1 zv1Var, int i, boolean z, Context context, wqb wqbVar, long j, TLRPC.Chat chat) {
        this.f = y2bVar;
        this.h = s67Var;
        this.n = zv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = wqbVar;
        this.e = j;
        this.s = chat;
    }
}
