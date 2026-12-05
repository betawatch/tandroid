// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zb2 extends sd9 {
    public final Context c;
    public final /* synthetic */ cc2 d;

    public zb2(cc2 cc2Var, Context context) {
        this.d = cc2Var;
        this.c = context;
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 0 || i == 2;
    }

    @Override // yd9
    public final int b() {
        cc2 cc2Var = this.d;
        if (!cc2Var.x || cc2Var.y) {
            return cc2Var.N;
        }
        return 0;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        cc2 cc2Var = this.d;
        if (i == cc2Var.G || i == cc2Var.J) {
            return 2;
        }
        if (i < cc2Var.H || i >= cc2Var.I) {
            return i == cc2Var.L ? 4 : 1;
        }
        return 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        cc2 cc2Var = this.d;
        boolean z = cc2Var.s;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            wn6 wn6Var = (wn6) view;
            wn6Var.setTag(Integer.valueOf(i));
            TLRPC.Chat chat = (TLRPC.Chat) cc2Var.w.get(i - cc2Var.H);
            String K = ne2.K(chat, false);
            wn6Var.c(chat, null, TextUtils.isEmpty(K) ? null : a10.i("@", K), (i == cc2Var.I - 1 && cc2Var.h.linked_chat_id == 0) ? false : true);
            return;
        }
        if (i2 == 1) {
            tsb tsbVar = (tsb) view;
            if (i == cc2Var.M) {
                tsbVar.setText(ag6.M0(2131752261, null));
                return;
            } else {
                if (i == cc2Var.K) {
                    if (z) {
                        tsbVar.setText(ag6.M0(2131751344, null));
                        return;
                    } else {
                        tsbVar.setText(ag6.M0(2131751340, null));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 2) {
            tn6 tn6Var = (tn6) view;
            if (!z) {
                int i3 = lvb.p7;
                tn6Var.a(i3, i3);
                tn6Var.b(R.drawable.msg_remove, 5, ag6.M0(2131751330, null), false);
            } else if (cc2Var.h.linked_chat_id == 0) {
                tn6Var.a(lvb.v6, lvb.u6);
                tn6Var.b(R.drawable.msg_groups, 5, ag6.M0(2131751342, null), true);
            } else {
                int i4 = lvb.p7;
                tn6Var.a(i4, i4);
                tn6Var.b(R.drawable.msg_remove, 5, ag6.M0(2131751328, null), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout wn6Var;
        cc2 cc2Var = this.d;
        boolean z = cc2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                wn6Var = new tsb(context);
            } else if (i == 2) {
                wn6Var = new tn6(context);
            } else if (i != 4) {
                vb2 vb2Var = new vb2(context);
                ub2 ub2Var = new ub2(context);
                ub2Var.c = nic.t0;
                ub2Var.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                ub2Var.setOrientation(1);
                bf0 bf0Var = new bf0(context);
                ub2Var.a = bf0Var;
                kf6 kf6Var = new kf6(bf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", pl.M(104.0f), pl.M(104.0f));
                ub2Var.b = kf6Var;
                bf0Var.setImageDrawable(kf6Var);
                ub2Var.addView(bf0Var, j0f.t(rt7.o1, rt7.o1, 49, 0, 2, 0, 0));
                vb2Var.addView(ub2Var, j0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                jwb.X(textView, lvb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (z) {
                    TLRPC.ChatFull chatFull = cc2Var.h;
                    if (chatFull == null || chatFull.linked_chat_id == 0) {
                        textView.setText(ag6.M0(2131751343, null));
                    } else {
                        TLRPC.Chat M0 = cc2Var.getMessagesController().M0(Long.valueOf(cc2Var.h.linked_chat_id));
                        if (M0 != null) {
                            io9.q("DiscussionChannelGroupSetHelp2", null, 2131751345, new Object[]{M0.title}, textView);
                        }
                    }
                } else {
                    TLRPC.Chat M02 = cc2Var.getMessagesController().M0(Long.valueOf(cc2Var.h.linked_chat_id));
                    if (M02 != null) {
                        io9.q("DiscussionGroupHelp", null, 2131751341, new Object[]{M02.title}, textView);
                    }
                }
                vb2Var.addView(textView, j0f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                vb2Var.setTag(-33024);
                wn6Var = vb2Var;
            } else {
                TLRPC.Chat chat = z ? (TLRPC.Chat) cc2Var.w.get(0) : cc2Var.f;
                yb2 yb2Var = new yb2(this, context, chat, chat);
                cc2Var.E = yb2Var;
                wn6Var = yb2Var;
            }
        } else {
            wn6Var = new wn6(this.c, 6, 2, false, null);
        }
        return new dd9(wn6Var);
    }
}
