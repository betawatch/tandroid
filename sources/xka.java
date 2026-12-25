// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class xka implements kn9 {
    public final /* synthetic */ nvb a;
    public final /* synthetic */ mla b;

    public xka(mla mlaVar, nvb nvbVar) {
        this.b = mlaVar;
        this.a = nvbVar;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final cq7 w1;
        final TLRPC.User b2;
        boolean z;
        TLRPC.InputStickerSet c;
        mla mlaVar = this.b;
        ab3 ab3Var = mlaVar.s;
        int i2 = mlaVar.w;
        if (!(view instanceof yj9)) {
            return false;
        }
        final yj9 yj9Var = (yj9) view;
        nvb nvbVar = this.a;
        if (nvbVar.w == null || (storyView = ((fla) mlaVar.x.c.get(i)).b) == null || (b2 = (w1 = cq7.w1(i2)).b2(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = w1.C0.indexOfKey(b2.id) >= 0;
        boolean z3 = b2.contact || h03.r(i2).j0.get(Long.valueOf(b2.id)) != null;
        boolean b = mlaVar.b(storyView);
        boolean M = w1.S1().M(storyView);
        boolean D = lvc.D(b2);
        String str = TextUtils.isEmpty(b2.first_name) ? TextUtils.isEmpty(b2.last_name) ? "" : b2.last_name : b2.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        d76 I = d76.I(nvbVar.w, ab3Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(d7c.u0(d7c.b5, ab3Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b3 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, uo6.a0(null, null, 2131744112, str), new Runnable(this) { // from class: vka
            public final /* synthetic */ xka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                TL_stories.StoryView storyView2 = storyView;
                yj9 yj9Var2 = yj9Var;
                String str3 = str2;
                TLRPC.User user = b2;
                cq7 cq7Var = w1;
                xka xkaVar = this.b;
                switch (b4) {
                    case 0:
                        cq7Var.S1().m0(user.id, true, true);
                        mla mlaVar2 = xkaVar.b;
                        new b61(mlaVar2, mlaVar2.s).Q(R.raw.ic_ban, 36, uo6.a0(null, null, 2131744113, str3)).j();
                        yj9Var2.a(true, mlaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        cq7Var.S1().m0(user.id, false, true);
                        mla mlaVar3 = xkaVar.b;
                        new b61(mlaVar3, mlaVar3.s).Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131743911, str3)).j();
                        yj9Var2.a(true, mlaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b4 = 1;
        I.l(R.drawable.msg_menu_stories, uo6.a0(null, null, 2131743912, str2), new Runnable(this) { // from class: vka
            public final /* synthetic */ xka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                TL_stories.StoryView storyView2 = storyView;
                yj9 yj9Var2 = yj9Var;
                String str3 = str2;
                TLRPC.User user = b2;
                cq7 cq7Var = w1;
                xka xkaVar = this.b;
                switch (b42) {
                    case 0:
                        cq7Var.S1().m0(user.id, true, true);
                        mla mlaVar2 = xkaVar.b;
                        new b61(mlaVar2, mlaVar2.s).Q(R.raw.ic_ban, 36, uo6.a0(null, null, 2131744113, str3)).j();
                        yj9Var2.a(true, mlaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        cq7Var.S1().m0(user.id, false, true);
                        mla mlaVar3 = xkaVar.b;
                        new b61(mlaVar3, mlaVar3.s).Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131743911, str3)).j();
                        yj9Var2.a(true, mlaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b5 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: wka
            public final /* synthetic */ xka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                TL_stories.StoryView storyView2 = storyView;
                yj9 yj9Var2 = yj9Var;
                TLRPC.User user = b2;
                cq7 cq7Var = w1;
                xka xkaVar = this.b;
                switch (b6) {
                    case 0:
                        cq7Var.u(user.id);
                        mla mlaVar2 = xkaVar.b;
                        new b61(mlaVar2, mlaVar2.s).e(true).j();
                        yj9Var2.a(true, mlaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        cq7Var.S1().m0(user.id, false, true);
                        cq7Var.z5(null, user.id);
                        mla mlaVar3 = xkaVar.b;
                        new b61(mlaVar3, mlaVar3.s).e(false).j();
                        yj9Var2.a(true, mlaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, uo6.M0(2131753646, null), (z3 || z2 || D) ? false : true, true);
        final byte b6 = 1;
        I.l(R.drawable.msg_block, uo6.M0(2131743360, null), new Runnable(this) { // from class: wka
            public final /* synthetic */ xka b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                TL_stories.StoryView storyView2 = storyView;
                yj9 yj9Var2 = yj9Var;
                TLRPC.User user = b2;
                cq7 cq7Var = w1;
                xka xkaVar = this.b;
                switch (b62) {
                    case 0:
                        cq7Var.u(user.id);
                        mla mlaVar2 = xkaVar.b;
                        new b61(mlaVar2, mlaVar2.s).e(true).j();
                        yj9Var2.a(true, mlaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        cq7Var.S1().m0(user.id, false, true);
                        cq7Var.z5(null, user.id);
                        mla mlaVar3 = xkaVar.b;
                        new b61(mlaVar3, mlaVar3.s).e(false).j();
                        yj9Var2.a(true, mlaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new fz7((Object) this, (Object) b2, (Object) str2, (Object) yj9Var, (Object) storyView, (byte) 22), uo6.M0(2131744137, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = rn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            mg7 mg7Var = new mg7(mlaVar.w, 3, ab3Var, mlaVar.getContext(), arrayList);
            mg7Var.setOnClickListener(new o75(this, arrayList, I, (byte) 21));
            I.q(mg7Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            mlaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
