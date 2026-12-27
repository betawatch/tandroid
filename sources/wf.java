// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ wf(int i, d01 d01Var, bqd bqdVar, LinearLayout linearLayout, long[] jArr, ek7 ek7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = d01Var;
        this.d = bqdVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = ek7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        byte b2 = 2;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                o58 o58Var = (o58) obj3;
                xef xefVar = (xef) obj2;
                ege egeVar = (ege) obj;
                TL_account.TL_birthday tL_birthday = new TL_account.TL_birthday();
                tL_birthday.day = ((o58) obj5).getValue();
                tL_birthday.month = ((o58) obj4).getValue() + 1;
                if (o58Var.getValue() != i) {
                    tL_birthday.flags |= 1;
                    tL_birthday.year = o58Var.getValue();
                }
                ((d01) xefVar.b).z0.run();
                egeVar.a(tL_birthday);
                break;
            case 1:
                d01 d01Var = (d01) obj5;
                bqd bqdVar = (bqd) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                ek7 ek7Var = (ek7) obj;
                bw0 g = bw0.g(i);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, aee.h(i).f());
                w66 w66Var = new w66(d01Var.b, bqdVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    TLObject tLObject = (TLObject) obj6;
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        if (xg2.V(chat)) {
                            j = -chat.id;
                        }
                    }
                    long j2 = j;
                    w66Var.f(tLObject, j2 == jArr[0], new yi2((Object) jArr, j2, (Object) ek7Var, (byte) 13));
                }
                w66Var.t = false;
                w66Var.s = (short) 0;
                w66Var.Y(5);
                w66Var.d0(an.M(24.0f), 0.0f);
                w66Var.c0();
                break;
            case 2:
                ane aneVar = (ane) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                gk9 gk9Var = (gk9) obj;
                int currentItem = aneVar.getCurrentItem();
                if (i != currentItem) {
                    gk9 gk9Var2 = (gk9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    aneVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = gk9Var.getX() - ((horizontalScrollView.getWidth() - gk9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(c93.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, gk9Var2, gk9Var));
                    duration.start();
                    break;
                }
                break;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ta3) obj3, (Context) obj4);
                String M0 = oo6.M0(2131748437, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131748438, null);
                alertDialog$Builder.j(oo6.M0(2131745585, null), new ap(obj5, obj2, obj, this.b, (byte) 3));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 4:
                y71 y71Var = (y71) obj5;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj4;
                d01[] d01VarArr = (d01[]) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                String str = (String) obj;
                if (!y71Var.U) {
                    y71Var.setLoading(true);
                    mbd mbdVar = new mbd();
                    mbdVar.canceled = Boolean.FALSE;
                    mbdVar.peer = new TLRPC.TL_inputPeerSelf();
                    mbdVar.subscription_id = starsSubscription.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(mbdVar, new vw0(y71Var, d01VarArr, i3, tLObject2, str));
                    break;
                }
                break;
            default:
                bqd bqdVar2 = (bqd) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                w66 I = w66.I(((xy7[]) obj5)[0].c, bqdVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(R.drawable.msg_search, oo6.M0(2131742309, null), new ktd((Object) context, i, (Object) wallettransactionArr, (byte) 8), false);
                }
                I.b(R.drawable.wallet_help, oo6.M0(2131742307, null), new zg0(context, bqdVar2, b2), false);
                I.d0(0.0f, -an.M(48.0f));
                I.c0();
                break;
        }
    }

    public /* synthetic */ wf(y71 y71Var, TL_stars.StarsSubscription starsSubscription, int i, d01[] d01VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = y71Var;
        this.d = starsSubscription;
        this.b = i;
        this.e = d01VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public /* synthetic */ wf(o58 o58Var, o58 o58Var2, o58 o58Var3, int i, xef xefVar, ege egeVar) {
        this.a = (byte) 0;
        this.c = o58Var;
        this.d = o58Var2;
        this.e = o58Var3;
        this.b = i;
        this.f = xefVar;
        this.h = egeVar;
    }

    public /* synthetic */ wf(ane aneVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, gk9 gk9Var) {
        this.a = (byte) 2;
        this.c = aneVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = gk9Var;
    }

    public /* synthetic */ wf(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
