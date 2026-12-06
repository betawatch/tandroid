// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xh5 extends be9 {
    public final Context c;
    public final /* synthetic */ bi5 d;

    public xh5(bi5 bi5Var, Context context) {
        this.d = bi5Var;
        this.c = context;
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        View view = ef9Var.a;
        if ((view instanceof co6) && this.d.V1.contains(Long.valueOf(((co6) view).getUserId()))) {
            return false;
        }
        int i = ef9Var.f;
        return i == 0 || i == 1;
    }

    @Override // ie9
    public final int b() {
        return this.d.h2;
    }

    @Override // ie9
    public final int d(int i) {
        bi5 bi5Var = this.d;
        if (i >= bi5Var.a2 && i < bi5Var.b2) {
            return 0;
        }
        if (i >= bi5Var.d2 && i < bi5Var.e2) {
            return 0;
        }
        if (i == bi5Var.Y1) {
            return 1;
        }
        if (i == bi5Var.f2 || i == bi5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == bi5Var.Z1) {
            return 4;
        }
        return i == bi5Var.g2 ? 5 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        TLObject tLObject;
        int i2;
        bi5 bi5Var = this.d;
        ArrayList arrayList = bi5Var.N1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 == 0) {
            co6 co6Var = (co6) view;
            co6Var.setTag(Integer.valueOf(i));
            int i4 = bi5Var.a2;
            if (i < i4 || i >= bi5Var.b2) {
                int i5 = bi5Var.d2;
                tLObject = (i < i5 || i >= bi5Var.e2) ? null : (TLObject) bi5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < bi5Var.a2 || i >= (i2 = bi5Var.b2)) {
                i2 = bi5Var.e2;
            }
            TLRPC.User X1 = qh7.s1(bi5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? k97.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                co6Var.setCustomImageVisible(bi5Var.V1.contains(Long.valueOf(X1.id)));
                co6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            zn6 zn6Var = (zn6) view;
            if (i == bi5Var.Y1) {
                if ((!bi5Var.S1 || bi5Var.T1) && bi5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                zn6Var.b(R.drawable.msg_link, 7, fg6.M0(2131742984, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            w95 w95Var = (w95) view;
            if (i == bi5Var.f2) {
                w95Var.setText(fg6.M0(2131752299, null));
            } else if (i == bi5Var.c2) {
                if (bi5Var.X1) {
                    w95Var.setText(fg6.M0(2131742325, null));
                } else {
                    w95Var.setText(fg6.M0(2131749203, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [zn6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, w95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [wn4] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        co6 co6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? zn6Var = new zn6(context, null);
                int i2 = svb.eh;
                zn6Var.a(i2, i2);
                zn6Var.setDividerColor(svb.Vg);
                co6Var = zn6Var;
            } else if (i == 2) {
                ?? w95Var = new w95(context, null);
                qwb.h(svb.Yg, null, w95Var);
                w95Var.setTextColor(svb.Fh);
                co6Var = w95Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                co6Var = view;
            } else if (i != 5) {
                co6Var = new View(context);
            } else {
                ?? wn4Var = new wn4(context, null);
                wn4Var.setViewType(6);
                wn4Var.setIsSingleCell(true);
                wn4Var.e(svb.Ug, svb.Gh, svb.Yg);
                co6Var = wn4Var;
            }
        } else {
            co6 co6Var2 = new co6(this.c, 6, 2, false, null);
            co6Var2.setCustomRightImage(R.drawable.msg_invited);
            co6Var2.setNameColor(svb.x0(null, svb.ch, false));
            int x0 = svb.x0(null, svb.ah, false);
            int x02 = svb.x0(null, svb.eh, false);
            co6Var2.P = true;
            co6Var2.I = x0;
            co6Var2.J = x02;
            co6Var2.setDividerColor(svb.Vg);
            co6Var = co6Var2;
        }
        return new md9(co6Var);
    }
}
