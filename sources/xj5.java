// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xj5 extends cg9 {
    public final Context c;
    public final /* synthetic */ bk5 d;

    public xj5(bk5 bk5Var, Context context) {
        this.d = bk5Var;
        this.c = context;
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        View view = eh9Var.a;
        if ((view instanceof eq6) && this.d.V1.contains(Long.valueOf(((eq6) view).getUserId()))) {
            return false;
        }
        int i = eh9Var.f;
        return i == 0 || i == 1;
    }

    @Override // ig9
    public final int b() {
        return this.d.h2;
    }

    @Override // ig9
    public final int d(int i) {
        bk5 bk5Var = this.d;
        if (i >= bk5Var.a2 && i < bk5Var.b2) {
            return 0;
        }
        if (i >= bk5Var.d2 && i < bk5Var.e2) {
            return 0;
        }
        if (i == bk5Var.Y1) {
            return 1;
        }
        if (i == bk5Var.f2 || i == bk5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == bk5Var.Z1) {
            return 4;
        }
        return i == bk5Var.g2 ? 5 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        TLObject tLObject;
        int i2;
        bk5 bk5Var = this.d;
        ArrayList arrayList = bk5Var.N1;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 == 0) {
            eq6 eq6Var = (eq6) view;
            eq6Var.setTag(Integer.valueOf(i));
            int i4 = bk5Var.a2;
            if (i < i4 || i >= bk5Var.b2) {
                int i5 = bk5Var.d2;
                tLObject = (i < i5 || i >= bk5Var.e2) ? null : (TLObject) bk5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < bk5Var.a2 || i >= (i2 = bk5Var.b2)) {
                i2 = bk5Var.e2;
            }
            TLRPC.User X1 = lj7.s1(bk5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? ab7.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                eq6Var.setCustomImageVisible(bk5Var.V1.contains(Long.valueOf(X1.id)));
                eq6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            bq6 bq6Var = (bq6) view;
            if (i == bk5Var.Y1) {
                if ((!bk5Var.S1 || bk5Var.T1) && bk5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                bq6Var.b(R.drawable.msg_link, 7, hi6.M0(2131742944, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            ub5 ub5Var = (ub5) view;
            if (i == bk5Var.f2) {
                ub5Var.setText(hi6.M0(2131752300, null));
            } else if (i == bk5Var.c2) {
                if (bk5Var.X1) {
                    ub5Var.setText(hi6.M0(2131742282, null));
                } else {
                    ub5Var.setText(hi6.M0(2131749177, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [bq6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, ub5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [qo4] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        eq6 eq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? bq6Var = new bq6(context, null);
                int i2 = cyb.Yg;
                bq6Var.a(i2, i2);
                bq6Var.setDividerColor(cyb.Pg);
                eq6Var = bq6Var;
            } else if (i == 2) {
                ?? ub5Var = new ub5(context, null);
                ezb.h(cyb.Sg, null, ub5Var);
                ub5Var.setTextColor(cyb.zh);
                eq6Var = ub5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                eq6Var = view;
            } else if (i != 5) {
                eq6Var = new View(context);
            } else {
                ?? qo4Var = new qo4(context, null);
                qo4Var.setViewType(6);
                qo4Var.setIsSingleCell(true);
                qo4Var.e(cyb.Og, cyb.Ah, cyb.Sg);
                eq6Var = qo4Var;
            }
        } else {
            eq6 eq6Var2 = new eq6(this.c, 6, 2, false, null);
            eq6Var2.setCustomRightImage(R.drawable.msg_invited);
            eq6Var2.setNameColor(cyb.v0(null, cyb.Wg, false));
            int v0 = cyb.v0(null, cyb.Ug, false);
            int v02 = cyb.v0(null, cyb.Yg, false);
            eq6Var2.P = true;
            eq6Var2.I = v0;
            eq6Var2.J = v02;
            eq6Var2.setDividerColor(cyb.Pg);
            eq6Var = eq6Var2;
        }
        return new nf9(eq6Var);
    }
}
