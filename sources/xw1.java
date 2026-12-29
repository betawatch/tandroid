// default package

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xw1(xf8 xf8Var, boolean z, af9 af9Var, View view) {
        this.a = (byte) 2;
        this.c = xf8Var;
        this.b = z;
        this.d = af9Var;
        this.e = view;
    }

    @Override // ubf
    public final void a(Object obj) {
        we9 we9Var;
        TLRPC.Document document;
        v41 v41Var;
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
                float f = ChatActivityEnterView.s9;
                ((ze) obj3).dismiss();
                x45 x45Var = new x45(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((k2d) obj2).id, mp0.d(mp0.c(1, (List) obj)), null);
                x45Var.W0(z);
                x45Var.show();
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                e21 e21Var = (e21) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.I1;
                if (e21Var != null) {
                    e21Var.b();
                }
                if ((l != null ? mk7.w1(launchActivity.S).f2(l.longValue()) : null) != null) {
                    x45 x45Var2 = new x45(launchActivity, iArr[0], l.longValue(), null, null);
                    if (z) {
                        x45Var2.o2 = true;
                        x45Var2.S1.O(false);
                    }
                    x45Var2.show();
                    break;
                } else {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof yv1)) {
                        ((yv1) R).gc();
                        break;
                    }
                }
                break;
            case 2:
                xf8 xf8Var = (xf8) obj4;
                af9 af9Var = (af9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                tg8 tg8Var = xf8Var.a;
                if (!z || af9Var.f == null) {
                    we9Var = new we9(view.getContext(), null, tg8Var.J1, null, view, tg8Var.getMeasuredWidth() / 2.0f, tg8Var.getMeasuredHeight() / 2.0f, af9Var, tg8Var.g2, 2, true);
                    af9Var = af9Var;
                } else {
                    try {
                        tg8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    we9Var = new we9(view.getContext(), null, tg8Var.J1, null, view, tg8Var.getMeasuredWidth() / 2.0f, tg8Var.getMeasuredHeight() / 2.0f, af9Var, tg8Var.g2, 0, true);
                }
                we9.B = we9Var;
                te9 te9Var = we9Var.i;
                te9Var.setTag(R.id.parent_tag, 1);
                tg8Var.addView(te9Var);
                sg8 sg8Var = tg8Var.s1;
                we9Var.s = true;
                we9Var.y = System.currentTimeMillis();
                String str3 = af9Var.f;
                int i3 = tg8Var.g2;
                if (str3 != null) {
                    document = zz6.e0(i3).W(af9Var.f);
                    mha a = mha.a(tg8Var.f1, af9Var.f);
                    a.H = sg8Var.a;
                    a.S = l2.longValue();
                    oha.B(tg8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = cn.e(i3, af9Var.g);
                    String W = dc7.W(e, null, null);
                    if (W == null) {
                        if (tg8Var.J1.getReactionsWindow() != null) {
                            tg8Var.J1.getReactionsWindow().e();
                        }
                        tg8Var.c0();
                        break;
                    } else {
                        mha a2 = mha.a(tg8Var.f1, W);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = af9Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = W.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = sg8Var.a;
                        a2.S = l2.longValue();
                        oha.B(tg8Var.g2).q0(a2);
                        document = e;
                    }
                }
                if (l2.longValue() <= 0) {
                    o41 r = new v41(tg8Var.G0, tg8Var.f0).r(document, fj6.M0(2131745920, null), fj6.M0(2131742963, null), new kv7(xf8Var, (byte) 27));
                    r.j = 5000;
                    r.j();
                }
                if (tg8Var.J1.getReactionsWindow() != null) {
                    tg8Var.J1.getReactionsWindow().e();
                }
                tg8Var.c0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                y73 y73Var = (y73) obj2;
                tg8 tg8Var2 = ((og8) obj4).x;
                ag8 ag8Var = tg8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = tg8Var2.g1;
                    i = R.raw.chats_archived;
                    int i4 = R.raw.contact_check;
                    if (z2) {
                        v41 v41Var2 = new v41(ag8Var, y73Var);
                        if (z) {
                            str = fj6.M0(2131743998, null);
                        } else {
                            String M0 = fj6.M0(2131744147, null);
                            i4 = R.raw.chats_archived;
                            str = M0;
                        }
                        v41Var2.Q(i4, 36, str).j();
                        break;
                    } else if (z) {
                        new v41(ag8Var, y73Var).I(R.raw.contact_check, fj6.M0(2131744000, null), fj6.M0(2131743999, null)).j();
                        break;
                    } else {
                        v41Var = new v41(ag8Var, y73Var);
                        i2 = 2131743870;
                    }
                } else {
                    v41Var = new v41(ag8Var, y73Var);
                    i = R.raw.error;
                    i2 = 2131743294;
                }
                eu2.v(null, i2, v41Var, i, 36);
                break;
        }
    }

    public /* synthetic */ xw1(og8 og8Var, TL_stories.StoryItem storyItem, boolean z, y73 y73Var) {
        this.a = (byte) 3;
        this.c = og8Var;
        this.d = storyItem;
        this.b = z;
        this.e = y73Var;
    }

    public /* synthetic */ xw1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
