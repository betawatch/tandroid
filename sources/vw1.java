// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw1 implements Runnable {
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

    public /* synthetic */ vw1(tz1 tz1Var, Object obj, ms6 ms6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = tz1Var;
        this.b = obj;
        this.s = ms6Var;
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
        u87 threadMessage;
        u87 threadMessage2;
        u87 threadMessage3;
        u87 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                q87 q87Var = (q87) this.w;
                int i = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj2).a1((TLRPC.Document) obj, this.n, q87Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                ms6 ms6Var = (ms6) obj;
                ChatActivityEnterView chatActivityEnterView = ((tz1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                cw1 cw1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.y();
                    }
                    chatActivityEnterView.Z1(false, true, false, true);
                }
                a02 a02Var = chatActivityEnterView.O3;
                TL_stories.StoryItem E0 = a02Var != null ? a02Var.E0() : null;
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
                    pkc pkcVar = ms6Var != null ? ms6Var.s : null;
                    if (pkcVar != null && ms6Var != null) {
                        pkcVar.s = true;
                        boolean b2 = pkcVar.b();
                        pkcVar.s = false;
                        pkcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        cda cdaVar = new cda();
                        if (ms6Var.b || (str = ms6Var.h) == null) {
                            String str3 = ms6Var.I;
                            if (str3 != null) {
                                cdaVar.c = str3;
                            }
                        } else {
                            cdaVar.c = str;
                            if (ms6Var.c()) {
                                cdaVar.y = ms6Var.clone();
                            }
                        }
                        cdaVar.e = ms6Var.c;
                        cdaVar.f = ms6Var.g;
                        cdaVar.g = ms6Var.e;
                        cdaVar.p = ms6Var.d();
                        cdaVar.o = ms6Var.b;
                        cdaVar.q = ms6Var.i();
                        cdaVar.z = ms6Var.m;
                        cdaVar.A = ms6Var.P;
                        CharSequence charSequence = ms6Var.a;
                        cdaVar.d = charSequence != null ? charSequence.toString() : null;
                        cdaVar.i = ms6Var.n;
                        cdaVar.j = ms6Var.r;
                        cdaVar.h = ms6Var.x;
                        cdaVar.k = ms6Var.s;
                        cdaVar.r = ms6Var.L;
                        cdaVar.t = dda.h(ms6Var.a);
                        cdaVar.u = ms6Var.M;
                        cdaVar.w = ms6Var.N;
                        cdaVar.x = ms6Var.c();
                        arrayList.add(cdaVar);
                        ms6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        u87 u87Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        dda.W(a, arrayList, j, u87Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, cw1Var != null ? cw1Var.X6() : null, chatActivityEnterView.p7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        dda B = dda.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = ms6Var != null ? ms6Var.a : null;
                        TL_stories.StoryItem storyItem = E0;
                        u87 u87Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, pkcVar, u87Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, cw1Var != null ? cw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        iw6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (vh3.B(chatActivityEnterView.F3)) {
                            ah7.s1(chatActivityEnterView.S.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = E0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            iw6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (vh3.B(chatActivityEnterView.F3)) {
                                ah7.s1(chatActivityEnterView.S.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            cw1 cw1Var2 = chatActivityEnterView.E3;
                            k5 k5Var = chatActivityEnterView.S;
                            long j3 = chatActivityEnterView.F3;
                            u87 u87Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            dda.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, u87Var3, threadMessage2, cw1Var != null ? cw1Var.X6() : null, hashMap, botInlineResult, null, cw1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            dda B2 = dda.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            u87 u87Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, u87Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, cw1Var != null ? cw1Var.X6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.y();
                        }
                    }
                }
                a02 a02Var2 = chatActivityEnterView.O3;
                if (a02Var2 != null) {
                    a02Var2.w(null, z, i4, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, q87 q87Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = q87Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
