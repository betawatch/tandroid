// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wj7(vx vxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = vxVar;
        this.b = i;
        this.d = iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 5;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                gk7 gk7Var = (gk7) this.c;
                int i = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (k97.b4(message)) {
                        i = 5;
                    } else if (k97.d5(message)) {
                        i = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = gk7Var.b;
                    if (i == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + k97.B0(message)).stepThis().dispose();
                        break;
                    } else if (i == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + k97.I1(gk7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + k97.B0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + k97.B0(message)).stepThis().dispose();
                        gk7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + k97.B0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    gk7Var.p(e, true);
                    return;
                }
            case 1:
                int i2 = this.b;
                Context context = (Context) this.c;
                qy0[] qy0VarArr = (qy0[]) this.d;
                String str = qh7.s1(i2).n4.k3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                q11.u(context, str);
                qy0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i3 = this.b;
                ie7 ie7Var = (ie7) this.d;
                iArr[0] = i3;
                ie7Var.run();
                break;
            case 3:
                o oVar = (o) this.c;
                String str2 = (String) this.d;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new hc7((Object) oVar, (Object) arrayList, (Object) hashMap, (Object) str2, i4, (byte) 4));
                break;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                qh7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                er0.b(i5).c(-chat.id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                nu nuVar = (nu) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == nuVar) {
                    oVar2.O0 = null;
                    break;
                }
                break;
            case 6:
                vx vxVar = (vx) this.c;
                int i7 = this.b;
                int[] iArr2 = (int[]) this.d;
                vxVar.L = i7;
                vxVar.K = iArr2;
                vxVar.N.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i8 = this.b;
                ut7[] ut7VarArr = (ut7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (ut7VarArr[0] != null) {
                    yt7.f(i8).n(ut7VarArr[0], 62);
                    ut7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                v51 v51Var = (v51) this.c;
                v51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                yt7.f(v51Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i9 = this.b;
                qy0[] qy0VarArr2 = (qy0[]) this.d;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse(str3);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                xsc.g(LaunchActivity.H1, i9, tL_inputGroupCallSlug, false, null, null);
                qy0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                gw1 gw1Var = (gw1) this.c;
                int i10 = this.b;
                uz uzVar = (uz) this.d;
                gw1Var.A0.A0(0, i10, null);
                if (!ul.G3(uzVar)) {
                    uzVar.clearFocus();
                    uzVar.requestFocus();
                }
                ul.f3(new up1(uzVar, null == true ? 1 : 0), 100L);
                break;
            case 13:
                ku1 ku1Var = (ku1) this.c;
                km1 km1Var = (km1) this.d;
                int i11 = this.b;
                k97 messageObject = km1Var.getMessageObject();
                gw1 gw1Var2 = ku1Var.a.R;
                gw1Var2.k(i11, messageObject.f1(), true, k97.B0(messageObject.k) == gw1Var2.d7 ? 1 : 0, true, 0);
                break;
            case 14:
                w32 w32Var = (w32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    w32Var.N = tL_webViewResultUrl.query_id;
                    w32Var.J.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    ul.e3(w32Var.h0);
                    break;
                }
                break;
            case 15:
                wyc.O0(this.b, (nvb) this.d, ((u52) this.c).getContext());
                break;
            case 16:
                t82 t82Var = (t82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                t82Var.k0 = 0;
                t82Var.j0 = i13;
                if (view instanceof ksb) {
                    t82Var.i0((ksb) view, true);
                    break;
                } else {
                    t82Var.K.g(t82Var.U0);
                    break;
                }
            case 17:
                ma2 ma2Var = (ma2) this.c;
                um umVar = (um) this.d;
                int i14 = this.b;
                Editable text = ma2Var.h.getText();
                int spanStart = text.getSpanStart(umVar);
                int spanEnd = text.getSpanEnd(umVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ma2Var.h.getText().delete(spanStart, spanEnd);
                    ja2 ja2Var = ma2Var.h;
                    ja2Var.setSelection(Math.min(i14 - i15, ja2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                zk3 zk3Var = (zk3) this.c;
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                xl3 xl3Var = zk3Var.k0;
                ArrayList arrayList2 = xl3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    xl3Var.T1.add(i16, dialog);
                    xl3Var.f0[0].b(true);
                    break;
                }
                break;
            case 19:
                vl3 vl3Var = (vl3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                wl3 wl3Var = vl3Var.h;
                xl3 xl3Var2 = vl3Var.i;
                xl3Var2.U1 = true;
                xl3Var2.getMessagesController().b(0, i17, dialog2.id);
                xl3Var2.U1 = false;
                ArrayList W0 = xl3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = xl3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        xl3Var2.U4(true, true);
                        wl3Var.y.D();
                        wl3Var.b(true);
                        xl3Var2.H2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            xl3Var2.U4(true, true);
                            wl3Var.b(true);
                            xl3Var2.H2();
                            break;
                        } else {
                            if (!xl3Var2.T1.isEmpty()) {
                                xl3Var2.T1.remove(0);
                            }
                            wl3Var.y.D();
                            wl3Var.b(true);
                            break;
                        }
                    }
                } else {
                    wl3Var.b(false);
                    break;
                }
                break;
            case 20:
                j4a j4aVar = (j4a) this.c;
                int i18 = this.b;
                String str4 = (String) this.d;
                int i19 = j4aVar.t0;
                j4aVar.r = null;
                if (i18 == j4aVar.e0) {
                    if (j4aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(j4aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str4;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    j4aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tL_channels_searchPosts, new dg7((Object) j4aVar, i18, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i20 = this.b;
                int[] iArr4 = (int[]) this.c;
                up3 up3Var = (up3) this.d;
                yt7 f = yt7.f(i20);
                for (int i21 : iArr4) {
                    f.n(up3Var, i21);
                }
                break;
            case 22:
                ss3 ss3Var = (ss3) this.c;
                k97 k97Var = (k97) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = ss3Var.H;
                TLRPC.Document F0 = k97Var.F0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document F02 = ((k97) arrayList3.get(i23)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i23);
                        ss3Var.getNotificationCenter().k(yt7.g5, new Object[0]);
                        if (i22 == 0) {
                            yt7.e().k(yt7.U4, 1, fg6.a0("MessageNotFound", null, 2131748296, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                i04 i04Var = (i04) this.c;
                qm6 qm6Var = (qm6) this.d;
                int i24 = this.b;
                e eVar = i04Var.Q2.i1;
                if (eVar instanceof gw1) {
                    gw1 gw1Var3 = (gw1) eVar;
                    gw1Var3.i6();
                    undoView = gw1Var3.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (qm6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(qm6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                t34 t34Var = (t34) this.c;
                wd[] wdVarArr = (wd[]) this.d;
                int i25 = this.b;
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new ku0(t34Var, i25, b));
                    wdVarArr[0].show();
                    break;
                }
                break;
            case 25:
                ((FfmpegAudioWaveformLoader) this.c).lambda$new$0((String) this.d, this.b);
                break;
            case 26:
                ((FfmpegAudioWaveformLoader) this.c).lambda$receiveChunk$1((short[]) this.d, this.b);
                break;
            case 27:
                int i26 = this.b;
                e eVar2 = (e) this.c;
                mkc mkcVar = (mkc) this.d;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new dg7((Object) eVar2, i26, (Object) mkcVar, (byte) 7));
                break;
            case 28:
                ((View) this.d).postOnAnimation(new kn3(this.c, this.b, (byte) 10));
                break;
            default:
                a85 a85Var = (a85) this.c;
                e7d e7dVar = (e7d) this.d;
                int i27 = this.b;
                b85 b85Var = a85Var.c;
                if (b85Var.c(e7dVar, i27)) {
                    b85Var.f("invalid streaming JSON");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wj7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ wj7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wj7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
