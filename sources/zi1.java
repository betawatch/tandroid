// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi1 implements ege {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zi1(int i, long j, d01 d01Var, c1c c1cVar, bqd bqdVar, Context context) {
        this.d = i;
        this.f = c1cVar;
        this.g = d01Var;
        this.c = context;
        this.b = j;
        this.e = bqdVar;
    }

    @Override // ege
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder X2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                c1c c1cVar = (c1c) obj5;
                d01 d01Var = (d01) obj4;
                Context context = (Context) obj3;
                bqd bqdVar = (bqd) obj2;
                c1c c1cVar2 = (c1c) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (c1cVar2 != null) {
                    d01Var.dismiss();
                    kj1.S0(context, i2, c1cVar2, j2, bqdVar);
                    break;
                } else {
                    TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(c1cVar.bot_id));
                    if (b2 != null) {
                        wp7.w1(i2).k3(b2, 0, true, new xi1(d01Var, context, i2, j2, bqdVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 1:
                cn7 cn7Var = (cn7) obj5;
                Context context2 = (Context) obj3;
                bqd bqdVar2 = (bqd) obj2;
                w51 w51Var = (w51) obj4;
                String str = (String) obj;
                if (str != null) {
                    e88.g(j);
                    cn7Var.run();
                    w88.v(context2, this.d, bqdVar2, w51Var, str, null);
                    break;
                }
                break;
            case 2:
                hdb hdbVar = (hdb) obj5;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                xm7 xm7Var = (xm7) obj2;
                Boolean bool = (Boolean) obj;
                ((jt2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    w51 U0 = hdbVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    U0.Q(R.raw.error, 36, oo6.a0(null, null, 2131749484, cz6.l(tL_starGiftUnique.num, ',', sb))).j();
                    xm7Var.a(Boolean.FALSE);
                    break;
                } else {
                    int i3 = this.d;
                    tfb.v(i3, false).M(j);
                    w88.z(i3, tL_starGiftUnique.slug, false, new jt2(hdbVar, xm7Var, i3, tL_starGiftUnique, (byte) 7));
                    break;
                }
            default:
                clc clcVar = (clc) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                clc clcVar2 = (clc) obj;
                h2e h2eVar = ((t1e) obj5).b;
                if (clcVar2 != null) {
                    clcVar.missing_invitees.addAll(clcVar2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (!clcVar.missing_invitees.isEmpty()) {
                        TLRPC.Chat O0 = h2eVar.getMessagesController().O0(Long.valueOf(j));
                        i = ((e) h2eVar).currentAccount;
                        dl.f(i, O0, clcVar);
                        break;
                    } else {
                        w51 b0 = w51.b0(h2eVar);
                        TLRPC.Chat O02 = h2eVar.getMessagesController().O0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            X2 = null;
                        } else if (arrayList.size() != 1) {
                            X2 = xg2.V(O02) ? an.X2(oo6.G(arrayList.size(), "AddedMembersToChannel", new Object[0])) : an.X2(oo6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        } else if (xg2.V(O02)) {
                            X2 = an.X2(oo6.a0("HasBeenAddedToChannel", null, 2131749006, "**" + nee.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        } else {
                            X2 = an.X2(oo6.a0("HasBeenAddedToGroup", null, 2131749005, "**" + nee.k((TLRPC.User) arrayList.get(0), true) + "**"));
                        }
                        b0.V(arrayList, X2, null, null).j();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zi1(long j, cn7 cn7Var, Context context, int i, bqd bqdVar, w51 w51Var) {
        this.b = j;
        this.f = cn7Var;
        this.c = context;
        this.d = i;
        this.e = bqdVar;
        this.g = w51Var;
    }

    public /* synthetic */ zi1(hdb hdbVar, jt2 jt2Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, xm7 xm7Var, int i, long j) {
        this.f = hdbVar;
        this.g = jt2Var;
        this.c = tL_starGiftUnique;
        this.e = xm7Var;
        this.d = i;
        this.b = j;
    }

    public /* synthetic */ zi1(t1e t1eVar, clc clcVar, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = t1eVar;
        this.g = clcVar;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }
}
