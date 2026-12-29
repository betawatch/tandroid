// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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

    public /* synthetic */ yw1(tz1 tz1Var, Object obj, bw6 bw6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = tz1Var;
        this.b = obj;
        this.s = bw6Var;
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
        dc7 threadMessage;
        dc7 threadMessage2;
        dc7 threadMessage3;
        dc7 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                yb7 yb7Var = (yb7) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).h1((TLRPC.Document) obj, this.n, yb7Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                bw6 bw6Var = (bw6) obj;
                ChatActivityEnterView chatActivityEnterView = ((tz1) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                yv1 yv1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.g2(false, true, false, true);
                }
                zz1 zz1Var = chatActivityEnterView.R3;
                TL_stories.StoryItem k0 = zz1Var != null ? zz1Var.k0() : null;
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
                    ydf ydfVar = bw6Var != null ? bw6Var.s : null;
                    if (ydfVar != null && bw6Var != null) {
                        ydfVar.s = true;
                        boolean b2 = ydfVar.b();
                        ydfVar.s = false;
                        ydfVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        nha nhaVar = new nha();
                        if (bw6Var.b || (str = bw6Var.h) == null) {
                            String str3 = bw6Var.I;
                            if (str3 != null) {
                                nhaVar.c = str3;
                            }
                        } else {
                            nhaVar.c = str;
                            if (bw6Var.c()) {
                                nhaVar.y = bw6Var.clone();
                            }
                        }
                        nhaVar.e = bw6Var.c;
                        nhaVar.f = bw6Var.g;
                        nhaVar.g = bw6Var.e;
                        nhaVar.p = bw6Var.d();
                        nhaVar.o = bw6Var.b;
                        nhaVar.q = bw6Var.i();
                        nhaVar.z = bw6Var.m;
                        nhaVar.A = bw6Var.P;
                        CharSequence charSequence = bw6Var.a;
                        nhaVar.d = charSequence != null ? charSequence.toString() : null;
                        nhaVar.i = bw6Var.n;
                        nhaVar.j = bw6Var.r;
                        nhaVar.h = bw6Var.x;
                        nhaVar.k = bw6Var.s;
                        nhaVar.r = bw6Var.L;
                        nhaVar.t = oha.h(bw6Var.a);
                        nhaVar.u = bw6Var.M;
                        nhaVar.w = bw6Var.N;
                        nhaVar.x = bw6Var.c();
                        arrayList.add(nhaVar);
                        bw6Var.e();
                        j5 a = j5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        dc7 dc7Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        oha.W(a, arrayList, j, dc7Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, yv1Var != null ? yv1Var.h7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        oha B = oha.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = bw6Var != null ? bw6Var.a : null;
                        TL_stories.StoryItem storyItem = k0;
                        dc7 dc7Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, ydfVar, dc7Var2, threadMessage3, storyItem, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, yv1Var != null ? yv1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        zz6.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (gj3.B(chatActivityEnterView.I3)) {
                            mk7.w1(chatActivityEnterView.V.a).J4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    TL_stories.StoryItem storyItem2 = k0;
                    if (obj3 instanceof ntb) {
                        ntb ntbVar = (ntb) obj3;
                        if (ntbVar.document != null) {
                            zz6.e0(chatActivityEnterView.U).c(ntbVar.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (gj3.B(chatActivityEnterView.I3)) {
                                mk7.w1(chatActivityEnterView.V.a).J4(obj4, ntbVar.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", ntbVar.id);
                        hashMap.put("query_id", String.valueOf(ntbVar.query_id));
                        hashMap.put("force_gif", "1");
                        if (storyItem2 == null) {
                            yv1 yv1Var2 = chatActivityEnterView.H3;
                            j5 j5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            dc7 dc7Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            oha.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), j5Var, chatActivityEnterView.N3, dc7Var3, threadMessage2, yv1Var != null ? yv1Var.h7() : null, ntbVar, hashMap, null, yv1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            oha B2 = oha.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = ntbVar.document;
                            long j4 = chatActivityEnterView.I3;
                            dc7 dc7Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, dc7Var4, threadMessage, storyItem2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, yv1Var != null ? yv1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                zz1 zz1Var2 = chatActivityEnterView.R3;
                if (zz1Var2 != null) {
                    zz1Var2.o(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, yb7 yb7Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = yb7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
