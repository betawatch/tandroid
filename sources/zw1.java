// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw1 implements Runnable {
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

    public /* synthetic */ zw1(xz1 xz1Var, Object obj, ct6 ct6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = xz1Var;
        this.b = obj;
        this.s = ct6Var;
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
        k97 threadMessage;
        k97 threadMessage2;
        k97 threadMessage3;
        k97 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                g97 g97Var = (g97) this.w;
                int i = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, g97Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                ct6 ct6Var = (ct6) obj;
                ChatActivityEnterView chatActivityEnterView = ((xz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                gw1 gw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                e02 e02Var = chatActivityEnterView.O3;
                TL_stories.StoryItem K0 = e02Var != null ? e02Var.K0() : null;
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
                    lmc lmcVar = ct6Var != null ? ct6Var.s : null;
                    if (lmcVar != null && ct6Var != null) {
                        lmcVar.s = true;
                        boolean b2 = lmcVar.b();
                        lmcVar.s = false;
                        lmcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        uea ueaVar = new uea();
                        if (ct6Var.b || (str = ct6Var.h) == null) {
                            String str3 = ct6Var.I;
                            if (str3 != null) {
                                ueaVar.c = str3;
                            }
                        } else {
                            ueaVar.c = str;
                            if (ct6Var.c()) {
                                ueaVar.y = ct6Var.clone();
                            }
                        }
                        ueaVar.e = ct6Var.c;
                        ueaVar.f = ct6Var.g;
                        ueaVar.g = ct6Var.e;
                        ueaVar.p = ct6Var.d();
                        ueaVar.o = ct6Var.b;
                        ueaVar.q = ct6Var.i();
                        ueaVar.z = ct6Var.m;
                        ueaVar.A = ct6Var.P;
                        CharSequence charSequence = ct6Var.a;
                        ueaVar.d = charSequence != null ? charSequence.toString() : null;
                        ueaVar.i = ct6Var.n;
                        ueaVar.j = ct6Var.r;
                        ueaVar.h = ct6Var.x;
                        ueaVar.k = ct6Var.s;
                        ueaVar.r = ct6Var.L;
                        ueaVar.t = vea.h(ct6Var.a);
                        ueaVar.u = ct6Var.M;
                        ueaVar.w = ct6Var.N;
                        ueaVar.x = ct6Var.c();
                        arrayList.add(ueaVar);
                        ct6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        k97 k97Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        vea.W(a, arrayList, j, k97Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, gw1Var != null ? gw1Var.X6() : null, chatActivityEnterView.n7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        vea B = vea.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = ct6Var != null ? ct6Var.a : null;
                        TL_stories.StoryItem storyItem = K0;
                        k97 k97Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, lmcVar, k97Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, gw1Var != null ? gw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        yw6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (ai3.B(chatActivityEnterView.F3)) {
                            qh7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = K0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            yw6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (ai3.B(chatActivityEnterView.F3)) {
                                qh7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            gw1 gw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            k97 k97Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            vea.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, k97Var3, threadMessage2, gw1Var != null ? gw1Var.X6() : null, hashMap, botInlineResult, null, gw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            vea B2 = vea.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            k97 k97Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, k97Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, gw1Var != null ? gw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.s(true);
                            chatActivityEnterView.V0.z();
                        }
                    }
                }
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.v(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, g97 g97Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = g97Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
