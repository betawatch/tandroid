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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx1 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xx1(c cVar, e85 e85Var, y1d y1dVar) {
        this.a = (byte) 29;
        this.b = e85Var;
        this.c = y1dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x036b, code lost:
    
        if ((r1.intValue() - r4.E) >= 100) goto L157;
     */
    /* JADX WARN: Finally extract failed */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        pa7 threadMessage;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 0;
        final boolean z = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i2 = ChatActivityEnterView.W7;
                ((glc) obj2).a((CharSequence) obj);
                ez1 ez1Var = chatActivityEnterView.F0;
                Editable text = ez1Var != null ? ez1Var.getText() : null;
                chatActivityEnterView.O6 = text != null ? text.toString() : null;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((dz1) obj3).a;
                long j = chatActivityEnterView2.F3;
                pa7 pa7Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                ofa b2 = ofa.b((String) obj2, j, pa7Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                kw1 kw1Var = chatActivityEnterView2.E3;
                b2.K = kw1Var != null ? kw1Var.X6() : null;
                b2.O = chatActivityEnterView2.n7;
                b2.Q = l.longValue();
                b2.R = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.T = chatActivityEnterView2.getSendMessageSuggestionParams();
                qfa.B(chatActivityEnterView2.R).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.n0.c();
                ny1 ny1Var = chatActivityEnterView2.K0;
                chatActivityEnterView2.n7 = 0L;
                ny1Var.setEffect(0L);
                return;
            case 2:
                f32 f32Var = (f32) obj3;
                u22 u22Var = (u22) obj2;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i3 = f32Var.N2;
                tL_messages_toggleBotInAttachMenu.bot = xi7.s1(i3).o1(u22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new km(f32Var, u22Var, (byte) 18), 66);
                return;
            case 3:
                f32 f32Var2 = (f32) obj3;
                ((kw1) obj2).y5 = (bd7) obj;
                boolean R0 = f32Var2.R0(true, 0, 0, f32Var2.W1, f32Var2.w0());
                az1 az1Var = f32Var2.m1;
                if (az1Var != null) {
                    az1Var.f(!R0);
                    f32Var2.m1 = null;
                    return;
                }
                return;
            case 4:
                ((a42) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                p32 p32Var = (p32) obj3;
                xi7 xi7Var = (xi7) obj2;
                Long l2 = (Long) obj;
                p32Var.u0 = false;
                TLRPC.User X1 = l2 != null ? xi7Var.X1(l2) : null;
                p32Var.t0 = X1;
                p32Var.v0 = X1 == null;
                if (X1 != null) {
                    p32Var.f0();
                    return;
                }
                return;
            case 6:
                h99 h99Var = (h99) obj2;
                f32 f32Var3 = ((c92) obj3).d;
                i99 f = i99.f(f32Var3.N2);
                long k0 = f32Var3.k0();
                int i4 = f.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = xi7.s1(i4).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = h99Var.a;
                ml7 a0 = ml7.a0(i4);
                a0.a.b(new nx8((Object) f, (Object) a0, (Object) h99Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 8));
                f32Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str = (String) obj;
                jq9 jq9Var = ((s92) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str;
                    jq9Var.h3.O(false);
                    return;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str;
                    jq9Var.U1(pageblockmath2);
                    return;
                }
            case 8:
                da2 da2Var = (da2) obj3;
                kn7 kn7Var = da2Var.f;
                kn7Var.u(((TLRPC.WallPaper) obj2).settings.intensity, ((e4d) obj).a);
                kn7Var.v(kn7Var.e());
                View view = da2Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                qp2 qp2Var = (qp2) obj3;
                qp2Var.getClass();
                qp2Var.a0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                qp2 qp2Var2 = (qp2) obj3;
                qp2Var2.getClass();
                qp2Var2.Z((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                xq2 xq2Var = (xq2) obj3;
                xq2Var.A0((TLRPC.Chat) obj2, xq2Var.k1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                yy2 yy2Var = (yy2) obj3;
                e eVar = (e) obj2;
                Long l3 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l3.longValue() >= 0) {
                    bundle.putLong("user_id", l3.longValue());
                } else {
                    bundle.putLong("chat_id", -l3.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                yy2Var.d();
                return;
            case 13:
                uy2 uy2Var = (uy2) obj3;
                Boolean bool = (Boolean) obj;
                ((glc) obj2).a(bool);
                if (bool.booleanValue()) {
                    uy2Var.a.d();
                    return;
                }
                return;
            case 14:
                bm3 bm3Var = (bm3) obj3;
                Activity activity = (Activity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                bm3Var.showDialog(new mw7(activity, !c5f.a(), new mj3(activity, (byte) 0)));
                return;
            case 15:
                final kq3 kq3Var = (kq3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                mq3 mq3Var = kq3Var.b;
                if (mq3Var.i || mq3Var.h) {
                    mq3Var.v = false;
                    return;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (num.intValue() > 0 && (mq3Var.F == 0 || num.intValue() - mq3Var.D >= 100)) {
                    mq3Var.F = elapsedRealtime;
                }
                int i5 = mq3Var.z;
                int[] iArr = mq3.M;
                final boolean z2 = i5 >= 0 && i5 < 4 && num.intValue() >= iArr[mq3Var.z];
                final boolean z3 = num.intValue() >= iArr[0] && num.intValue() - mq3Var.D < 100 && num.intValue() - mq3Var.E >= 100;
                if (!mq3Var.u && num.intValue() > 0 && num.intValue() < iArr[0]) {
                    long j2 = mq3Var.F;
                    if (j2 > 0) {
                        if (elapsedRealtime - j2 >= 2000) {
                            break;
                        }
                    }
                }
                z = false;
                mq3Var.D = num.intValue();
                if (z2 || z3 || z) {
                    DictationLid.i(0, new up3() { // from class: jq3
                        @Override // up3
                        public final void a(float[] fArr, long j3, int i6) {
                            kq3 kq3Var2 = kq3.this;
                            boolean z4 = z;
                            boolean z5 = z3;
                            boolean z6 = z2;
                            mq3 mq3Var2 = kq3Var2.b;
                            byte b3 = 0;
                            mq3Var2.v = false;
                            if (fArr != null) {
                                mq3Var2.E = i6;
                                mq3Var2.G = fArr;
                                int i7 = 0;
                                while (true) {
                                    int[] iArr2 = mq3.M;
                                    if (i7 >= 4) {
                                        i7 = 4;
                                        break;
                                    } else if (iArr2[i7] > i6) {
                                        break;
                                    } else {
                                        i7++;
                                    }
                                }
                                mq3Var2.z = i7;
                                op9.s(z4 ? "after a short pause" : (!z5 || z6) ? "at a step" : "after a pause", new StringBuilder("Dictation: tinyasr: tinylid "));
                                mq3 mq3Var3 = kq3Var2.b;
                                if (mq3Var3.i || mq3Var3.h) {
                                    return;
                                }
                                if (DictationAsr.L()) {
                                    mq3Var3.d.d(DictationLid.d, fArr, i6);
                                }
                                float h = DictationLid.h(i6);
                                if (z4) {
                                    h = Math.min(0.6f, h);
                                }
                                vp3 l4 = DictationLid.l(h, fArr);
                                mf4.b("Dictation: tinyasr: tinylid " + i6 + " ms speech in " + j3 + " ms: " + l4 + " (route " + mq3Var3.m + ")");
                                if (l4 == null || !l4.c) {
                                    if (!z4 || mq3Var3.u) {
                                        return;
                                    }
                                    if (l4 == null || !"other".equals(l4.a) || l4.b < 0.6f) {
                                        xo3 i0 = l4 != null ? DictationAsr.i0(DictationLid.d, fArr, mq3Var3.m, false) : null;
                                        if (i0 != null && !DictationAsr.D() && ((String) i0.c).indexOf(44) >= 0) {
                                            i0 = new xo3((vo3) i0.b, i0.t(), (ArrayList) i0.d, b3);
                                        }
                                        if (i0 == null) {
                                            i0 = mq3Var3.h();
                                        }
                                        if (i0 != null) {
                                            mq3Var3.m(i0.t());
                                            mf4.b("Dictation: tinyasr: starting after short pause with " + i0);
                                            mq3Var3.j(i0);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                boolean z7 = mq3Var3.u;
                                if (z7 || z4 || i6 >= 1000) {
                                    String str2 = l4.a;
                                    xo3 xo3Var = mq3Var3.m;
                                    xo3 j0 = z7 ? DictationAsr.j0(str2, xo3Var) : DictationAsr.k0(str2, xo3Var, false);
                                    if (j0 != null) {
                                        if (mq3Var3.u) {
                                            vo3 vo3Var = (vo3) j0.b;
                                            xo3 xo3Var2 = mq3Var3.m;
                                            if (vo3Var == ((vo3) xo3Var2.b) && ((String) j0.c).equals((String) xo3Var2.c)) {
                                                mq3Var3.w = true;
                                                DictationLid.j(l4.a);
                                                mq3Var3.m(l4.a);
                                                return;
                                            }
                                        }
                                        if (!mq3Var3.w || l4.b >= 0.8f) {
                                            mq3Var3.w = true;
                                            DictationLid.j(l4.a);
                                            mq3Var3.m(l4.a);
                                            mf4.b("Dictation: tinyasr: switching to " + j0);
                                            mq3Var3.j(j0);
                                        }
                                    }
                                }
                            }
                        }
                    }, mq3Var.a(), bArr);
                    return;
                } else {
                    mq3Var.v = false;
                    return;
                }
            case 16:
                kz3 kz3Var = (kz3) obj3;
                a6d a6dVar = (a6d) obj;
                hz3 hz3Var = ((hz3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                sb.append(a6dVar == null ? "🌤" : a6dVar.c);
                sb.append(" ");
                sb.append(a6dVar == null ? b6d.a() ? "24°C" : "72°F" : a6dVar.a());
                CharSequence m = dy3.m(sb.toString(), kz3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = hz3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, bm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                hz3Var.k = staticLayout;
                hz3Var.l = staticLayout.getLineCount() > 0 ? hz3Var.k.getLineWidth(0) : 0.0f;
                hz3Var.m = hz3Var.k.getLineCount() > 0 ? hz3Var.k.getLineLeft(0) : 0.0f;
                hz3Var.b = bm.O(17.6f) + hz3Var.l;
                hz3Var.c = bm.O(36.0f);
                kz3Var.invalidate();
                kz3Var.requestLayout();
                return;
            case 17:
                w04 w04Var = (w04) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) != null || zArr[0]) {
                    return;
                }
                zArr[0] = true;
                bm.f3(new v04(w04Var, 1 == true ? 1 : 0));
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                i04 i04Var = (i04) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                i04Var.run();
                return;
            case 19:
                z34 z34Var = (z34) obj3;
                a44 a44Var = z34Var.a;
                a54 a54Var = a44Var.G;
                dy6.d0(a54Var.d1).X(a54Var.X0, a44Var.w, false, new lw2((Object) z34Var, obj2, obj, (byte) 9), bna.E || njc.h(a54Var.d1).p(), false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                a44 a44Var2 = ((z34) obj3).a;
                if (ConnectionsManager.getInstance(a44Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    a44Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                u44 u44Var = (u44) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = dy6.d0(u44Var.x.R.d1).m0(dy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        u44Var.n.add(new t34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                xb8 xb8Var = (xb8) obj2;
                Integer num2 = (Integer) obj;
                zi4 zi4Var = ((wi4) obj3).e;
                if (!zi4Var.getUserConfig().p()) {
                    zi4Var.showDialog(new ys8((e) zi4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                zi4Var.F = intValue;
                xb8Var.a(intValue, true);
                oi4 oi4Var = zi4Var.J;
                if (oi4Var != null) {
                    oi4Var.d(!zi4Var.getUserConfig().p() ? -1 : zi4Var.F, true);
                }
                zi4Var.l0(true);
                return;
            case 23:
                zq4 zq4Var = (zq4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (zq4Var.R1 != null || (zq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    e41 I = m41.b0(eVar2).I(R.raw.folder_in, bm.V2(kh6.a0(null, null, 2131750579, zq4Var.W1)), arrayList4.size() <= 0 ? kh6.G(zq4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]) : kh6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                } else {
                    e41 I2 = m41.b0(eVar2).I(R.raw.contact_check, bm.V2(kh6.a0(null, null, 2131750631, zq4Var.W1)), kh6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I2.j = 5000;
                    I2.j();
                    return;
                }
            case 24:
                a35 a35Var = (a35) obj3;
                glc glcVar = (glc) obj2;
                Boolean bool2 = (Boolean) obj;
                if (glcVar != null) {
                    glcVar.a(bool2);
                }
                if (bool2.booleanValue()) {
                    a35Var.M0 = true;
                }
                a35Var.dismiss();
                return;
            case 25:
                gg7 gg7Var = (gg7) obj2;
                if (((Object[]) obj)[1] == ((j5b) obj3)) {
                    gg7Var.run();
                    return;
                }
                return;
            case 26:
                h85 h85Var = (h85) obj3;
                try {
                    ((glc) obj2).a((String) obj);
                    h85Var.close();
                    return;
                } catch (Throwable th) {
                    h85Var.close();
                    throw th;
                }
            case 27:
                ((h85) obj3).close();
                ((x1d) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (glc) obj2);
                return;
            default:
                e85 e85Var = (e85) obj3;
                y1d y1dVar = (y1d) obj2;
                String str2 = (String) obj;
                if (str2 == null) {
                    c.S("prepare disable backup: done!");
                    y1dVar.a(e85Var, null);
                    return;
                } else {
                    e85Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str2));
                    y1dVar.a(null, str2);
                    return;
                }
        }
    }

    public /* synthetic */ xx1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
