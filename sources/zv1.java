// default package

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv1 implements ngc {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zv1(w88 w88Var, boolean z, k89 k89Var, View view) {
        this.c = w88Var;
        this.b = z;
        this.d = k89Var;
        this.e = view;
    }

    @Override // ngc
    public final void a(Object obj) {
        g89 g89Var;
        TLRPC.Document e;
        e31 e31Var;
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
                int i3 = ChatActivityEnterView.X7;
                ((id) obj3).dismiss();
                qz4 qz4Var = new qz4(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, on0.d(on0.c(1, (List) obj)), null);
                qz4Var.b1(z);
                qz4Var.show();
                break;
            case 1:
                w88 w88Var = (w88) obj4;
                k89 k89Var = (k89) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                t98 t98Var = w88Var.a;
                if (!z || k89Var.f == null) {
                    g89Var = new g89(view.getContext(), null, t98Var.V1, null, view, t98Var.getMeasuredWidth() / 2.0f, t98Var.getMeasuredHeight() / 2.0f, k89Var, t98Var.s2, 2, true);
                } else {
                    try {
                        t98Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    g89Var = new g89(view.getContext(), null, t98Var.V1, null, view, t98Var.getMeasuredWidth() / 2.0f, t98Var.getMeasuredHeight() / 2.0f, k89Var, t98Var.s2, 0, true);
                }
                g89.B = g89Var;
                d89 d89Var = g89Var.i;
                d89Var.setTag(R.id.parent_tag, 1);
                t98Var.addView(d89Var);
                s98 s98Var = t98Var.E1;
                g89Var.s = true;
                g89Var.y = System.currentTimeMillis();
                String str2 = k89Var.f;
                int i4 = t98Var.s2;
                if (str2 != null) {
                    e = qu6.d0(i4).V(k89Var.f);
                    iba a = iba.a(t98Var.r1, k89Var.f);
                    a.H = s98Var.a;
                    a.Q = l.longValue();
                    kba.B(t98Var.s2).q0(a);
                } else {
                    e = wl.e(i4, k89Var.g);
                    String V = a77.V(e, null, null);
                    if (V == null) {
                        if (t98Var.V1.getReactionsWindow() != null) {
                            t98Var.V1.getReactionsWindow().e();
                        }
                        t98Var.i0();
                        break;
                    } else {
                        iba a2 = iba.a(t98Var.r1, V);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = k89Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = V.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = s98Var.a;
                        a2.Q = l.longValue();
                        kba.B(t98Var.s2).q0(a2);
                    }
                }
                if (l.longValue() <= 0) {
                    w21 r = new e31(t98Var.S0, t98Var.r0).r(e, xd6.M0(2131746108, null), xd6.M0(2131743196, null), new a68(w88Var, (byte) 3));
                    r.j = 5000;
                    r.j();
                }
                if (t98Var.V1.getReactionsWindow() != null) {
                    t98Var.V1.getReactionsWindow().e();
                }
                t98Var.i0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                j63 j63Var = (j63) obj2;
                t98 t98Var2 = ((o98) obj4).x;
                z88 z88Var = t98Var2.S0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = t98Var2.s1;
                    i = R.raw.chats_archived;
                    int i5 = R.raw.contact_check;
                    if (z2) {
                        e31 e31Var2 = new e31(z88Var, j63Var);
                        if (z) {
                            str = xd6.M0(2131744228, null);
                        } else {
                            String M0 = xd6.M0(2131744376, null);
                            i5 = R.raw.chats_archived;
                            str = M0;
                        }
                        e31Var2.Q(i5, 36, str).j();
                        break;
                    } else if (z) {
                        new e31(z88Var, j63Var).I(R.raw.contact_check, xd6.M0(2131744230, null), xd6.M0(2131744229, null)).j();
                        break;
                    } else {
                        e31Var = new e31(z88Var, j63Var);
                        i2 = 2131744100;
                    }
                } else {
                    e31Var = new e31(z88Var, j63Var);
                    i = R.raw.error;
                    i2 = 2131743526;
                }
                ls2.u(null, i2, e31Var, i, 36);
                break;
        }
    }

    public /* synthetic */ zv1(o98 o98Var, TL_stories.StoryItem storyItem, boolean z, j63 j63Var) {
        this.c = o98Var;
        this.d = storyItem;
        this.b = z;
        this.e = j63Var;
    }

    public /* synthetic */ zv1(ChatActivityEnterView chatActivityEnterView, id idVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = idVar;
        this.e = user;
        this.b = z;
    }
}
