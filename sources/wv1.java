// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv1 implements Runnable {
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

    public /* synthetic */ wv1(ry1 ry1Var, Object obj, ds6 ds6Var, boolean z, int i, int i2, boolean z2, Long l, String str, Object obj2) {
        this.r = ry1Var;
        this.b = obj;
        this.s = ds6Var;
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
        z77 threadMessage;
        z77 threadMessage2;
        z77 threadMessage3;
        z77 threadMessage4;
        String str;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        switch (b) {
            case 0:
                v77 v77Var = (v77) this.w;
                float f = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj2).i1((TLRPC.Document) obj, this.n, v77Var, this.c, this.d, this.e, this.b, this.h, this.f);
                break;
            default:
                ds6 ds6Var = (ds6) obj;
                ChatActivityEnterView chatActivityEnterView = ((ry1) obj2).a;
                boolean z2 = chatActivityEnterView.r4;
                wu1 wu1Var = chatActivityEnterView.H3;
                boolean z3 = false;
                if (z2) {
                    if (chatActivityEnterView.J2 != 0) {
                        chatActivityEnterView.Y0.y();
                    }
                    chatActivityEnterView.h2(false, true, false, true);
                }
                vy1 vy1Var = chatActivityEnterView.R3;
                e0d r0 = vy1Var != null ? vy1Var.r0() : null;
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
                    bmf bmfVar = ds6Var != null ? ds6Var.s : null;
                    if (bmfVar != null && ds6Var != null) {
                        bmfVar.s = true;
                        boolean b2 = bmfVar.b();
                        bmfVar.s = false;
                        bmfVar.u = true;
                        z3 = b2;
                    }
                    boolean z6 = this.f;
                    if (z3) {
                        ArrayList arrayList = new ArrayList();
                        gba gbaVar = new gba();
                        if (ds6Var.b || (str = ds6Var.h) == null) {
                            String str3 = ds6Var.I;
                            if (str3 != null) {
                                gbaVar.c = str3;
                            }
                        } else {
                            gbaVar.c = str;
                            if (ds6Var.c()) {
                                gbaVar.y = ds6Var.clone();
                            }
                        }
                        gbaVar.e = ds6Var.c;
                        gbaVar.f = ds6Var.g;
                        gbaVar.g = ds6Var.e;
                        gbaVar.p = ds6Var.d();
                        gbaVar.o = ds6Var.b;
                        gbaVar.q = ds6Var.i();
                        gbaVar.z = ds6Var.m;
                        gbaVar.A = ds6Var.P;
                        CharSequence charSequence = ds6Var.a;
                        gbaVar.d = charSequence != null ? charSequence.toString() : null;
                        gbaVar.i = ds6Var.n;
                        gbaVar.j = ds6Var.r;
                        gbaVar.h = ds6Var.x;
                        gbaVar.k = ds6Var.s;
                        gbaVar.r = ds6Var.L;
                        gbaVar.t = hba.h(ds6Var.a);
                        gbaVar.u = ds6Var.M;
                        gbaVar.w = ds6Var.N;
                        gbaVar.x = ds6Var.c();
                        arrayList.add(gbaVar);
                        ds6Var.e();
                        l5 a = l5.a(chatActivityEnterView.U);
                        long j = chatActivityEnterView.I3;
                        z77 z77Var = chatActivityEnterView.L3;
                        threadMessage4 = chatActivityEnterView.getThreadMessage();
                        hba.W(a, arrayList, j, z77Var, threadMessage4, null, chatActivityEnterView.N3, false, false, chatActivityEnterView.R2, null, z5, i3, i2, false, null, wu1Var != null ? wu1Var.h7() : null, chatActivityEnterView.G8, z6, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), null, false);
                        z = z5;
                        i3 = i3;
                    } else {
                        hba B = hba.B(chatActivityEnterView.U);
                        long j2 = chatActivityEnterView.I3;
                        CharSequence charSequence2 = ds6Var != null ? ds6Var.a : null;
                        e0d e0dVar = r0;
                        z77 z77Var2 = chatActivityEnterView.L3;
                        threadMessage3 = chatActivityEnterView.getThreadMessage();
                        B.u0(document, str2, j2, charSequence2, bmfVar, z77Var2, threadMessage3, e0dVar, chatActivityEnterView.N3, null, z5, i3, i2, false, obj4, wu1Var != null ? wu1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams(), z6);
                        z = z5;
                        i3 = i3;
                        cw6.e0(chatActivityEnterView.U).c(document, (int) (System.currentTimeMillis() / 1000), true);
                        if (nth.B(chatActivityEnterView.I3)) {
                            gg7.w1(chatActivityEnterView.V.a).J4(obj4, document);
                        }
                    }
                } else {
                    z = z5;
                    e0d e0dVar2 = r0;
                    if (obj3 instanceof pmb) {
                        pmb pmbVar = (pmb) obj3;
                        if (pmbVar.document != null) {
                            cw6.e0(chatActivityEnterView.U).c(pmbVar.document, (int) (System.currentTimeMillis() / 1000), false);
                            if (nth.B(chatActivityEnterView.I3)) {
                                gg7.w1(chatActivityEnterView.V.a).J4(obj4, pmbVar.document);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("id", pmbVar.id);
                        hashMap.put("query_id", String.valueOf(pmbVar.query_id));
                        hashMap.put("force_gif", "1");
                        if (e0dVar2 == null) {
                            wu1 wu1Var2 = chatActivityEnterView.H3;
                            l5 l5Var = chatActivityEnterView.V;
                            long j3 = chatActivityEnterView.I3;
                            z77 z77Var3 = chatActivityEnterView.L3;
                            threadMessage2 = chatActivityEnterView.getThreadMessage();
                            hba.R(i3, j3, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), l5Var, chatActivityEnterView.N3, z77Var3, threadMessage2, wu1Var != null ? wu1Var.h7() : null, pmbVar, null, hashMap, wu1Var2, z);
                            i3 = i3;
                            z = z;
                        } else {
                            hba B2 = hba.B(chatActivityEnterView.U);
                            TLRPC.Document document2 = pmbVar.document;
                            long j4 = chatActivityEnterView.I3;
                            z77 z77Var4 = chatActivityEnterView.L3;
                            threadMessage = chatActivityEnterView.getThreadMessage();
                            B2.t0(document2, str2, j4, z77Var4, threadMessage, e0dVar2, chatActivityEnterView.N3, null, z, i3, i2, false, obj4, wu1Var != null ? wu1Var.h7() : null, l.longValue(), chatActivityEnterView.getSendMonoForumPeerId(), chatActivityEnterView.getSendMessageSuggestionParams());
                        }
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.g2(0, true);
                            chatActivityEnterView.Y0.r(true);
                            chatActivityEnterView.Y0.y();
                        }
                    }
                }
                vy1 vy1Var2 = chatActivityEnterView.R3;
                if (vy1Var2 != null) {
                    vy1Var2.K(null, z, i3, 0, 0L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wv1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, v77 v77Var, boolean z, int i, int i2, Object obj, Long l, boolean z2) {
        this.r = chatActivityEnterView;
        this.s = document;
        this.n = str;
        this.w = v77Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.h = l;
        this.f = z2;
    }
}
