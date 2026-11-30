// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv1 implements Runnable {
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

    public /* synthetic */ vv1(ty1 ty1Var, Object obj, uq6 uq6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = ty1Var;
        this.b = obj;
        this.s = uq6Var;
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
        a77 threadMessage;
        a77 threadMessage2;
        a77 threadMessage3;
        a77 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                w67 w67Var = (w67) this.w;
                int i = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, w67Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                uq6 uq6Var = (uq6) obj;
                ChatActivityEnterView chatActivityEnterView = ((ty1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                cv1 cv1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.a2(false, true, false, true);
                }
                az1 az1Var = chatActivityEnterView.O3;
                TL_stories.StoryItem F0 = az1Var != null ? az1Var.F0() : null;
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
                    nic nicVar = uq6Var != null ? uq6Var.s : null;
                    if (nicVar != null && uq6Var != null) {
                        nicVar.s = true;
                        boolean b2 = nicVar.b();
                        nicVar.s = false;
                        nicVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        jba jbaVar = new jba();
                        if (uq6Var.b || (str = uq6Var.h) == null) {
                            String str3 = uq6Var.I;
                            if (str3 != null) {
                                jbaVar.c = str3;
                            }
                        } else {
                            jbaVar.c = str;
                            if (uq6Var.c()) {
                                jbaVar.y = uq6Var.clone();
                            }
                        }
                        jbaVar.e = uq6Var.c;
                        jbaVar.f = uq6Var.g;
                        jbaVar.g = uq6Var.e;
                        jbaVar.p = uq6Var.d();
                        jbaVar.o = uq6Var.b;
                        jbaVar.q = uq6Var.i();
                        jbaVar.z = uq6Var.m;
                        jbaVar.A = uq6Var.P;
                        CharSequence charSequence = uq6Var.a;
                        jbaVar.d = charSequence != null ? charSequence.toString() : null;
                        jbaVar.i = uq6Var.n;
                        jbaVar.j = uq6Var.r;
                        jbaVar.h = uq6Var.x;
                        jbaVar.k = uq6Var.s;
                        jbaVar.r = uq6Var.L;
                        jbaVar.t = kba.h(uq6Var.a);
                        jbaVar.u = uq6Var.M;
                        jbaVar.w = uq6Var.N;
                        jbaVar.x = uq6Var.c();
                        arrayList.add(jbaVar);
                        uq6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        a77 a77Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        kba.W(a, arrayList, j, a77Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, cv1Var != null ? cv1Var.W6() : null, chatActivityEnterView.o7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        kba B = kba.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = uq6Var != null ? uq6Var.a : null;
                        TL_stories.StoryItem storyItem = F0;
                        a77 a77Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, nicVar, a77Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, cv1Var != null ? cv1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        qu6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (ig3.B(chatActivityEnterView.F3)) {
                            ef7.s1(chatActivityEnterView.S.a).E4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = F0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            qu6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (ig3.B(chatActivityEnterView.F3)) {
                                ef7.s1(chatActivityEnterView.S.a).E4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            cv1 cv1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            a77 a77Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            kba.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, a77Var3, threadMessage2, cv1Var != null ? cv1Var.W6() : null, hashMap, botInlineResult, null, cv1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            kba B2 = kba.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            a77 a77Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, a77Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, cv1Var != null ? cv1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                az1 az1Var2 = chatActivityEnterView.O3;
                if (az1Var2 != null) {
                    az1Var2.x(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, w67 w67Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = w67Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
