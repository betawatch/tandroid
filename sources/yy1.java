// default package

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy1 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yy1(c cVar, y65 y65Var, f1d f1dVar) {
        this.a = (byte) 28;
        this.b = y65Var;
        this.c = f1dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x03a6, code lost:
    
        if ((r1.intValue() - r2.E) >= 100) goto L162;
     */
    /* JADX WARN: Finally extract failed */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        k97 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        byte b2 = 3;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView = ((zy1) obj3).a;
                long j = chatActivityEnterView.F3;
                k97 k97Var = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                tea b3 = tea.b((String) obj2, j, k97Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                gw1 gw1Var = chatActivityEnterView.E3;
                b3.K = gw1Var != null ? gw1Var.X6() : null;
                b3.O = chatActivityEnterView.n7;
                b3.Q = l.longValue();
                b3.R = chatActivityEnterView.getSendMonoForumPeerId();
                b3.T = chatActivityEnterView.getSendMessageSuggestionParams();
                vea.B(chatActivityEnterView.R).q0(b3);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                iy1 iy1Var = chatActivityEnterView.K0;
                chatActivityEnterView.n7 = 0L;
                iy1Var.setEffect(0L);
                return;
            case 1:
                b32 b32Var = (b32) obj3;
                q22 q22Var = (q22) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i2 = b32Var.N2;
                tL_messages_toggleBotInAttachMenu.bot = qh7.s1(i2).o1(q22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new dm(b32Var, q22Var, (byte) 18), 66);
                return;
            case 2:
                b32 b32Var2 = (b32) obj3;
                ((gw1) obj2).y5 = (wb7) obj;
                boolean R0 = b32Var2.R0(true, 0, 0, b32Var2.W1, b32Var2.w0());
                vy1 vy1Var = b32Var2.m1;
                if (vy1Var != null) {
                    vy1Var.f(!R0);
                    b32Var2.m1 = null;
                    return;
                }
                return;
            case 3:
                ((w32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 4:
                l32 l32Var = (l32) obj3;
                qh7 qh7Var = (qh7) obj2;
                Long l2 = (Long) obj;
                l32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? qh7Var.X1(l2) : null;
                l32Var.t0 = X1;
                l32Var.v0 = X1 == null;
                if (X1 != null) {
                    l32Var.f0();
                    return;
                }
                return;
            case 5:
                c89 c89Var = (c89) obj2;
                b32 b32Var3 = ((y82) obj3).d;
                d89 f = d89.f(b32Var3.N2);
                long k0 = b32Var3.k0();
                int i3 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = qh7.s1(i3).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = c89Var.a;
                gk7 a0 = gk7.a0(i3);
                a0.a.b(new iw8((Object) f, (Object) a0, (Object) c89Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                b32Var3.dismiss();
                return;
            case 6:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                op9 op9Var = ((o92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    op9Var.h3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    op9Var.U1(pageblockmath2);
                    return;
                }
            case 7:
                z92 z92Var = (z92) obj3;
                em7 em7Var = z92Var.f;
                em7Var.u(((TLRPC.WallPaper) obj2).settings.intensity, ((j3d) obj).a);
                em7Var.v(em7Var.e());
                View view = z92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                lp2 lp2Var = (lp2) obj3;
                lp2Var.getClass();
                lp2Var.a0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 9:
                lp2 lp2Var2 = (lp2) obj3;
                lp2Var2.getClass();
                lp2Var2.Z((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 10:
                sq2 sq2Var = (sq2) obj3;
                sq2Var.A0((TLRPC.Chat) obj2, sq2Var.k1, ((Boolean) obj).booleanValue());
                return;
            case 11:
                ty2 ty2Var = (ty2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                ty2Var.d();
                return;
            case 12:
                py2 py2Var = (py2) obj3;
                Boolean bool = (Boolean) obj;
                ((mkc) obj2).a(bool);
                if (bool.booleanValue()) {
                    py2Var.a.d();
                    return;
                }
                return;
            case 13:
                xl3 xl3Var = (xl3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                xl3Var.showDialog(new hv7(activity, !h4f.a(), new hj3(activity, (byte) 0)));
                return;
            case 14:
                final hq3 hq3Var = (hq3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                jq3 jq3Var = hq3Var.b;
                if (jq3Var.i || jq3Var.h) {
                    jq3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (jq3Var.F == 0 || num.intValue() - jq3Var.D >= 100)) {
                    jq3Var.F = elapsedRealtime;
                }
                int i4 = jq3Var.z;
                int[] iArr = jq3.M;
                final boolean z2 = i4 >= 0 && i4 < 4 && num.intValue() >= iArr[jq3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - jq3Var.D < 100 && num.intValue() - jq3Var.E >= 100;
                if (!jq3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = jq3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                jq3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.i(0, new rp3() { // from class: gq3
                        @Override // rp3
                        public final void a(float[] fArr, long j3, int i5) {
                            hq3 hq3Var2 = hq3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            jq3 jq3Var2 = hq3Var2.b;
                            byte b4 = 0;
                            jq3Var2.v = false;
                            if (fArr != null) {
                                jq3Var2.E = i5;
                                jq3Var2.G = fArr;
                                int i6 = 0;
                                while (true) {
                                    int[] iArr2 = jq3.M;
                                    if (i6 >= 4) {
                                        i6 = 4;
                                        break;
                                    } else if (iArr2[i6] > i5) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                jq3Var2.z = i6;
                                to9.s(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                jq3 jq3Var3 = hq3Var2.b;
                                if (jq3Var3.i || jq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.L()) {
                                    jq3Var3.d.d(DictationLid.d, fArr, i5);
                                }
                                float h = DictationLid.h(i5);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                sp3 l4 = DictationLid.l(h, fArr);
                                if4.b("Dictation: tinyasr: tinylid " + i5 + " ms speech in " + j3 + " ms: " + l4 + " (route " + jq3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || jq3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        uo3 i0 = l4 != null ? DictationAsr.i0(DictationLid.d, fArr, jq3Var3.m, false) : null;
                                        if (i0 != null && !DictationAsr.D() && ((String) i0.c).indexOf(44) >= 0) {
                                            i0 = new uo3((so3) i0.b, i0.t(), (ArrayList) i0.d, b4);
                                        }
                                        if (i0 == null) {
                                            i0 = jq3Var3.h();
                                        }
                                        if (i0 != null) {
                                            jq3Var3.m(i0.t());
                                            if4.b("Dictation: tinyasr: starting after short pause with " + i0);
                                            jq3Var3.j(i0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = jq3Var3.u;
                                if (z7 || z4 || i5 >= 1000) {
                                    String str2 = l4.a;
                                    uo3 uo3Var = jq3Var3.m;
                                    uo3 j0 = z7 ? DictationAsr.j0(str2, uo3Var) : DictationAsr.k0(str2, uo3Var, false);
                                    if (j0 != null) {
                                        if (jq3Var3.u) {
                                            so3 so3Var = (so3) j0.b;
                                            uo3 uo3Var2 = jq3Var3.m;
                                            if (so3Var == ((so3) uo3Var2.b) && ((String) j0.c).equals((String) uo3Var2.c)) {
                                                jq3Var3.w = true;
                                                DictationLid.j(l4.a);
                                                jq3Var3.m(l4.a);
                                                return;
                                            }
                                        }
                                        if (!jq3Var3.w || l4.b >= 0.8f) {
                                            jq3Var3.w = true;
                                            DictationLid.j(l4.a);
                                            jq3Var3.m(l4.a);
                                            if4.b("Dictation: tinyasr: switching to " + j0);
                                            jq3Var3.j(j0);
                                        }
                                    }
                                }
                            }
                        }
                    }, jq3Var.a(), bArr);
                    return;
                } else {
                    jq3Var.v = false;
                    return;
                }
            case 15:
                gz3 gz3Var = (gz3) obj3;
                f5d f5dVar = (f5d) obj;
                dz3 dz3Var = ((dz3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(f5dVar == null ? "🌤" : f5dVar.c);
                sb.append(" ");
                sb.append(f5dVar == null ? g5d.a() ? "24°C" : "72°F" : f5dVar.a());
                CharSequence m = yx3.m(sb.toString(), gz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = dz3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, ul.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                dz3Var.k = staticLayout;
                dz3Var.l = staticLayout.getLineCount() > 0 ? dz3Var.k.getLineWidth(0) : 0.0f;
                dz3Var.m = dz3Var.k.getLineCount() > 0 ? dz3Var.k.getLineLeft(0) : 0.0f;
                dz3Var.b = ul.O(17.6f) + dz3Var.l;
                dz3Var.c = ul.O(36.0f);
                gz3Var.invalidate();
                gz3Var.requestLayout();
                return;
            case 16:
                r04 r04Var = (r04) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                ul.e3(new q04(r04Var, 1 == true ? 1 : 0));
                return;
            case 17:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                h24 h24Var = (h24) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                h24Var.run();
                return;
            case 18:
                v34 v34Var = (v34) obj3;
                w34 w34Var = v34Var.a;
                w44 w44Var = w34Var.G;
                yw6.d0(w44Var.d1).X(w44Var.X0, w34Var.w, false, new gw2((Object) v34Var, obj2, obj, (byte) 9), fma.E || uic.h(w44Var.d1).p(), false, true, false, 25);
                return;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                w34 w34Var2 = ((v34) obj3).a;
                if (ConnectionsManager.getInstance(w34Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    w34Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 20:
                q44 q44Var = (q44) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = yw6.d0(q44Var.x.R.d1).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        q44Var.n.add(new p34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 21:
                sa8 sa8Var = (sa8) obj2;
                Integer num2 = (Integer) obj;
                vi4 vi4Var = ((si4) obj3).e;
                if (!vi4Var.getUserConfig().p()) {
                    vi4Var.showDialog(new tr8((e) vi4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                vi4Var.F = intValue;
                sa8Var.a(intValue, true);
                ki4 ki4Var = vi4Var.J;
                if (ki4Var != null) {
                    ki4Var.d(!vi4Var.getUserConfig().p() ? -1 : vi4Var.F, true);
                }
                vi4Var.l0(true);
                return;
            case 22:
                tq4 tq4Var = (tq4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (tq4Var.R1 != null || (tq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    z31 I = h41.b0(eVar2).I(R.raw.folder_in, ul.U2(fg6.a0(null, null, 2131750579, tq4Var.W1)), arrayList4.size() <= 0 ? fg6.G(tq4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : fg6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    z31 I2 = h41.b0(eVar2).I(R.raw.contact_check, ul.U2(fg6.a0(null, null, 2131750631, tq4Var.W1)), fg6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 23:
                w15 w15Var = (w15) obj3;
                mkc mkcVar = (mkc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (mkcVar != null) {
                    mkcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    w15Var.M0 = true;
                }
                w15Var.dismiss();
                return;
            case 24:
                af7 af7Var = (af7) obj2;
                if (((Object[]) obj)[1] == ((o4b) obj3)) {
                    af7Var.run();
                    return;
                }
                return;
            case 25:
                b75 b75Var = (b75) obj3;
                try {
                    ((mkc) obj2).a((String) obj);
                    b75Var.close();
                    return;
                } catch (Throwable th) {
                    b75Var.close();
                    throw th;
                }
            case 26:
                ((b75) obj3).close();
                ((e1d) obj2).a((String) obj);
                return;
            case 27:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (mkc) obj2);
                return;
            case 28:
                y65 y65Var = (y65) obj3;
                f1d f1dVar = (f1d) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    f1dVar.a(y65Var, null);
                    return;
                } else {
                    y65Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    f1dVar.a(null, str2);
                    return;
                }
            default:
                c cVar = (c) obj3;
                g1d g1dVar = (g1d) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str3));
                    g1dVar.a(str3);
                    return;
                } else {
                    c.S("sending disableBackup to server");
                    y78.a(cVar.a, new ub((byte) 6), null, null, null, new tp0(cVar, g1dVar, b2), true, true, new k54((sk4) null, (f65) null));
                    return;
                }
        }
    }

    public /* synthetic */ yy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
