// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vj5 extends zf9 {
    public final Context c;
    public final /* synthetic */ zj5 d;

    public vj5(zj5 zj5Var, Context context) {
        this.d = zj5Var;
        this.c = context;
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        View view = bh9Var.a;
        if ((view instanceof cq6) && this.d.V1.contains(Long.valueOf(((cq6) view).getUserId()))) {
            return false;
        }
        int i = bh9Var.f;
        return i == 0 || i == 1;
    }

    @Override // fg9
    public final int b() {
        return this.d.h2;
    }

    @Override // fg9
    public final int d(int i) {
        zj5 zj5Var = this.d;
        if (i >= zj5Var.a2 && i < zj5Var.b2) {
            return 0;
        }
        if (i >= zj5Var.d2 && i < zj5Var.e2) {
            return 0;
        }
        if (i == zj5Var.Y1) {
            return 1;
        }
        if (i == zj5Var.f2 || i == zj5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == zj5Var.Z1) {
            return 4;
        }
        return i == zj5Var.g2 ? 5 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        TLObject tLObject;
        int i2;
        zj5 zj5Var = this.d;
        ArrayList arrayList = zj5Var.N1;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 == 0) {
            cq6 cq6Var = (cq6) view;
            cq6Var.setTag(Integer.valueOf(i));
            int i4 = zj5Var.a2;
            if (i < i4 || i >= zj5Var.b2) {
                int i5 = zj5Var.d2;
                tLObject = (i < i5 || i >= zj5Var.e2) ? null : (TLObject) zj5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < zj5Var.a2 || i >= (i2 = zj5Var.b2)) {
                i2 = zj5Var.e2;
            }
            TLRPC.User X1 = ij7.s1(zj5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? xa7.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                cq6Var.setCustomImageVisible(zj5Var.V1.contains(Long.valueOf(X1.id)));
                cq6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            zp6 zp6Var = (zp6) view;
            if (i == zj5Var.Y1) {
                if ((!zj5Var.S1 || zj5Var.T1) && zj5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                zp6Var.b(R.drawable.msg_link, 7, fi6.M0(2131742944, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            sb5 sb5Var = (sb5) view;
            if (i == zj5Var.f2) {
                sb5Var.setText(fi6.M0(2131752300, null));
            } else if (i == zj5Var.c2) {
                if (zj5Var.X1) {
                    sb5Var.setText(fi6.M0(2131742282, null));
                } else {
                    sb5Var.setText(fi6.M0(2131749177, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [zp6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, sb5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [oo4] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        cq6 cq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? zp6Var = new zp6(context, null);
                int i2 = vxb.Yg;
                zp6Var.a(i2, i2);
                zp6Var.setDividerColor(vxb.Pg);
                cq6Var = zp6Var;
            } else if (i == 2) {
                ?? sb5Var = new sb5(context, null);
                xyb.h(vxb.Sg, null, sb5Var);
                sb5Var.setTextColor(vxb.zh);
                cq6Var = sb5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new ng9(-1, bm.M(56.0f)));
                cq6Var = view;
            } else if (i != 5) {
                cq6Var = new View(context);
            } else {
                ?? oo4Var = new oo4(context, null);
                oo4Var.setViewType(6);
                oo4Var.setIsSingleCell(true);
                oo4Var.e(vxb.Og, vxb.Ah, vxb.Sg);
                cq6Var = oo4Var;
            }
        } else {
            cq6 cq6Var2 = new cq6(this.c, 6, 2, false, null);
            cq6Var2.setCustomRightImage(R.drawable.msg_invited);
            cq6Var2.setNameColor(vxb.v0(null, vxb.Wg, false));
            int v0 = vxb.v0(null, vxb.Ug, false);
            int v02 = vxb.v0(null, vxb.Yg, false);
            cq6Var2.P = true;
            cq6Var2.I = v0;
            cq6Var2.J = v02;
            cq6Var2.setDividerColor(vxb.Pg);
            cq6Var = cq6Var2;
        }
        return new kf9(cq6Var);
    }
}
