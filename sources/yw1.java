// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw1 implements Runnable {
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

    public /* synthetic */ yw1(sz1 sz1Var, Object obj, uu6 uu6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = sz1Var;
        this.b = obj;
        this.s = uu6Var;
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
        xa7 threadMessage;
        xa7 threadMessage2;
        xa7 threadMessage3;
        xa7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                sa7 sa7Var = (sa7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, sa7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                uu6 uu6Var = (uu6) obj;
                ChatActivityEnterView chatActivityEnterView = ((sz1) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                yv1 yv1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                yz1 yz1Var = chatActivityEnterView.R3;
                TL_stories.StoryItem j0 = yz1Var != null ? yz1Var.j0() : null;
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
                    daf dafVar = uu6Var != null ? uu6Var.s : null;
                    if (dafVar != null && uu6Var != null) {
                        dafVar.s = true;
                        boolean b2 = dafVar.b();
                        dafVar.s = false;
                        dafVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        ufa ufaVar = new ufa();
                        if (uu6Var.b || (str = uu6Var.h) == null) {
                            String str3 = uu6Var.I;
                            if (str3 != null) {
                                ufaVar.c = str3;
                            }
                        } else {
                            ufaVar.c = str;
                            if (uu6Var.c()) {
                                ufaVar.y = uu6Var.clone();
                            }
                        }
                        ufaVar.e = uu6Var.c;
                        ufaVar.f = uu6Var.g;
                        ufaVar.g = uu6Var.e;
                        ufaVar.p = uu6Var.d();
                        ufaVar.o = uu6Var.b;
                        ufaVar.q = uu6Var.i();
                        ufaVar.z = uu6Var.m;
                        ufaVar.A = uu6Var.P;
                        CharSequence charSequence = uu6Var.a;
                        ufaVar.d = charSequence != null ? charSequence.toString() : null;
                        ufaVar.i = uu6Var.n;
                        ufaVar.j = uu6Var.r;
                        ufaVar.h = uu6Var.x;
                        ufaVar.k = uu6Var.s;
                        ufaVar.r = uu6Var.L;
                        ufaVar.t = vfa.h(uu6Var.a);
                        ufaVar.u = uu6Var.M;
                        ufaVar.w = uu6Var.N;
                        ufaVar.x = uu6Var.c();
                        arrayList.add(ufaVar);
                        uu6Var.e();
                        j5 a = j5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        xa7 xa7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        vfa.W(a, arrayList, j, xa7Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, yv1Var != null ? yv1Var.h7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        vfa B = vfa.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = uu6Var != null ? uu6Var.a : null;
                        TL_stories.StoryItem storyItem = j0;
                        xa7 xa7Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, dafVar, xa7Var2, threadMessage3, storyItem, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, yv1Var != null ? yv1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        sy6.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (fj3.B(chatActivityEnterView.I3)) {
                            gj7.w1(chatActivityEnterView.V.a).L4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = j0;
                    if (obj3 instanceof frb) {
                        frb frbVar = (frb) obj3;
                        if (frbVar.document != null) {
                            sy6.e0(chatActivityEnterView.U).c(frbVar.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (fj3.B(chatActivityEnterView.I3)) {
                                gj7.w1(chatActivityEnterView.V.a).L4(obj4, frbVar.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", frbVar.id);
                        hashMap.put("query_id", String.valueOf(frbVar.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            yv1 yv1Var2 = chatActivityEnterView.H3;
                            j5 j5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            xa7 xa7Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            vfa.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), j5Var, chatActivityEnterView.N3, xa7Var3, threadMessage2, yv1Var != null ? yv1Var.h7() : null, frbVar, hashMap, null, yv1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            vfa B2 = vfa.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = frbVar.document;
                            long j4 = chatActivityEnterView.I3;
                            xa7 xa7Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, xa7Var4, threadMessage, storyItem2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, yv1Var != null ? yv1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                yz1 yz1Var2 = chatActivityEnterView.R3;
                if (yz1Var2 != null) {
                    yz1Var2.o(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, sa7 sa7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = sa7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
