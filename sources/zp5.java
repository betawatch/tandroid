// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zp5 extends to9 {
    public final Context c;
    public final /* synthetic */ dq5 d;

    public zp5(dq5 dq5Var, Context context) {
        this.d = dq5Var;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        View view = vp9Var.a;
        if ((view instanceof yw6) && this.d.Y1.contains(Long.valueOf(((yw6) view).getUserId()))) {
            return false;
        }
        int i = vp9Var.f;
        return i == 0 || i == 1;
    }

    @Override // zo9
    public final int b() {
        return this.d.k2;
    }

    @Override // zo9
    public final int d(int i) {
        dq5 dq5Var = this.d;
        if (i >= dq5Var.d2 && i < dq5Var.e2) {
            return 0;
        }
        if (i >= dq5Var.g2 && i < dq5Var.h2) {
            return 0;
        }
        if (i == dq5Var.b2) {
            return 1;
        }
        if (i == dq5Var.i2 || i == dq5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == dq5Var.c2) {
            return 4;
        }
        return i == dq5Var.j2 ? 5 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TLObject tLObject;
        int i2;
        dq5 dq5Var = this.d;
        ArrayList arrayList = dq5Var.Q1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 == 0) {
            yw6 yw6Var = (yw6) view;
            yw6Var.setTag(Integer.valueOf(i));
            int i4 = dq5Var.d2;
            if (i < i4 || i >= dq5Var.e2) {
                int i5 = dq5Var.g2;
                tLObject = (i < i5 || i >= dq5Var.h2) ? null : (TLObject) dq5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < dq5Var.d2 || i >= (i2 = dq5Var.e2)) {
                i2 = dq5Var.h2;
            }
            TLRPC.User a2 = pq7.v1(dq5Var.a).a2(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? fi7.F1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (a2 != null) {
                yw6Var.setCustomImageVisible(dq5Var.Y1.contains(Long.valueOf(a2.id)));
                yw6Var.c(a2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            vw6 vw6Var = (vw6) view;
            if (i == dq5Var.b2) {
                if ((!dq5Var.V1 || dq5Var.W1) && dq5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                vw6Var.b(R.drawable.msg_link, 7, xo6.M0(2131742832, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            vh5 vh5Var = (vh5) view;
            if (i == dq5Var.i2) {
                vh5Var.setText(xo6.M0(2131752265, null));
            } else if (i == dq5Var.f2) {
                if (dq5Var.a2) {
                    vh5Var.setText(xo6.M0(2131742168, null));
                } else {
                    vh5Var.setText(xo6.M0(2131749095, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [vw6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, vh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [pt4] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        yw6 yw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? vw6Var = new vw6(context, null);
                int i2 = l8c.Yg;
                vw6Var.a(i2, i2);
                vw6Var.setDividerColor(l8c.Pg);
                yw6Var = vw6Var;
            } else if (i == 2) {
                ?? vh5Var = new vh5(context, null);
                n9c.h(l8c.Sg, null, vh5Var);
                vh5Var.setTextColor(l8c.zh);
                yw6Var = vh5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                yw6Var = view;
            } else if (i != 5) {
                yw6Var = new View(context);
            } else {
                ?? pt4Var = new pt4(context, null);
                pt4Var.setViewType(6);
                pt4Var.setIsSingleCell(true);
                pt4Var.e(l8c.Og, l8c.Ah, l8c.Sg);
                yw6Var = pt4Var;
            }
        } else {
            yw6 yw6Var2 = new yw6(6, 2, null, this.c, false);
            yw6Var2.setCustomRightImage(R.drawable.msg_invited);
            yw6Var2.setNameColor(l8c.v0(null, l8c.Wg, false));
            int v0 = l8c.v0(null, l8c.Ug, false);
            int v02 = l8c.v0(null, l8c.Yg, false);
            yw6Var2.S = true;
            yw6Var2.L = v0;
            yw6Var2.M = v02;
            yw6Var2.setDividerColor(l8c.Pg);
            yw6Var = yw6Var2;
        }
        return new eo9(yw6Var);
    }
}
