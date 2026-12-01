// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vv5(TLRPC.TL_error tL_error, ov1 ov1Var, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = tL_error;
        this.d = ov1Var;
        this.c = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0302, code lost:
    
        if (r10 != 16) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x030d, code lost:
    
        if (r10 != 3) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0319, code lost:
    
        if (r10 == 16) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d3, code lost:
    
        if (r0 != 16) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01de, code lost:
    
        if (r0 != 3) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ea, code lost:
    
        if (r0 == 16) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ActionBarLayout actionBarLayout;
        TLRPC.UserFull userFull;
        byte b;
        int i2;
        byte b2;
        byte b3;
        byte b4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b5 = 11;
        byte b6 = 17;
        byte b7 = 0;
        switch (this.a) {
            case 0:
                xv5 xv5Var = (xv5) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                yv5 yv5Var = xv5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    dw5 dw5Var = yv5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = dw5Var.j1;
                        if (chatFull != null) {
                            int i9 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i9;
                            if (i9 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            vi7.a0(dw5Var.a).x1(dw5Var.j1.invitesCount, dw5Var.W1);
                        }
                        zf1 zf1Var = dw5Var.Z1;
                        if (zf1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = dw5Var.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            kg1 kg1Var = zf1Var.a;
                            ArrayList arrayList = kg1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = bgc.h(kg1Var.getAccountInstance().a).n;
                            i = ((e) kg1Var).currentAccount;
                            if (new a87(i, tL_channelAdminLogEvent, kg1Var.p0, kg1Var.o0, kg1Var.f, kg1Var.U, true).U >= 0) {
                                kg1Var.N0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    kg1Var.E0.N = true;
                                    hg1 hg1Var = kg1Var.F;
                                    hg1Var.p(hg1Var.h, size2);
                                    kg1Var.X0();
                                }
                                kg1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = dw5Var.j1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (dw5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 1:
                nw5 nw5Var = (nw5) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error2 == null) {
                    nw5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = fg7.s1(nw5Var.a).N0(nw5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = nw5Var.p2;
                    }
                    if (nw5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nw5Var.p2.link));
                        p31.j(nw5Var.g2).j();
                        nw5Var.dismiss();
                    }
                }
                nw5Var.o2 = false;
                break;
            case 2:
                jw5 jw5Var = (jw5) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                jw5Var.h = null;
                jw5Var.c = arrayList2;
                jw5Var.d = arrayList3;
                l0a l0aVar = jw5Var.e;
                l0aVar.f(arrayList2, null);
                nw5 nw5Var2 = jw5Var.n;
                nw5Var2.E0(jw5Var.f - 1);
                jw5Var.f();
                if (!l0aVar.e() && jw5Var.b() <= 2) {
                    nw5Var2.p1.e(false, true);
                    break;
                }
                break;
            case 3:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                ov1 ov1Var = (ov1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user != null && !ogc.D(user)) {
                        m00.v(ve6.a0(null, null, 2131747907, ogc.k(user, true)), p31.b0(ov1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    p31.b0(ov1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 4:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                uj5 uj5Var = (uj5) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = LaunchActivity.C1;
                try {
                    uj5Var.run();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    ij.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity2 = (LaunchActivity) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                btb btbVar = (btb) this.b;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = btbVar;
                    launchActivity2.Q0 = vd4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    vd4.H(btbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 6:
                LaunchActivity launchActivity3 = (LaunchActivity) this.d;
                uj5 uj5Var2 = (uj5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str4 = LaunchActivity.C1;
                try {
                    uj5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        ij.u0(launchActivity3, ve6.M0(2131743467, null), true);
                    } else {
                        launchActivity3.F0(ij.K(launchActivity3, null, ve6.M0(2131751062, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 7:
                LaunchActivity launchActivity4 = (LaunchActivity) this.d;
                int[] iArr = (int[]) this.b;
                long[] jArr = (long[]) this.c;
                String str5 = LaunchActivity.C1;
                int i10 = iArr[0] - 1;
                iArr[0] = i10;
                if (i10 == 0) {
                    nr7.f(launchActivity4.P).k(nr7.y5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 8:
                LaunchActivity launchActivity5 = (LaunchActivity) this.d;
                btb btbVar2 = (btb) this.b;
                File file = (File) this.c;
                String str6 = LaunchActivity.C1;
                btbVar2.b(file, btbVar2.c);
                gl.d3(new v26(launchActivity5, b5));
                break;
            case 9:
                LaunchActivity launchActivity6 = (LaunchActivity) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                m46 m46Var = (m46) this.c;
                String str7 = LaunchActivity.C1;
                fg7.s1(launchActivity6.P).i4(user2, true, false);
                m46Var.a(user2);
                break;
            case 10:
                zj zjVar = (zj) this.d;
                String str8 = (String) this.b;
                String str9 = (String) this.c;
                LaunchActivity launchActivity7 = (LaunchActivity) zjVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (ctb.O0(string) != null && !ctb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (ctb.O0(string2) != null && ctb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || ctb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        btb O0 = ctb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                nr7.e().k(nr7.w4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                ctb.I1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            nr7.e().k(nr7.w4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = aub.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(z5f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (gl.P1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        ae4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                i96 i96Var = (i96) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.b;
                i96Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.a0(password, false)) {
                        ij.u0(i96Var.a, ve6.M0(2131743467, null), true);
                    }
                    a96 a96Var = new a96(i96Var, str13, (byte) 2);
                    if (!password.has_password) {
                        scc sccVar = new scc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        sccVar.k0 = a96Var;
                        i96Var.u(sccVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        i96Var.u(twoStepVerificationActivity, false);
                        a96Var.run();
                        break;
                    }
                }
                break;
            case 12:
                f96 f96Var = (f96) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.b;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    f96Var.getMessagesController().j4(tL_users_userFull.users, false);
                    f96Var.getMessagesController().c4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                dqc.m(user3, false, userFull != null && userFull.video_calls_available, f96Var.getParentActivity(), userFull, f96Var.getAccountInstance());
                break;
            case 13:
                t96 t96Var = (t96) this.d;
                u96 u96Var = (u96) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.c;
                s96 s96Var = t96Var.h;
                if (s96Var != null && t96Var.e == u96Var) {
                    s96Var.a(clickableSpan);
                    t96Var.e = null;
                    t96Var.b.e(true);
                    break;
                }
                break;
            case 14:
                dd6 dd6Var = (dd6) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                int i11 = dd6Var.e;
                if (!dd6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        fg7.s1(i11).j4(groupcall.users, false);
                        fg7.s1(i11).c4(groupcall.chats, false);
                        dd6Var.s = groupcall.call;
                        nr7.f(i11).k(nr7.F2, Long.valueOf(dd6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        gl.d3(new bd6(dd6Var, (byte) 4));
                    }
                    if (dd6Var.I) {
                        Runnable runnable = dd6Var.K;
                        if (runnable != null) {
                            gl.r(runnable);
                        }
                        bd6 bd6Var = new bd6(dd6Var, (byte) 5);
                        dd6Var.K = bd6Var;
                        gl.e3(bd6Var, dd6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 15:
                int[] iArr2 = (int[]) this.d;
                int[] iArr3 = (int[]) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int i12 = iArr2[0] + 1;
                iArr2[0] = i12;
                if (i12 >= iArr3[0] && runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 16:
                bg6 bg6Var = (bg6) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                ImageView imageView = new ImageView(bg6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ae4.g(e4, true);
                }
                gl.e3(new vv5(bg6Var, viewGroup, gLSurfaceView, b6), 100L);
                break;
            case 17:
                bg6 bg6Var2 = (bg6) this.d;
                try {
                    ((ViewGroup) this.b).removeView((GLSurfaceView) this.c);
                } catch (Exception e5) {
                    ae4.g(e5, true);
                }
                bg6Var2.J = true;
                bg6Var2.finishFragment();
                break;
            case 18:
                bg6 bg6Var3 = (bg6) this.d;
                hd[] hdVarArr = (hd[]) this.b;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.c;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                bg6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                bg6Var3.finishFragment();
                break;
            case 19:
                pg6 pg6Var = (pg6) this.d;
                og6 og6Var = (og6) this.b;
                og6 og6Var2 = (og6) this.c;
                ArrayList arrayList4 = pg6Var.J;
                if (og6Var != null) {
                    arrayList4.remove(og6Var);
                }
                arrayList4.add(og6Var2);
                pg6Var.K.k(og6Var2.a, og6Var2);
                pg6.q();
                nr7.e().k(nr7.G4, new Object[0]);
                break;
            case 20:
                ((yk6) this.d).E1((String) this.b, (TLRPC.auth_SentCode) this.c);
                break;
            case 21:
                ((yk6) this.d).p1((Bundle) this.b, (TLRPC.auth_SentCode) ((TLObject) this.c), true);
                break;
            case 22:
                cz czVar = (cz) this.d;
                EditText editText = (EditText) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                editText.removeTextChangedListener(czVar);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 23:
                li6 li6Var = (li6) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.b;
                yk6 yk6Var = li6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || yk6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            yk6Var.B1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        yk6Var.p1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    yk6Var.finishFragment();
                    yk6Var.e0.run();
                    break;
                }
                break;
            case 24:
                kj6 kj6Var = (kj6) this.d;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.b;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.c;
                TLRPC.FileLocation fileLocation = photoSize.location;
                kj6Var.O = fileLocation;
                kj6Var.P = photoSize2.location;
                kj6Var.e.n(jq5.e(fileLocation), "50_50", kj6Var.f, null);
                break;
            case 25:
                bk6 bk6Var = (bk6) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.c;
                byte b8 = bk6Var.i0;
                yk6 yk6Var2 = bk6Var.v0;
                bk6Var.y(false);
                bk6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = yk6Var2.getParentActivity();
                    if (parentActivity != null) {
                        bk6Var.o(new d96(bk6Var, parentActivity, (byte) 18));
                        break;
                    }
                } else {
                    bk6Var.h0 = tL_error6.text;
                    if (b8 == 3) {
                        int i13 = bk6Var.j0;
                        if (i13 != 4) {
                            b = 2;
                            if (i13 != 2) {
                                if (i13 != 17) {
                                }
                            }
                        }
                        bk6Var.r();
                        if (b8 == 15) {
                            nr7.e().a(bk6Var, nr7.j4);
                        } else if (b8 == 2) {
                            gl.z3(true);
                            nr7.e().a(bk6Var, nr7.j4);
                        } else if (b8 == 3) {
                            gl.y3(true);
                            nr7.e().a(bk6Var, nr7.k4);
                        }
                        bk6Var.f0 = true;
                        if (b8 != 3) {
                            i2 = ((e) yk6Var2).currentAccount;
                            ij.c0(i2, tL_error6, yk6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                bk6Var.c(true);
                                yk6Var2.I1(0, true, null, true);
                                break;
                            }
                        } else {
                            bk6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b8 == b) {
                        int i14 = bk6Var.j0;
                        b2 = 4;
                        if (i14 != 4) {
                        }
                        bk6Var.r();
                        if (b8 == 15) {
                        }
                        bk6Var.f0 = true;
                        if (b8 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        bk6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b8 == b2) {
                        int i15 = bk6Var.j0;
                        if (i15 != b) {
                            if (i15 != 17) {
                            }
                        }
                        bk6Var.r();
                    }
                    if (b8 == 15) {
                    }
                    bk6Var.f0 = true;
                    if (b8 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    bk6Var.w();
                }
                break;
            case 26:
                bk6 bk6Var2 = (bk6) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                byte b9 = bk6Var2.i0;
                yk6 yk6Var3 = bk6Var2.v0;
                bk6Var2.y(false);
                bk6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject9;
                    bk6Var2.t();
                    bk6Var2.s();
                    i3 = ((e) yk6Var3).currentAccount;
                    bgc.h(i3).v(user4);
                    i4 = ((e) yk6Var3).currentAccount;
                    bgc.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user4);
                    i5 = ((e) yk6Var3).currentAccount;
                    vi7.a0(i5).n1(arrayList5, null, true, true);
                    i6 = ((e) yk6Var3).currentAccount;
                    fg7.s1(i6).i4(user4, false, false);
                    i7 = ((e) yk6Var3).currentAccount;
                    nr7.f(i7).k(47, new Object[0]);
                    yk6Var3.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b9 == 3) {
                        gl.U();
                    }
                    bk6Var2.o(new oj6(bk6Var2, (byte) 5));
                    break;
                } else {
                    bk6Var2.h0 = tL_error7.text;
                    bk6Var2.g0 = false;
                    yk6Var3.J1(false, true);
                    if (b9 == 3) {
                        int i16 = bk6Var2.j0;
                        if (i16 != 4) {
                            b3 = 2;
                            if (i16 != 2) {
                                if (i16 != 17) {
                                }
                            }
                        }
                        bk6Var2.r();
                        if (b9 == 15) {
                            nr7.e().a(bk6Var2, nr7.j4);
                        } else if (b9 == 2) {
                            gl.z3(true);
                            nr7.e().a(bk6Var2, nr7.j4);
                        } else if (b9 == 3) {
                            gl.y3(true);
                            nr7.e().a(bk6Var2, nr7.k4);
                        }
                        bk6Var2.f0 = true;
                        if (b9 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                yk6Var3.y1(ve6.M0(2131745790, null), ve6.M0(2131748925, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                bk6Var2.w();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                bk6Var2.c(true);
                                yk6Var3.I1(0, true, null, true);
                                yk6Var3.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                yk6Var3.y1(ve6.M0(2131745790, null), ve6.M0(2131750639, "FloodWait"));
                            } else {
                                yk6Var3.y1(ve6.M0(2131745790, null), ve6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i17 = 0;
                            while (true) {
                                dl2 dl2Var = bk6Var2.f;
                                rl2[] rl2VarArr = dl2Var.f;
                                if (i17 >= rl2VarArr.length) {
                                    dl2Var.e = false;
                                    rl2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    rl2VarArr[i17].setText("");
                                    i17++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b9 == b3) {
                        int i18 = bk6Var2.j0;
                        b4 = 4;
                        if (i18 != 4) {
                        }
                        bk6Var2.r();
                        if (b9 == 15) {
                        }
                        bk6Var2.f0 = true;
                        if (b9 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b9 == b4) {
                        int i19 = bk6Var2.j0;
                        if (i19 != b3) {
                            if (i19 != 17) {
                            }
                        }
                        bk6Var2.r();
                    }
                    if (b9 == 15) {
                    }
                    bk6Var2.f0 = true;
                    if (b9 != 3) {
                    }
                }
                break;
            case 27:
                bk6 bk6Var3 = (bk6) this.d;
                Bundle bundle2 = (Bundle) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                bk6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                bk6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    bk6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    bk6Var3.j0 = 16;
                }
                bk6Var3.v0.p1(bundle2, tL_auth_sentCode, true);
                break;
            case 28:
                gk6 gk6Var = (gk6) this.d;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                o51 o51Var = gk6Var.b;
                yk6 yk6Var4 = gk6Var.w;
                gk6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            gl.e3(new ck6(gk6Var, b7), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                yk6Var4.I1(0, true, null, true);
                                yk6Var4.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                                break;
                            } else {
                                gk6Var.e = tL_error8.text;
                                gk6Var.f = false;
                                o51Var.setLoading(false);
                                new p31(yk6Var4.a0, null).H(R.raw.error, ve6.a0(null, null, 2131743525, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    gk6Var.f = false;
                    o51Var.setLoading(false);
                    xn5 parentLayout = yk6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) pp1.m(1, fragmentStack);
                        ArrayList arrayList6 = new ArrayList(fragmentStack);
                        int size3 = arrayList6.size();
                        int i20 = 0;
                        while (i20 < size3) {
                            Object obj = arrayList6.get(i20);
                            i20++;
                            e eVar2 = (e) obj;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    yk6Var4.p1(gk6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
            default:
                gk6 gk6Var2 = (gk6) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.c;
                yk6 yk6Var5 = gk6Var2.w;
                yk6Var5.e = true;
                yk6 yk6Var6 = (yk6) LaunchActivity.M();
                if (yk6Var6 == null) {
                    i8 = ((e) yk6Var5).currentAccount;
                    yk6Var6 = new yk6(i8);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(yk6Var6);
                    }
                }
                yk6Var6.E1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
        }
    }

    public /* synthetic */ vv5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public /* synthetic */ vv5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
