// default package

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv1 implements gfc {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zv1(p78 p78Var, boolean z, e79 e79Var, View view) {
        this.c = p78Var;
        this.b = z;
        this.d = e79Var;
        this.e = view;
    }

    @Override // gfc
    public final void a(Object obj) {
        a79 a79Var;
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
                ((hd) obj3).dismiss();
                vy4 vy4Var = new vy4(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, on0.d(on0.c(1, (List) obj)), null);
                vy4Var.b1(z);
                vy4Var.show();
                break;
            case 1:
                p78 p78Var = (p78) obj4;
                e79 e79Var = (e79) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                m88 m88Var = p78Var.a;
                if (!z || e79Var.f == null) {
                    a79Var = new a79(view.getContext(), null, m88Var.P1, null, view, m88Var.getMeasuredWidth() / 2.0f, m88Var.getMeasuredHeight() / 2.0f, e79Var, m88Var.m2, 2, true);
                } else {
                    try {
                        m88Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    a79Var = new a79(view.getContext(), null, m88Var.P1, null, view, m88Var.getMeasuredWidth() / 2.0f, m88Var.getMeasuredHeight() / 2.0f, e79Var, m88Var.m2, 0, true);
                }
                a79.B = a79Var;
                x69 x69Var = a79Var.i;
                x69Var.setTag(R.id.parent_tag, 1);
                m88Var.addView(x69Var);
                l88 l88Var = m88Var.y1;
                a79Var.s = true;
                a79Var.y = System.currentTimeMillis();
                String str2 = e79Var.f;
                int i4 = m88Var.m2;
                if (str2 != null) {
                    e = ot6.d0(i4).V(e79Var.f);
                    caa a = caa.a(m88Var.l1, e79Var.f);
                    a.H = l88Var.a;
                    a.Q = l.longValue();
                    eaa.B(m88Var.m2).q0(a);
                } else {
                    e = vl.e(i4, e79Var.g);
                    String V = y57.V(e, null, null);
                    if (V == null) {
                        if (m88Var.P1.getReactionsWindow() != null) {
                            m88Var.P1.getReactionsWindow().e();
                        }
                        m88Var.i0();
                        break;
                    } else {
                        caa a2 = caa.a(m88Var.l1, V);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = e79Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = V.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = l88Var.a;
                        a2.Q = l.longValue();
                        eaa.B(m88Var.m2).q0(a2);
                    }
                }
                if (l.longValue() <= 0) {
                    w21 r = new e31(m88Var.M0, m88Var.l0).r(e, sc6.M0(2131746108, null), sc6.M0(2131743196, null), new h58(p78Var, (byte) 2));
                    r.j = 5000;
                    r.j();
                }
                if (m88Var.P1.getReactionsWindow() != null) {
                    m88Var.P1.getReactionsWindow().e();
                }
                m88Var.i0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                g63 g63Var = (g63) obj2;
                m88 m88Var2 = ((h88) obj4).x;
                s78 s78Var = m88Var2.M0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = m88Var2.m1;
                    i = R.raw.chats_archived;
                    int i5 = R.raw.contact_check;
                    if (z2) {
                        e31 e31Var2 = new e31(s78Var, g63Var);
                        if (z) {
                            str = sc6.M0(2131744228, null);
                        } else {
                            String M0 = sc6.M0(2131744376, null);
                            i5 = R.raw.chats_archived;
                            str = M0;
                        }
                        e31Var2.Q(i5, 36, str).j();
                        break;
                    } else if (z) {
                        new e31(s78Var, g63Var).I(R.raw.contact_check, sc6.M0(2131744230, null), sc6.M0(2131744229, null)).j();
                        break;
                    } else {
                        e31Var = new e31(s78Var, g63Var);
                        i2 = 2131744100;
                    }
                } else {
                    e31Var = new e31(s78Var, g63Var);
                    i = R.raw.error;
                    i2 = 2131743526;
                }
                ks2.v(null, i2, e31Var, i, 36);
                break;
        }
    }

    public /* synthetic */ zv1(h88 h88Var, TL_stories.StoryItem storyItem, boolean z, g63 g63Var) {
        this.c = h88Var;
        this.d = storyItem;
        this.b = z;
        this.e = g63Var;
    }

    public /* synthetic */ zv1(ChatActivityEnterView chatActivityEnterView, hd hdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = hdVar;
        this.e = user;
        this.b = z;
    }
}
