// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Long h;
    public final /* synthetic */ String n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ ww1(qz1 qz1Var, Object obj, lq6 lq6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = qz1Var;
        this.b = obj;
        this.s = lq6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.h = l;
        this.n = str;
        this.w = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        s67 threadMessage;
        s67 threadMessage2;
        s67 threadMessage3;
        s67 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                o67 o67Var = (o67) this.w;
                int i = ChatActivityEnterView.f8;
                ((ChatActivityEnterView) obj2).d1((TLRPC.Document) obj, this.n, o67Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                lq6 lq6Var = (lq6) obj;
                ChatActivityEnterView chatActivityEnterView = ((qz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                zv1 zv1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.c2(false, true, false, true);
                }
                xz1 xz1Var = chatActivityEnterView.O3;
                TL_stories.StoryItem E0 = xz1Var != null ? xz1Var.E0() : null;
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i2 = this.d;
                int i3 = this.e;
                Long l = this.h;
                int i4 = i2;
                String str2 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    qhc qhcVar = lq6Var != null ? lq6Var.s : null;
                    if (qhcVar != null && lq6Var != null) {
                        qhcVar.s = true;
                        boolean b2 = qhcVar.b();
                        qhcVar.s = false;
                        qhcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        iaa iaaVar = new iaa();
                        if (lq6Var.b || (str = lq6Var.h) == null) {
                            String str3 = lq6Var.I;
                            if (str3 != null) {
                                iaaVar.c = str3;
                            }
                        } else {
                            iaaVar.c = str;
                            if (lq6Var.c()) {
                                iaaVar.y = lq6Var.clone();
                            }
                        }
                        iaaVar.e = lq6Var.c;
                        iaaVar.f = lq6Var.g;
                        iaaVar.g = lq6Var.e;
                        iaaVar.p = lq6Var.d();
                        iaaVar.o = lq6Var.b;
                        iaaVar.q = lq6Var.i();
                        iaaVar.z = lq6Var.m;
                        iaaVar.A = lq6Var.P;
                        CharSequence charSequence = lq6Var.a;
                        iaaVar.d = charSequence != null ? charSequence.toString() : null;
                        iaaVar.i = lq6Var.n;
                        iaaVar.j = lq6Var.r;
                        iaaVar.h = lq6Var.x;
                        iaaVar.k = lq6Var.s;
                        iaaVar.r = lq6Var.L;
                        iaaVar.t = jaa.h(lq6Var.a);
                        iaaVar.u = lq6Var.M;
                        iaaVar.w = lq6Var.N;
                        iaaVar.x = lq6Var.c();
                        arrayList.add(iaaVar);
                        lq6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        s67 s67Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        jaa.W(a, arrayList, j, s67Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, zv1Var != null ? zv1Var.X6() : null, chatActivityEnterView.w7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        jaa B = jaa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = lq6Var != null ? lq6Var.a : null;
                        TL_stories.StoryItem storyItem = E0;
                        s67 s67Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, qhcVar, s67Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, zv1Var != null ? zv1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        iu6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fh3.B(chatActivityEnterView.F3)) {
                            ye7.t1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = E0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            iu6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fh3.B(chatActivityEnterView.F3)) {
                                ye7.t1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            zv1 zv1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            s67 s67Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            jaa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, s67Var3, threadMessage2, zv1Var != null ? zv1Var.X6() : null, hashMap, botInlineResult, null, zv1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            jaa B2 = jaa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            s67 s67Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, s67Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, zv1Var != null ? zv1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.b2(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                xz1 xz1Var2 = chatActivityEnterView.O3;
                if (xz1Var2 != null) {
                    xz1Var2.w(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ww1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, o67 o67Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = o67Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
