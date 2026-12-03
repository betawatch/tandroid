// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class v8a implements bc9 {
    public final /* synthetic */ gib a;
    public final /* synthetic */ j9a b;

    public v8a(j9a j9aVar, gib gibVar) {
        this.b = j9aVar;
        this.a = gibVar;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final yg7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        j9a j9aVar = this.b;
        w73 w73Var = j9aVar.s;
        int i2 = j9aVar.w;
        if (!(view instanceof m89)) {
            return false;
        }
        final m89 m89Var = (m89) view;
        gib gibVar = this.a;
        if (gibVar.w == null || (storyView = ((c9a) j9aVar.x.c.get(i)).b) == null || (X1 = (s1 = yg7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.x0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || ix2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = j9aVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = lhc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        by5 I = by5.I(gibVar.w, w73Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(wtb.v0(wtb.h5, w73Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, of6.a0(null, null, 2131744302, str), new Runnable(this) { // from class: t8a
            public final /* synthetic */ v8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                m89 m89Var2 = m89Var;
                String str3 = str2;
                TLRPC.User user = X1;
                yg7 yg7Var = s1;
                v8a v8aVar = this.b;
                switch (b3) {
                    case 0:
                        yg7Var.O1().m0(user.id, true, true);
                        j9a j9aVar2 = v8aVar.b;
                        new b41(j9aVar2, j9aVar2.s).Q(R.raw.ic_ban, 36, of6.a0(null, null, 2131744303, str3)).j();
                        m89Var2.a(true, j9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        yg7Var.O1().m0(user.id, false, true);
                        j9a j9aVar3 = v8aVar.b;
                        new b41(j9aVar3, j9aVar3.s).Q(R.raw.contact_check, 36, of6.a0(null, null, 2131744101, str3)).j();
                        m89Var2.a(true, j9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, of6.a0(null, null, 2131744102, str2), new Runnable(this) { // from class: t8a
            public final /* synthetic */ v8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                m89 m89Var2 = m89Var;
                String str3 = str2;
                TLRPC.User user = X1;
                yg7 yg7Var = s1;
                v8a v8aVar = this.b;
                switch (b32) {
                    case 0:
                        yg7Var.O1().m0(user.id, true, true);
                        j9a j9aVar2 = v8aVar.b;
                        new b41(j9aVar2, j9aVar2.s).Q(R.raw.ic_ban, 36, of6.a0(null, null, 2131744303, str3)).j();
                        m89Var2.a(true, j9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        yg7Var.O1().m0(user.id, false, true);
                        j9a j9aVar3 = v8aVar.b;
                        new b41(j9aVar3, j9aVar3.s).Q(R.raw.contact_check, 36, of6.a0(null, null, 2131744101, str3)).j();
                        m89Var2.a(true, j9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: u8a
            public final /* synthetic */ v8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                m89 m89Var2 = m89Var;
                TLRPC.User user = X1;
                yg7 yg7Var = s1;
                v8a v8aVar = this.b;
                switch (b5) {
                    case 0:
                        yg7Var.u(user.id);
                        j9a j9aVar2 = v8aVar.b;
                        new b41(j9aVar2, j9aVar2.s).e(true).j();
                        m89Var2.a(true, j9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        yg7Var.O1().m0(user.id, false, true);
                        yg7Var.s5(null, user.id);
                        j9a j9aVar3 = v8aVar.b;
                        new b41(j9aVar3, j9aVar3.s).e(false).j();
                        m89Var2.a(true, j9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, of6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, of6.M0(2131743552, null), new Runnable(this) { // from class: u8a
            public final /* synthetic */ v8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                m89 m89Var2 = m89Var;
                TLRPC.User user = X1;
                yg7 yg7Var = s1;
                v8a v8aVar = this.b;
                switch (b52) {
                    case 0:
                        yg7Var.u(user.id);
                        j9a j9aVar2 = v8aVar.b;
                        new b41(j9aVar2, j9aVar2.s).e(true).j();
                        m89Var2.a(true, j9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        yg7Var.O1().m0(user.id, false, true);
                        yg7Var.s5(null, user.id);
                        j9a j9aVar3 = v8aVar.b;
                        new b41(j9aVar3, j9aVar3.s).e(false).j();
                        m89Var2.a(true, j9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new yt7(this, X1, str2, m89Var, storyView, (byte) 20), of6.M0(2131744327, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = dm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            n77 n77Var = new n77(j9aVar.w, 3, w73Var, j9aVar.getContext(), arrayList);
            n77Var.setOnClickListener(new tz4(this, arrayList, I, (byte) 21));
            I.q(n77Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            j9aVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
