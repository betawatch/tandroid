// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx1 implements Runnable {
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

    public /* synthetic */ yx1(w02 w02Var, Object obj, p07 p07Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = w02Var;
        this.b = obj;
        this.s = p07Var;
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
        ug7 threadMessage;
        ug7 threadMessage2;
        ug7 threadMessage3;
        ug7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                qg7 qg7Var = (qg7) this.w;
                float f = ChatActivityEnterView.j9;
                ((ChatActivityEnterView) obj2).d1((TLRPC.Document) obj, this.n, qg7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                p07 p07Var = (p07) obj;
                ChatActivityEnterView chatActivityEnterView = ((w02) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                zw1 zw1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.c2(false, true, false, true);
                }
                c12 c12Var = chatActivityEnterView.R3;
                TL_stories.StoryItem x0 = c12Var != null ? c12Var.x0() : null;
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
                    byc bycVar = p07Var != null ? p07Var.s : null;
                    if (bycVar != null && p07Var != null) {
                        bycVar.s = true;
                        boolean b2 = bycVar.b();
                        bycVar.s = false;
                        bycVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        moa moaVar = new moa();
                        if (p07Var.b || (str = p07Var.h) == null) {
                            String str3 = p07Var.I;
                            if (str3 != null) {
                                moaVar.c = str3;
                            }
                        } else {
                            moaVar.c = str;
                            if (p07Var.c()) {
                                moaVar.y = p07Var.clone();
                            }
                        }
                        moaVar.e = p07Var.c;
                        moaVar.f = p07Var.g;
                        moaVar.g = p07Var.e;
                        moaVar.p = p07Var.d();
                        moaVar.o = p07Var.b;
                        moaVar.q = p07Var.i();
                        moaVar.z = p07Var.m;
                        moaVar.A = p07Var.P;
                        CharSequence charSequence = p07Var.a;
                        moaVar.d = charSequence != null ? charSequence.toString() : null;
                        moaVar.i = p07Var.n;
                        moaVar.j = p07Var.r;
                        moaVar.h = p07Var.x;
                        moaVar.k = p07Var.s;
                        moaVar.r = p07Var.L;
                        moaVar.t = noa.h(p07Var.a);
                        moaVar.u = p07Var.M;
                        moaVar.w = p07Var.N;
                        moaVar.x = p07Var.c();
                        arrayList.add(moaVar);
                        p07Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        ug7 ug7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        noa.W(a, arrayList, j, ug7Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, zw1Var != null ? zw1Var.d7() : null, chatActivityEnterView.y8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        noa B = noa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = p07Var != null ? p07Var.a : null;
                        TL_stories.StoryItem storyItem = x0;
                        ug7 ug7Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, bycVar, ug7Var2, threadMessage3, storyItem, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, zw1Var != null ? zw1Var.d7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        l47.d0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (gl3.B(chatActivityEnterView.I3)) {
                            ep7.s1(chatActivityEnterView.V.a).F4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = x0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            l47.d0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (gl3.B(chatActivityEnterView.I3)) {
                                ep7.s1(chatActivityEnterView.V.a).F4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            zw1 zw1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            ug7 ug7Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            noa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.N3, ug7Var3, threadMessage2, zw1Var != null ? zw1Var.d7() : null, hashMap, botInlineResult, null, zw1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            noa B2 = noa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            ug7 ug7Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, ug7Var4, threadMessage, storyItem2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, zw1Var != null ? zw1Var.d7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.b2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                c12 c12Var2 = chatActivityEnterView.R3;
                if (c12Var2 != null) {
                    c12Var2.o(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, qg7 qg7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = qg7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
