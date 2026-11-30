// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class w5a implements b99 {
    public final /* synthetic */ cfb a;
    public final /* synthetic */ k6a b;

    public w5a(k6a k6aVar, cfb cfbVar) {
        this.b = k6aVar;
        this.a = cfbVar;
    }

    @Override // b99
    public final boolean e(int i, View view) {
        final TL_stories.StoryView storyView;
        final ce7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        k6a k6aVar = this.b;
        g63 g63Var = k6aVar.s;
        int i2 = k6aVar.w;
        if (!(view instanceof m59)) {
            return false;
        }
        final m59 m59Var = (m59) view;
        cfb cfbVar = this.a;
        if (cfbVar.w == null || (storyView = ((d6a) k6aVar.x.c.get(i)).b) == null || (X1 = (s1 = ce7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.x0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || uv2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = k6aVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = cec.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        gv5 I = gv5.I(cfbVar.w, g63Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(pqb.v0(pqb.h5, g63Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, sc6.a0(null, null, 2131744308, str), new Runnable(this) { // from class: u5a
            public final /* synthetic */ w5a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                m59 m59Var2 = m59Var;
                String str3 = str2;
                TLRPC.User user = X1;
                ce7 ce7Var = s1;
                w5a w5aVar = this.b;
                switch (b3) {
                    case 0:
                        ce7Var.O1().m0(user.id, true, true);
                        k6a k6aVar2 = w5aVar.b;
                        new e31(k6aVar2, k6aVar2.s).Q(R.raw.ic_ban, 36, sc6.a0(null, null, 2131744309, str3)).j();
                        m59Var2.a(true, k6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ce7Var.O1().m0(user.id, false, true);
                        k6a k6aVar3 = w5aVar.b;
                        new e31(k6aVar3, k6aVar3.s).Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131744107, str3)).j();
                        m59Var2.a(true, k6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, sc6.a0(null, null, 2131744108, str2), new Runnable(this) { // from class: u5a
            public final /* synthetic */ w5a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                m59 m59Var2 = m59Var;
                String str3 = str2;
                TLRPC.User user = X1;
                ce7 ce7Var = s1;
                w5a w5aVar = this.b;
                switch (b32) {
                    case 0:
                        ce7Var.O1().m0(user.id, true, true);
                        k6a k6aVar2 = w5aVar.b;
                        new e31(k6aVar2, k6aVar2.s).Q(R.raw.ic_ban, 36, sc6.a0(null, null, 2131744309, str3)).j();
                        m59Var2.a(true, k6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ce7Var.O1().m0(user.id, false, true);
                        k6a k6aVar3 = w5aVar.b;
                        new e31(k6aVar3, k6aVar3.s).Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131744107, str3)).j();
                        m59Var2.a(true, k6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: v5a
            public final /* synthetic */ w5a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                m59 m59Var2 = m59Var;
                TLRPC.User user = X1;
                ce7 ce7Var = s1;
                w5a w5aVar = this.b;
                switch (b5) {
                    case 0:
                        ce7Var.u(user.id);
                        k6a k6aVar2 = w5aVar.b;
                        new e31(k6aVar2, k6aVar2.s).e(true).j();
                        m59Var2.a(true, k6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ce7Var.O1().m0(user.id, false, true);
                        ce7Var.t5(null, user.id);
                        k6a k6aVar3 = w5aVar.b;
                        new e31(k6aVar3, k6aVar3.s).e(false).j();
                        m59Var2.a(true, k6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, sc6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, sc6.M0(2131743558, null), new Runnable(this) { // from class: v5a
            public final /* synthetic */ w5a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                m59 m59Var2 = m59Var;
                TLRPC.User user = X1;
                ce7 ce7Var = s1;
                w5a w5aVar = this.b;
                switch (b52) {
                    case 0:
                        ce7Var.u(user.id);
                        k6a k6aVar2 = w5aVar.b;
                        new e31(k6aVar2, k6aVar2.s).e(true).j();
                        m59Var2.a(true, k6aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        ce7Var.O1().m0(user.id, false, true);
                        ce7Var.t5(null, user.id);
                        k6a k6aVar3 = w5aVar.b;
                        new e31(k6aVar3, k6aVar3.s).e(false).j();
                        m59Var2.a(true, k6aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new xq7((Object) this, (Object) X1, (Object) str2, (Object) m59Var, (Object) storyView, (byte) 20), sc6.M0(2131744333, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = vl.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            u47 u47Var = new u47(k6aVar.w, 3, g63Var, k6aVar.getContext(), arrayList);
            u47Var.setOnClickListener(new ix4(this, arrayList, I, (byte) 21));
            I.q(u47Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            k6aVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
