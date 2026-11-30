// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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

    public /* synthetic */ vv1(ty1 ty1Var, Object obj, rp6 rp6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = ty1Var;
        this.b = obj;
        this.s = rp6Var;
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
        y57 threadMessage;
        y57 threadMessage2;
        y57 threadMessage3;
        y57 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                u57 u57Var = (u57) this.w;
                int i = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj2).b1((TLRPC.Document) obj, this.n, u57Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                rp6 rp6Var = (rp6) obj;
                ChatActivityEnterView chatActivityEnterView = ((ty1) obj2).a;
                boolean z2 = chatActivityEnterView.o4;
                cv1 cv1Var = chatActivityEnterView.E3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.G2 != 0) {
                        chatActivityEnterView.V0.z();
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
                    fhc fhcVar = rp6Var != null ? rp6Var.s : null;
                    if (fhcVar != null && rp6Var != null) {
                        fhcVar.s = true;
                        boolean b2 = fhcVar.b();
                        fhcVar.s = false;
                        fhcVar.t = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        daa daaVar = new daa();
                        if (rp6Var.b || (str = rp6Var.h) == null) {
                            String str3 = rp6Var.I;
                            if (str3 != null) {
                                daaVar.c = str3;
                            }
                        } else {
                            daaVar.c = str;
                            if (rp6Var.c()) {
                                daaVar.y = rp6Var.clone();
                            }
                        }
                        daaVar.e = rp6Var.c;
                        daaVar.f = rp6Var.g;
                        daaVar.g = rp6Var.e;
                        daaVar.p = rp6Var.d();
                        daaVar.o = rp6Var.b;
                        daaVar.q = rp6Var.j();
                        daaVar.z = rp6Var.m;
                        daaVar.A = rp6Var.P;
                        CharSequence charSequence = rp6Var.a;
                        daaVar.d = charSequence != null ? charSequence.toString() : null;
                        daaVar.i = rp6Var.n;
                        daaVar.j = rp6Var.r;
                        daaVar.h = rp6Var.x;
                        daaVar.k = rp6Var.s;
                        daaVar.r = rp6Var.L;
                        daaVar.t = eaa.h(rp6Var.a);
                        daaVar.u = rp6Var.M;
                        daaVar.w = rp6Var.N;
                        daaVar.x = rp6Var.c();
                        arrayList.add(daaVar);
                        rp6Var.e();
                        k5 a = k5.a(chatActivityEnterView.R);
                        long j = chatActivityEnterView.F3;
                        y57 y57Var = chatActivityEnterView.I3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        eaa.W(a, arrayList, j, y57Var, threadMessage4, null, chatActivityEnterView.K3, false, false, chatActivityEnterView.O2, null, z5, i4, i3, false, null, cv1Var != null ? cv1Var.W6() : null, chatActivityEnterView.o7, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i4 = i4;
                    } else {
                        eaa B = eaa.B(chatActivityEnterView.R);
                        long j2 = chatActivityEnterView.F3;
                        CharSequence charSequence2 = rp6Var != null ? rp6Var.a : null;
                        TL_stories.StoryItem storyItem = F0;
                        y57 y57Var2 = chatActivityEnterView.I3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, fhcVar, y57Var2, threadMessage3, storyItem, chatActivityEnterView.K3, null, z5, i4, i3, false, obj4, cv1Var != null ? cv1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i4 = i4;
                        ot6.d0(chatActivityEnterView.R).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fg3.B(chatActivityEnterView.F3)) {
                            ce7.s1(chatActivityEnterView.S.a).E4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = F0;
                    if (obj3 instanceof TLRPC.BotInlineResult) {
                        TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj3;
                        if (botInlineResult.document != null) {
                            ot6.d0(chatActivityEnterView.R).c(botInlineResult.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fg3.B(chatActivityEnterView.F3)) {
                                ce7.s1(chatActivityEnterView.S.a).E4(obj4, botInlineResult.document);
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
                            y57 y57Var3 = chatActivityEnterView.I3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            eaa.R(i4, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), k5Var, chatActivityEnterView.K3, y57Var3, threadMessage2, cv1Var != null ? cv1Var.W6() : null, hashMap, botInlineResult, null, cv1Var2, z);
                            i4 = i4;
                            z = z;
                        } else {
                            eaa B2 = eaa.B(chatActivityEnterView.R);
                            TLRPC.Document document2 = botInlineResult.document;
                            long j4 = chatActivityEnterView.F3;
                            y57 y57Var4 = chatActivityEnterView.I3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, y57Var4, threadMessage, storyItem2, chatActivityEnterView.K3, null, z, i4, i3, false, obj4, cv1Var != null ? cv1Var.W6() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            chatActivityEnterView.V0.r(true);
                            chatActivityEnterView.V0.z();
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

    public /* synthetic */ vv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, u57 u57Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = u57Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
