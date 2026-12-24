// default package

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww1 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ww1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x033a, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L150;
     */
    /* JADX WARN: Finally extract failed */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        fi7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((ix1) obj3).a.getMessagesController().t(message.id, -1, km3.n(message.peer_id), (String) obj, true);
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                float f = ChatActivityEnterView.s9;
                ((kyc) obj2).a((CharSequence) obj);
                w02 w02Var = chatActivityEnterView.I0;
                Editable text = w02Var != null ? w02Var.getText() : null;
                chatActivityEnterView.R6 = text != null ? text.toString() : null;
                return;
            case 2:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((v02) obj3).a;
                long j = chatActivityEnterView2.I3;
                fi7 fi7Var = chatActivityEnterView2.L3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                cqa b2 = cqa.b((String) obj2, j, fi7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                yx1 yx1Var = chatActivityEnterView2.H3;
                b2.K = yx1Var != null ? yx1Var.e7() : null;
                b2.Q = chatActivityEnterView2.G8;
                b2.S = l.longValue();
                b2.T = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.V = chatActivityEnterView2.getSendMessageSuggestionParams();
                eqa.B(chatActivityEnterView2.U).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.q0.c();
                e02 e02Var = chatActivityEnterView2.N0;
                chatActivityEnterView2.G8 = 0L;
                e02Var.setEffect(0L);
                return;
            case 3:
                a52 a52Var = (a52) obj3;
                p42 p42Var = (p42) obj2;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                int i2 = a52Var.Q2;
                tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(i2).r1(p42Var.c.bot_id);
                tLMethod_messages_toggleBotInAttachMenu.enabled = true;
                tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ln(a52Var, p42Var, (byte) 18), 66);
                return;
            case 4:
                a52 a52Var2 = (a52) obj3;
                ((yx1) obj2).C5 = (uk7) obj;
                boolean R0 = a52Var2.R0(true, 0, 0, a52Var2.Z1, a52Var2.w0());
                t02 t02Var = a52Var2.p1;
                if (t02Var != null) {
                    t02Var.f(!R0);
                    a52Var2.p1 = null;
                    return;
                }
                return;
            case 5:
                ((u52) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 6:
                k52 k52Var = (k52) obj3;
                pq7 pq7Var = (pq7) obj2;
                Long l2 = (Long) obj;
                k52Var.x0 = false;
                TLRPC.User a2 = l2 != null ? pq7Var.a2(l2) : null;
                k52Var.w0 = a2;
                k52Var.y0 = a2 == null;
                if (a2 != null) {
                    k52Var.f0();
                    return;
                }
                return;
            case 7:
                ui9 ui9Var = (ui9) obj2;
                a52 a52Var3 = ((ab2) obj3).d;
                vi9 f2 = vi9.f(a52Var3.Q2);
                long j0 = a52Var3.j0();
                int i3 = f2.a;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = new TLMethod_messages_sendQuickReplyMessages();
                tLMethod_messages_sendQuickReplyMessages.peer = pq7.v1(i3).m1(j0);
                tLMethod_messages_sendQuickReplyMessages.shortcut_id = ui9Var.a;
                et7 a0 = et7.a0(i3);
                a0.a.b(new q69((Object) f2, (Object) a0, (Object) ui9Var, (Object) tLMethod_messages_sendQuickReplyMessages, (byte) 8));
                a52Var3.dismiss();
                return;
            case 8:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                b0a b0aVar = ((qb2) obj3).N;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    b0aVar.j3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    b0aVar.V1(pageblockmath2);
                    return;
                }
            case 9:
                fc2 fc2Var = (fc2) obj3;
                dv7 dv7Var = fc2Var.f;
                dv7Var.v(((TLRPC.WallPaper) obj2).settings.intensity, ((xid) obj).a);
                dv7Var.w(dv7Var.f());
                View view = fc2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 10:
                js2 js2Var = (js2) obj3;
                js2Var.getClass();
                js2Var.h0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 11:
                js2 js2Var2 = (js2) obj3;
                js2Var2.getClass();
                js2Var2.g0((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 12:
                qt2 qt2Var = (qt2) obj3;
                qt2Var.B0((TLRPC.Chat) obj2, qt2Var.n1, ((Boolean) obj).booleanValue());
                return;
            case 13:
                p13 p13Var = (p13) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                p13Var.d();
                return;
            case 14:
                l13 l13Var = (l13) obj3;
                Boolean bool = (Boolean) obj;
                ((kyc) obj2).a(bool);
                if (bool.booleanValue()) {
                    l13Var.a.d();
                    return;
                }
                return;
            case 15:
                pe3 pe3Var = (pe3) obj3;
                String str2 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                View view2 = pe3Var.fragmentView;
                if (view2 == null || !view2.isAttachedToWindow() || pe3Var.isRemovingFromStack()) {
                    return;
                }
                d61.b0(pe3Var).Q(bool2.booleanValue() ? R.raw.done : R.raw.error, 36, str2.concat(bool2.booleanValue() ? " SIM report sent" : " SIM report failed")).j();
                return;
            case 16:
                gq3 gq3Var = (gq3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                gq3Var.showDialog(new s48(activity, !hkf.a(), new sn3(activity, (byte) 0)));
                return;
            case 17:
                final vu3 vu3Var = (vu3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                xu3 xu3Var = vu3Var.b;
                if (xu3Var.i || xu3Var.h) {
                    xu3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (xu3Var.F == 0 || num.intValue() - xu3Var.D >= 100)) {
                    xu3Var.F = elapsedRealtime;
                }
                int i4 = xu3Var.z;
                int[] iArr = xu3.N;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[xu3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - xu3Var.D < 100 && num.intValue() - xu3Var.E >= 100;
                if (!xu3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = xu3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                xu3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.j(0, new eu3() { // from class: uu3
                        @Override // eu3
                        public final void d(int i5, long j3, float[] fArr) {
                            vu3 vu3Var2 = vu3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            xu3 xu3Var2 = vu3Var2.b;
                            xu3Var2.v = false;
                            if (fArr != null) {
                                xu3Var2.E = i5;
                                xu3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = xu3.N;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                xu3Var2.z = i6;
                                dg9.s(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                xu3 xu3Var3 = vu3Var2.b;
                                if (xu3Var3.i || xu3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.Y()) {
                                    xu3Var3.d.f(DictationLid.d, fArr, i5);
                                }
                                float i7 = DictationLid.i(i5);
                                if (z4) {
                                    i7 = Math.min(0.6f, i7);
                                }
                                fu3 n = DictationLid.n(i7, fArr);
                                tk4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + n + " (route " + xu3Var3.m + ")");
                                if (n == null || !n.c) {
                                    if (!z4 || xu3Var3.u) {
                                        return;
                                    }
                                    if (n == null || !"other".equals(n.a) || n.b < 0.6f) {
                                        b73 x0 = n != null ? DictationAsr.x0(xu3Var3.m, fArr, DictationLid.d) : null;
                                        if (x0 != null && !DictationAsr.P() && ((String) x0.c).indexOf(44) >= 0) {
                                            x0 = new b73(x0.b, (Object) x0.o(), x0.d, (byte) 5);
                                        }
                                        if (x0 == null) {
                                            x0 = xu3Var3.h();
                                        }
                                        if (x0 != null) {
                                            xu3Var3.n(x0.o());
                                            tk4.b("Dictation: tinyasr: starting after short pause with " + x0);
                                            xu3Var3.j(x0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = xu3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str3 = n.a;
                                    b73 b73Var = xu3Var3.m;
                                    b73 z0 = z7 ? DictationAsr.z0(str3, b73Var) : DictationAsr.A0(str3, b73Var, false);
                                    if (z0 != null) {
                                        if (xu3Var3.u) {
                                            ft3 ft3Var = (ft3) z0.b;
                                            b73 b73Var2 = xu3Var3.m;
                                            if (ft3Var == ((ft3) b73Var2.b) && ((String) z0.c).equals((String) b73Var2.c)) {
                                                xu3Var3.w = true;
                                                String str4 = n.a;
                                                xu3Var3.H = str4;
                                                xu3Var3.n(str4);
                                                return;
                                            }
                                        }
                                        if (!xu3Var3.w || n.b >= 0.8f) {
                                            xu3Var3.w = true;
                                            String str5 = n.a;
                                            xu3Var3.H = str5;
                                            xu3Var3.n(str5);
                                            tk4.b("Dictation: tinyasr: switching to " + z0);
                                            xu3Var3.j(z0);
                                        }
                                    }
                                }
                            }
                        }
                    }, xu3Var.a(), bArr);
                    return;
                } else {
                    xu3Var.v = false;
                    return;
                }
            case 18:
                b44 b44Var = (b44) obj3;
                tkd tkdVar = (tkd) obj;
                y34 y34Var = ((y34[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(tkdVar == null ? "🌤" : tkdVar.c);
                sb.append(" ");
                sb.append(tkdVar == null ? ukd.a() ? "24°C" : "72°F" : tkdVar.a());
                CharSequence m = u24.m(sb.toString(), b44Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = y34Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, cn.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                y34Var.k = staticLayout;
                y34Var.l = staticLayout.getLineCount() > 0 ? y34Var.k.getLineWidth(0) : 0.0f;
                y34Var.m = y34Var.k.getLineCount() > 0 ? y34Var.k.getLineLeft(0) : 0.0f;
                y34Var.b = cn.O(17.6f) + y34Var.l;
                y34Var.c = cn.O(36.0f);
                b44Var.invalidate();
                b44Var.requestLayout();
                return;
            case 19:
                m54 m54Var = (m54) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                cn.g3(new l54(m54Var, 1 == true ? 1 : 0));
                return;
            case 20:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                j34 j34Var = (j34) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                j34Var.run();
                return;
            case 21:
                o84 o84Var = (o84) obj3;
                p84 p84Var = o84Var.a;
                p94 p94Var = p84Var.J;
                x57.e0(p94Var.g1).Y(p94Var.a1, p84Var.w, false, new ez2((Object) o84Var, obj2, obj, (byte) 9), yxa.D || hwc.h(p94Var.g1).p(), false, true, false, 25);
                return;
            case 22:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                p84 p84Var2 = ((o84) obj3).a;
                if (ConnectionsManager.getInstance(p84Var2.J.g1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    p84Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 23:
                j94 j94Var = (j94) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                int size = arrayList3.size();
                while (i < size) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj4;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet n0 = x57.e0(j94Var.x.U.g1).n0(x57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        j94Var.n.add(new i84(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 24:
                zk8 zk8Var = (zk8) obj2;
                Integer num2 = (Integer) obj;
                go4 go4Var = ((do4) obj3).e;
                if (!go4Var.getUserConfig().p()) {
                    go4Var.showDialog(new z19((e) go4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                go4Var.I = intValue;
                zk8Var.a(intValue, true);
                wn4 wn4Var = go4Var.M;
                if (wn4Var != null) {
                    wn4Var.d(!go4Var.getUserConfig().p() ? -1 : go4Var.I, true);
                }
                go4Var.s0(true);
                return;
            case 25:
                nw4 nw4Var = (nw4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (nw4Var.U1 != null || (nw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    w51 I = d61.b0(eVar2).I(R.raw.folder_in, cn.W2(xo6.a0(null, null, 2131750544, nw4Var.Z1)), arrayList4.size() <= 0 ? xo6.G(nw4Var.b2.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : xo6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    w51 I2 = d61.b0(eVar2).I(R.raw.contact_check, cn.W2(xo6.a0(null, null, 2131750596, nw4Var.Z1)), xo6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 26:
                c95 c95Var = (c95) obj3;
                kyc kycVar = (kyc) obj2;
                Boolean bool3 = (Boolean) obj;
                if (kycVar != null) {
                    kycVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    c95Var.P0 = true;
                }
                c95Var.dismiss();
                return;
            case 27:
                sn7 sn7Var = (sn7) obj2;
                if (((Object[]) obj)[1] == ((pgb) obj3)) {
                    sn7Var.run();
                    return;
                }
                return;
            case 28:
                ye5 ye5Var = (ye5) obj3;
                try {
                    ((kyc) obj2).a((String) obj);
                    ye5Var.close();
                    return;
                } catch (Throwable th) {
                    ye5Var.close();
                    throw th;
                }
            default:
                ((ye5) obj3).close();
                ((qgd) obj2).a((String) obj);
                return;
        }
    }
}
