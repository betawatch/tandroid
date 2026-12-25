// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy1 implements Runnable {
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

    public /* synthetic */ xy1(s12 s12Var, Object obj, l17 l17Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = s12Var;
        this.b = obj;
        this.s = l17Var;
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
        qh7 threadMessage;
        qh7 threadMessage2;
        qh7 threadMessage3;
        qh7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                mh7 mh7Var = (mh7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, mh7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                l17 l17Var = (l17) obj;
                ChatActivityEnterView chatActivityEnterView = ((s12) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                wx1 wx1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.z();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                y12 y12Var = chatActivityEnterView.R3;
                TL_stories.StoryItem x0 = y12Var != null ? y12Var.x0() : null;
                Object obj3 = this.b;
                boolean z4 = obj3 instanceof TLRPC.Document;
                boolean z5 = this.c;
                int i = this.d;
                int i2 = this.e;
                Long l = this.h;
                int i3 = i;
                String str2 = this.n;
                Object obj4 = this.w;
                if (z4) {
                    TLRPC.Document document = (TLRPC.Document) obj3;
                    bzc bzcVar = l17Var != null ? l17Var.s : null;
                    if (bzcVar != null && l17Var != null) {
                        bzcVar.s = true;
                        boolean b2 = bzcVar.b();
                        bzcVar.s = false;
                        bzcVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        dpa dpaVar = new dpa();
                        if (l17Var.b || (str = l17Var.h) == null) {
                            String str3 = l17Var.I;
                            if (str3 != null) {
                                dpaVar.c = str3;
                            }
                        } else {
                            dpaVar.c = str;
                            if (l17Var.c()) {
                                dpaVar.y = l17Var.clone();
                            }
                        }
                        dpaVar.e = l17Var.c;
                        dpaVar.f = l17Var.g;
                        dpaVar.g = l17Var.e;
                        dpaVar.p = l17Var.d();
                        dpaVar.o = l17Var.b;
                        dpaVar.q = l17Var.i();
                        dpaVar.z = l17Var.m;
                        dpaVar.A = l17Var.P;
                        CharSequence charSequence = l17Var.a;
                        dpaVar.d = charSequence != null ? charSequence.toString() : null;
                        dpaVar.i = l17Var.n;
                        dpaVar.j = l17Var.r;
                        dpaVar.h = l17Var.x;
                        dpaVar.k = l17Var.s;
                        dpaVar.r = l17Var.L;
                        dpaVar.t = epa.h(l17Var.a);
                        dpaVar.u = l17Var.M;
                        dpaVar.w = l17Var.N;
                        dpaVar.x = l17Var.c();
                        arrayList.add(dpaVar);
                        l17Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        qh7 qh7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        epa.W(a, arrayList, j, qh7Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, wx1Var != null ? wx1Var.e7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        epa B = epa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = l17Var != null ? l17Var.a : null;
                        TL_stories.StoryItem storyItem = x0;
                        qh7 qh7Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, bzcVar, qh7Var2, threadMessage3, storyItem, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, wx1Var != null ? wx1Var.e7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        i57.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (im3.B(chatActivityEnterView.I3)) {
                            cq7.w1(chatActivityEnterView.V.a).K4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = x0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            i57.e0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (im3.B(chatActivityEnterView.I3)) {
                                cq7.w1(chatActivityEnterView.V.a).K4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            wx1 wx1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            qh7 qh7Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            epa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.N3, qh7Var3, threadMessage2, wx1Var != null ? wx1Var.e7() : null, hashMap, botInlineResult, null, wx1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            epa B2 = epa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            qh7 qh7Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, qh7Var4, threadMessage, storyItem2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, wx1Var != null ? wx1Var.e7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.z();
                        }
                    }
                }
                y12 y12Var2 = chatActivityEnterView.R3;
                if (y12Var2 != null) {
                    y12Var2.p(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, mh7 mh7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = mh7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
