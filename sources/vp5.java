// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vp5 extends tn9 {
    public final Context c;
    public final /* synthetic */ zp5 d;

    public vp5(zp5 zp5Var, Context context) {
        this.d = zp5Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        View view = vo9Var.a;
        if ((view instanceof ww6) && this.d.Y1.contains(Long.valueOf(((ww6) view).getUserId()))) {
            return false;
        }
        int i = vo9Var.f;
        return i == 0 || i == 1;
    }

    @Override // zn9
    public final int b() {
        return this.d.k2;
    }

    @Override // zn9
    public final int d(int i) {
        zp5 zp5Var = this.d;
        if (i >= zp5Var.d2 && i < zp5Var.e2) {
            return 0;
        }
        if (i >= zp5Var.g2 && i < zp5Var.h2) {
            return 0;
        }
        if (i == zp5Var.b2) {
            return 1;
        }
        if (i == zp5Var.i2 || i == zp5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == zp5Var.c2) {
            return 4;
        }
        return i == zp5Var.j2 ? 5 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        TLObject tLObject;
        int i2;
        zp5 zp5Var = this.d;
        ArrayList arrayList = zp5Var.Q1;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 == 0) {
            ww6 ww6Var = (ww6) view;
            ww6Var.setTag(Integer.valueOf(i));
            int i4 = zp5Var.d2;
            if (i < i4 || i >= zp5Var.e2) {
                int i5 = zp5Var.g2;
                tLObject = (i < i5 || i >= zp5Var.h2) ? null : (TLObject) zp5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < zp5Var.d2 || i >= (i2 = zp5Var.e2)) {
                i2 = zp5Var.h2;
            }
            TLRPC.User b2 = cq7.w1(zp5Var.a).b2(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? qh7.F1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (b2 != null) {
                ww6Var.setCustomImageVisible(zp5Var.Y1.contains(Long.valueOf(b2.id)));
                ww6Var.c(b2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            sw6 sw6Var = (sw6) view;
            if (i == zp5Var.b2) {
                if ((!zp5Var.V1 || zp5Var.W1) && zp5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                sw6Var.b(R.drawable.msg_link, 7, uo6.M0(2131742835, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            rh5 rh5Var = (rh5) view;
            if (i == zp5Var.i2) {
                rh5Var.setText(uo6.M0(2131752265, null));
            } else if (i == zp5Var.f2) {
                if (zp5Var.a2) {
                    rh5Var.setText(uo6.M0(2131742171, null));
                } else {
                    rh5Var.setText(uo6.M0(2131749098, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [sw6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, rh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [nt4] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        ww6 ww6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? sw6Var = new sw6(context, null);
                int i2 = d7c.Yg;
                sw6Var.a(i2, i2);
                sw6Var.setDividerColor(d7c.Pg);
                ww6Var = sw6Var;
            } else if (i == 2) {
                ?? rh5Var = new rh5(context, null);
                f8c.h(d7c.Sg, null, rh5Var);
                rh5Var.setTextColor(d7c.zh);
                ww6Var = rh5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                ww6Var = view;
            } else if (i != 5) {
                ww6Var = new View(context);
            } else {
                ?? nt4Var = new nt4(context, null);
                nt4Var.setViewType(6);
                nt4Var.setIsSingleCell(true);
                nt4Var.e(d7c.Og, d7c.Ah, d7c.Sg);
                ww6Var = nt4Var;
            }
        } else {
            ww6 ww6Var2 = new ww6(6, 2, null, this.c, false);
            ww6Var2.setCustomRightImage(R.drawable.msg_invited);
            ww6Var2.setNameColor(d7c.v0(null, d7c.Wg, false));
            int v0 = d7c.v0(null, d7c.Ug, false);
            int v02 = d7c.v0(null, d7c.Yg, false);
            ww6Var2.S = true;
            ww6Var2.L = v0;
            ww6Var2.M = v02;
            ww6Var2.setDividerColor(d7c.Pg);
            ww6Var = ww6Var2;
        }
        return new en9(ww6Var);
    }
}
