// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class yla implements ko9 {
    public final /* synthetic */ lwb a;
    public final /* synthetic */ mma b;

    public yla(mma mmaVar, lwb lwbVar) {
        this.b = mmaVar;
        this.a = lwbVar;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final pq7 v1;
        final TLRPC.User a2;
        boolean z;
        TLRPC.InputStickerSet c;
        mma mmaVar = this.b;
        cb3 cb3Var = mmaVar.s;
        int i2 = mmaVar.w;
        if (!(view instanceof zk9)) {
            return false;
        }
        final zk9 zk9Var = (zk9) view;
        lwb lwbVar = this.a;
        if (lwbVar.w == null || (storyView = ((fma) mmaVar.x.c.get(i)).b) == null || (a2 = (v1 = pq7.v1(i2)).a2(Long.valueOf(storyView.user_id))) == null) {
            return false;
        }
        boolean z2 = v1.C0.indexOfKey(a2.id) >= 0;
        boolean z3 = a2.contact || j03.r(i2).j0.get(Long.valueOf(a2.id)) != null;
        boolean b = mmaVar.b(storyView);
        boolean M = v1.R1().M(storyView);
        boolean D = uwc.D(a2);
        String str = TextUtils.isEmpty(a2.first_name) ? TextUtils.isEmpty(a2.last_name) ? "" : a2.last_name : a2.first_name;
        int indexOf = str.indexOf(" ");
        if (indexOf > 2) {
            str = str.substring(0, indexOf);
        }
        if (D) {
            return false;
        }
        g76 I = g76.I(lwbVar.w, cb3Var, view);
        I.i = (byte) 3;
        I.j = true;
        I.Z(new ColorDrawable(l8c.u0(l8c.b5, cb3Var)));
        I.s = (short) 133;
        boolean z4 = (!b || M || z2 || D) ? false : true;
        final byte b2 = 0;
        final String str2 = str;
        I.l(R.drawable.msg_stories_myhide, xo6.a0(null, null, 2131744109, str), new Runnable(this) { // from class: wla
            public final /* synthetic */ yla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TL_stories.StoryView storyView2 = storyView;
                zk9 zk9Var2 = zk9Var;
                String str3 = str2;
                TLRPC.User user = a2;
                pq7 pq7Var = v1;
                yla ylaVar = this.b;
                switch (b3) {
                    case 0:
                        pq7Var.R1().m0(user.id, true, true);
                        mma mmaVar2 = ylaVar.b;
                        new d61(mmaVar2, mmaVar2.s).Q(R.raw.ic_ban, 36, xo6.a0(null, null, 2131744110, str3)).j();
                        zk9Var2.a(true, mmaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        pq7Var.R1().m0(user.id, false, true);
                        mma mmaVar3 = ylaVar.b;
                        new d61(mmaVar3, mmaVar3.s).Q(R.raw.contact_check, 36, xo6.a0(null, null, 2131743908, str3)).j();
                        zk9Var2.a(true, mmaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, z4);
        I.H();
        I.u();
        final byte b3 = 1;
        I.l(R.drawable.msg_menu_stories, xo6.a0(null, null, 2131743909, str2), new Runnable(this) { // from class: wla
            public final /* synthetic */ yla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                TL_stories.StoryView storyView2 = storyView;
                zk9 zk9Var2 = zk9Var;
                String str3 = str2;
                TLRPC.User user = a2;
                pq7 pq7Var = v1;
                yla ylaVar = this.b;
                switch (b32) {
                    case 0:
                        pq7Var.R1().m0(user.id, true, true);
                        mma mmaVar2 = ylaVar.b;
                        new d61(mmaVar2, mmaVar2.s).Q(R.raw.ic_ban, 36, xo6.a0(null, null, 2131744110, str3)).j();
                        zk9Var2.a(true, mmaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        pq7Var.R1().m0(user.id, false, true);
                        mma mmaVar3 = ylaVar.b;
                        new d61(mmaVar3, mmaVar3.s).Q(R.raw.contact_check, 36, xo6.a0(null, null, 2131743908, str3)).j();
                        zk9Var2.a(true, mmaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (!M || z2 || D) ? false : true);
        I.H();
        I.u();
        final byte b4 = 0;
        I.m(R.drawable.msg_user_remove, new Runnable(this) { // from class: xla
            public final /* synthetic */ yla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TL_stories.StoryView storyView2 = storyView;
                zk9 zk9Var2 = zk9Var;
                TLRPC.User user = a2;
                pq7 pq7Var = v1;
                yla ylaVar = this.b;
                switch (b5) {
                    case 0:
                        pq7Var.u(user.id);
                        mma mmaVar2 = ylaVar.b;
                        new d61(mmaVar2, mmaVar2.s).e(true).j();
                        zk9Var2.a(true, mmaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        pq7Var.R1().m0(user.id, false, true);
                        pq7Var.y5(null, user.id);
                        mma mmaVar3 = ylaVar.b;
                        new d61(mmaVar3, mmaVar3.s).e(false).j();
                        zk9Var2.a(true, mmaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, xo6.M0(2131753646, null), (z3 || z2 || D) ? false : true, true);
        final byte b5 = 1;
        I.l(R.drawable.msg_block, xo6.M0(2131743357, null), new Runnable(this) { // from class: xla
            public final /* synthetic */ yla b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                TL_stories.StoryView storyView2 = storyView;
                zk9 zk9Var2 = zk9Var;
                TLRPC.User user = a2;
                pq7 pq7Var = v1;
                yla ylaVar = this.b;
                switch (b52) {
                    case 0:
                        pq7Var.u(user.id);
                        mma mmaVar2 = ylaVar.b;
                        new d61(mmaVar2, mmaVar2.s).e(true).j();
                        zk9Var2.a(true, mmaVar2.b(storyView2) ? 1.0f : 0.5f);
                        break;
                    default:
                        pq7Var.R1().m0(user.id, false, true);
                        pq7Var.y5(null, user.id);
                        mma mmaVar3 = ylaVar.b;
                        new d61(mmaVar3, mmaVar3.s).e(false).j();
                        zk9Var2.a(true, mmaVar3.b(storyView2) ? 1.0f : 0.5f);
                        break;
                }
            }
        }, (z3 || !z2 || D) ? false : true);
        I.m(R.drawable.msg_user_remove, new tz7((Object) this, (Object) a2, (Object) str2, (Object) zk9Var, (Object) storyView, (byte) 22), xo6.M0(2131744134, null), z3 && !D, true);
        TLRPC.Reaction reaction = storyView.reaction;
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji) || (c = rn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) == null) {
            z = false;
        } else {
            I.k();
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            bh7 bh7Var = new bh7(mmaVar.w, 3, cb3Var, mmaVar.getContext(), arrayList);
            bh7Var.setOnClickListener(new r75(this, arrayList, I, (byte) 21));
            I.q(bh7Var);
            z = true;
        }
        if (I.A() <= 0 && !z) {
            return false;
        }
        I.c0();
        try {
            mmaVar.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }
}
