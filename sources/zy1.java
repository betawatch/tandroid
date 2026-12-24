// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy1 implements Runnable {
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

    public /* synthetic */ zy1(u12 u12Var, Object obj, a27 a27Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = u12Var;
        this.b = obj;
        this.s = a27Var;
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
        fi7 threadMessage;
        fi7 threadMessage2;
        fi7 threadMessage3;
        fi7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                bi7 bi7Var = (bi7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, bi7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                a27 a27Var = (a27) obj;
                ChatActivityEnterView chatActivityEnterView = ((u12) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                yx1 yx1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.z();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                a22 a22Var = chatActivityEnterView.R3;
                TL_stories.StoryItem y0 = a22Var != null ? a22Var.y0() : null;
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
                    n0d n0dVar = a27Var != null ? a27Var.s : null;
                    if (n0dVar != null && a27Var != null) {
                        n0dVar.s = true;
                        boolean b2 = n0dVar.b();
                        n0dVar.s = false;
                        n0dVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        dqa dqaVar = new dqa();
                        if (a27Var.b || (str = a27Var.h) == null) {
                            String str3 = a27Var.I;
                            if (str3 != null) {
                                dqaVar.c = str3;
                            }
                        } else {
                            dqaVar.c = str;
                            if (a27Var.c()) {
                                dqaVar.y = a27Var.clone();
                            }
                        }
                        dqaVar.e = a27Var.c;
                        dqaVar.f = a27Var.g;
                        dqaVar.g = a27Var.e;
                        dqaVar.p = a27Var.d();
                        dqaVar.o = a27Var.b;
                        dqaVar.q = a27Var.i();
                        dqaVar.z = a27Var.m;
                        dqaVar.A = a27Var.P;
                        CharSequence charSequence = a27Var.a;
                        dqaVar.d = charSequence != null ? charSequence.toString() : null;
                        dqaVar.i = a27Var.n;
                        dqaVar.j = a27Var.r;
                        dqaVar.h = a27Var.x;
                        dqaVar.k = a27Var.s;
                        dqaVar.r = a27Var.L;
                        dqaVar.t = eqa.h(a27Var.a);
                        dqaVar.u = a27Var.M;
                        dqaVar.w = a27Var.N;
                        dqaVar.x = a27Var.c();
                        arrayList.add(dqaVar);
                        a27Var.e();
                        k5 a = k5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        fi7 fi7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        eqa.W(a, arrayList, j, fi7Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, yx1Var != null ? yx1Var.e7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        eqa B = eqa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = a27Var != null ? a27Var.a : null;
                        TL_stories.StoryItem storyItem = y0;
                        fi7 fi7Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, n0dVar, fi7Var2, threadMessage3, storyItem, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, yx1Var != null ? yx1Var.e7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        x57.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (km3.B(chatActivityEnterView.I3)) {
                            pq7.v1(chatActivityEnterView.V.a).J4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = y0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            x57.e0(chatActivityEnterView.U).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (km3.B(chatActivityEnterView.I3)) {
                                pq7.v1(chatActivityEnterView.V.a).J4(obj4, botInlineResult.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", botInlineResult.id);
                        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            yx1 yx1Var2 = chatActivityEnterView.H3;
                            k5 k5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            fi7 fi7Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            eqa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.N3, fi7Var3, threadMessage2, yx1Var != null ? yx1Var.e7() : null, hashMap, botInlineResult, null, yx1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            eqa B2 = eqa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.I3;
                            fi7 fi7Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, fi7Var4, threadMessage, storyItem2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, yx1Var != null ? yx1Var.e7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.z();
                        }
                    }
                }
                a22 a22Var2 = chatActivityEnterView.R3;
                if (a22Var2 != null) {
                    a22Var2.p(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, bi7 bi7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = bi7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
