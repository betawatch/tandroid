// default package

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw1 implements pic {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yw1(pa8 pa8Var, boolean z, ea9 ea9Var, View view) {
        this.c = pa8Var;
        this.b = z;
        this.d = ea9Var;
        this.e = view;
    }

    @Override // pic
    public final void a(Object obj) {
        aa9 aa9Var;
        TLRPC.Document e;
        b41 b41Var;
        int i;
        int i2;
        String str;
        byte b = this.a;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                int i3 = ChatActivityEnterView.Y7;
                ((pd) obj3).dismiss();
                g15 g15Var = new g15(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, lo0.d(lo0.c(1, (List) obj)), null);
                g15Var.V0(z);
                g15Var.show();
                break;
            case 1:
                pa8 pa8Var = (pa8) obj4;
                ea9 ea9Var = (ea9) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                nb8 nb8Var = pa8Var.a;
                if (!z || ea9Var.f == null) {
                    aa9Var = new aa9(view.getContext(), null, nb8Var.Z1, null, view, nb8Var.getMeasuredWidth() / 2.0f, nb8Var.getMeasuredHeight() / 2.0f, ea9Var, nb8Var.w2, 2, true);
                } else {
                    try {
                        nb8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    aa9Var = new aa9(view.getContext(), null, nb8Var.Z1, null, view, nb8Var.getMeasuredWidth() / 2.0f, nb8Var.getMeasuredHeight() / 2.0f, ea9Var, nb8Var.w2, 0, true);
                }
                aa9.B = aa9Var;
                x99 x99Var = aa9Var.i;
                x99Var.setTag(R.id.parent_tag, 1);
                nb8Var.addView(x99Var);
                mb8 mb8Var = nb8Var.I1;
                aa9Var.s = true;
                aa9Var.y = System.currentTimeMillis();
                String str2 = ea9Var.f;
                int i4 = nb8Var.w2;
                if (str2 != null) {
                    e = gw6.d0(i4).V(ea9Var.f);
                    ada a = ada.a(nb8Var.v1, ea9Var.f);
                    a.H = mb8Var.a;
                    a.Q = l.longValue();
                    cda.B(nb8Var.w2).q0(a);
                } else {
                    e = dm.e(i4, ea9Var.g);
                    String V = s87.V(e, null, null);
                    if (V == null) {
                        if (nb8Var.Z1.getReactionsWindow() != null) {
                            nb8Var.Z1.getReactionsWindow().e();
                        }
                        nb8Var.k0();
                        break;
                    } else {
                        ada a2 = ada.a(nb8Var.v1, V);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = ea9Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = V.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = mb8Var.a;
                        a2.Q = l.longValue();
                        cda.B(nb8Var.w2).q0(a2);
                    }
                }
                if (l.longValue() <= 0) {
                    t31 r = new b41(nb8Var.W0, nb8Var.v0).r(e, of6.M0(2131746103, null), of6.M0(2131743190, null), new u58(pa8Var, (byte) 6));
                    r.j = 5000;
                    r.j();
                }
                if (nb8Var.Z1.getReactionsWindow() != null) {
                    nb8Var.Z1.getReactionsWindow().e();
                }
                nb8Var.k0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                w73 w73Var = (w73) obj2;
                nb8 nb8Var2 = ((hb8) obj4).x;
                sa8 sa8Var = nb8Var2.W0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = nb8Var2.w1;
                    i = R.raw.chats_archived;
                    int i5 = R.raw.contact_check;
                    if (z2) {
                        b41 b41Var2 = new b41(sa8Var, w73Var);
                        if (z) {
                            str = of6.M0(2131744222, null);
                        } else {
                            String M0 = of6.M0(2131744370, null);
                            i5 = R.raw.chats_archived;
                            str = M0;
                        }
                        b41Var2.Q(i5, 36, str).j();
                        break;
                    } else if (z) {
                        new b41(sa8Var, w73Var).I(R.raw.contact_check, of6.M0(2131744224, null), of6.M0(2131744223, null)).j();
                        break;
                    } else {
                        b41Var = new b41(sa8Var, w73Var);
                        i2 = 2131744094;
                    }
                } else {
                    b41Var = new b41(sa8Var, w73Var);
                    i = R.raw.error;
                    i2 = 2131743520;
                }
                wt2.v(null, i2, b41Var, i, 36);
                break;
        }
    }

    public /* synthetic */ yw1(hb8 hb8Var, TL_stories.StoryItem storyItem, boolean z, w73 w73Var) {
        this.c = hb8Var;
        this.d = storyItem;
        this.b = z;
        this.e = w73Var;
    }

    public /* synthetic */ yw1(ChatActivityEnterView chatActivityEnterView, pd pdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = pdVar;
        this.e = user;
        this.b = z;
    }
}
