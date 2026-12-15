// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yj5 extends dg9 {
    public final Context c;
    public final /* synthetic */ ck5 d;

    public yj5(ck5 ck5Var, Context context) {
        this.d = ck5Var;
        this.c = context;
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        View view = fh9Var.a;
        if ((view instanceof fq6) && this.d.V1.contains(Long.valueOf(((fq6) view).getUserId()))) {
            return false;
        }
        int i = fh9Var.f;
        return i == 0 || i == 1;
    }

    @Override // jg9
    public final int b() {
        return this.d.h2;
    }

    @Override // jg9
    public final int d(int i) {
        ck5 ck5Var = this.d;
        if (i >= ck5Var.a2 && i < ck5Var.b2) {
            return 0;
        }
        if (i >= ck5Var.d2 && i < ck5Var.e2) {
            return 0;
        }
        if (i == ck5Var.Y1) {
            return 1;
        }
        if (i == ck5Var.f2 || i == ck5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == ck5Var.Z1) {
            return 4;
        }
        return i == ck5Var.g2 ? 5 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TLObject tLObject;
        int i2;
        ck5 ck5Var = this.d;
        ArrayList arrayList = ck5Var.N1;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 == 0) {
            fq6 fq6Var = (fq6) view;
            fq6Var.setTag(Integer.valueOf(i));
            int i4 = ck5Var.a2;
            if (i < i4 || i >= ck5Var.b2) {
                int i5 = ck5Var.d2;
                tLObject = (i < i5 || i >= ck5Var.e2) ? null : (TLObject) ck5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < ck5Var.a2 || i >= (i2 = ck5Var.b2)) {
                i2 = ck5Var.e2;
            }
            TLRPC.User X1 = mj7.s1(ck5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? bb7.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                fq6Var.setCustomImageVisible(ck5Var.V1.contains(Long.valueOf(X1.id)));
                fq6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            cq6 cq6Var = (cq6) view;
            if (i == ck5Var.Y1) {
                if ((!ck5Var.S1 || ck5Var.T1) && ck5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                cq6Var.b(R.drawable.msg_link, 7, ii6.M0(2131742944, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            vb5 vb5Var = (vb5) view;
            if (i == ck5Var.f2) {
                vb5Var.setText(ii6.M0(2131752300, null));
            } else if (i == ck5Var.c2) {
                if (ck5Var.X1) {
                    vb5Var.setText(ii6.M0(2131742282, null));
                } else {
                    vb5Var.setText(ii6.M0(2131749177, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [cq6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, vb5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [ro4] */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        fq6 fq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? cq6Var = new cq6(context, null);
                int i2 = eyb.Yg;
                cq6Var.a(i2, i2);
                cq6Var.setDividerColor(eyb.Pg);
                fq6Var = cq6Var;
            } else if (i == 2) {
                ?? vb5Var = new vb5(context, null);
                gzb.h(eyb.Sg, null, vb5Var);
                vb5Var.setTextColor(eyb.zh);
                fq6Var = vb5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new rg9(-1, bm.M(56.0f)));
                fq6Var = view;
            } else if (i != 5) {
                fq6Var = new View(context);
            } else {
                ?? ro4Var = new ro4(context, null);
                ro4Var.setViewType(6);
                ro4Var.setIsSingleCell(true);
                ro4Var.e(eyb.Og, eyb.Ah, eyb.Sg);
                fq6Var = ro4Var;
            }
        } else {
            fq6 fq6Var2 = new fq6(this.c, 6, 2, false, null);
            fq6Var2.setCustomRightImage(R.drawable.msg_invited);
            fq6Var2.setNameColor(eyb.v0(null, eyb.Wg, false));
            int v0 = eyb.v0(null, eyb.Ug, false);
            int v02 = eyb.v0(null, eyb.Yg, false);
            fq6Var2.P = true;
            fq6Var2.I = v0;
            fq6Var2.J = v02;
            fq6Var2.setDividerColor(eyb.Pg);
            fq6Var = fq6Var2;
        }
        return new of9(fq6Var);
    }
}
