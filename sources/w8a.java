// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class w8a implements cc9 {
    public final /* synthetic */ hib a;
    public final /* synthetic */ k9a b;

    public w8a(k9a k9aVar, hib hibVar) {
        this.b = k9aVar;
        this.a = hibVar;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final zg7 s1;
        final TLRPC.User X1;
        boolean z;
        TLRPC.InputStickerSet c;
        k9a k9aVar = this.b;
        w73 w73Var = k9aVar.s;
        int i2 = k9aVar.w;
        if (!(view instanceof n89)) {
            return false;
        }
        final n89 n89Var = (n89) view;
        hib hibVar = this.a;
        if (hibVar.w == null || (storyView = ((d9a) k9aVar.x.c.get(i)).b) == null || (X1 = (s1 = zg7.s1(i2)).X1(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = s1.x0.indexOfKey(X1.id) >= 0;
        boolean z3 = X1.contact || ix2.r(i2).g0.get(Long.valueOf(X1.id)) != null;
        boolean b = k9aVar.b(storyView);
        boolean M = s1.O1().M(storyView);
        boolean D = mhc.D(X1);
        String str = TextUtils.isEmpty(X1.first_name) ? TextUtils.isEmpty(X1.last_name) ? "" : X1.last_name : X1.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        cy5 I = cy5.I(hibVar.w, w73Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(xtb.v0(xtb.h5, w73Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, pf6.a0(null, null, 2131744302, str), new Runnable(this) { // from class: u8a
            public final /* synthetic */ w8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                n89 n89Var2 = n89Var;
                String str3 = str2;
                TLRPC.User user = X1;
                zg7 zg7Var = s1;
                w8a w8aVar = this.b;
                switch (b3) {
                    case 0:
                        zg7Var.O1().m0(user.id, true, true);
                        k9a k9aVar2 = w8aVar.b;
                        new b41(k9aVar2, k9aVar2.s).Q(R.raw.ic_ban, 36, pf6.a0(null, null, 2131744303, str3)).j();
                        n89Var2.a(true, k9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        zg7Var.O1().m0(user.id, false, true);
                        k9a k9aVar3 = w8aVar.b;
                        new b41(k9aVar3, k9aVar3.s).Q(R.raw.contact_check, 36, pf6.a0(null, null, 2131744101, str3)).j();
                        n89Var2.a(true, k9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, pf6.a0(null, null, 2131744102, str2), new Runnable(this) { // from class: u8a
            public final /* synthetic */ w8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                n89 n89Var2 = n89Var;
                String str3 = str2;
                TLRPC.User user = X1;
                zg7 zg7Var = s1;
                w8a w8aVar = this.b;
                switch (b32) {
                    case 0:
                        zg7Var.O1().m0(user.id, true, true);
                        k9a k9aVar2 = w8aVar.b;
                        new b41(k9aVar2, k9aVar2.s).Q(R.raw.ic_ban, 36, pf6.a0(null, null, 2131744303, str3)).j();
                        n89Var2.a(true, k9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        zg7Var.O1().m0(user.id, false, true);
                        k9a k9aVar3 = w8aVar.b;
                        new b41(k9aVar3, k9aVar3.s).Q(R.raw.contact_check, 36, pf6.a0(null, null, 2131744101, str3)).j();
                        n89Var2.a(true, k9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: v8a
            public final /* synthetic */ w8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                n89 n89Var2 = n89Var;
                TLRPC.User user = X1;
                zg7 zg7Var = s1;
                w8a w8aVar = this.b;
                switch (b5) {
                    case 0:
                        zg7Var.u(user.id);
                        k9a k9aVar2 = w8aVar.b;
                        new b41(k9aVar2, k9aVar2.s).e(true).j();
                        n89Var2.a(true, k9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        zg7Var.O1().m0(user.id, false, true);
                        zg7Var.s5(null, user.id);
                        k9a k9aVar3 = w8aVar.b;
                        new b41(k9aVar3, k9aVar3.s).e(false).j();
                        n89Var2.a(true, k9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, pf6.M0(2131753677, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, pf6.M0(2131743552, null), new Runnable(this) { // from class: v8a
            public final /* synthetic */ w8a b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                n89 n89Var2 = n89Var;
                TLRPC.User user = X1;
                zg7 zg7Var = s1;
                w8a w8aVar = this.b;
                switch (b52) {
                    case 0:
                        zg7Var.u(user.id);
                        k9a k9aVar2 = w8aVar.b;
                        new b41(k9aVar2, k9aVar2.s).e(true).j();
                        n89Var2.a(true, k9aVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        zg7Var.O1().m0(user.id, false, true);
                        zg7Var.s5(null, user.id);
                        k9a k9aVar3 = w8aVar.b;
                        new b41(k9aVar3, k9aVar3.s).e(false).j();
                        n89Var2.a(true, k9aVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new zt7(this, X1, str2, n89Var, storyView, (byte) 20), pf6.M0(2131744327, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = dm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            o77 o77Var = new o77(k9aVar.w, 3, w73Var, k9aVar.getContext(), arrayList);
            o77Var.setOnClickListener(new uz4(this, arrayList, I, (byte) 21));
            I.q(o77Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            k9aVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
