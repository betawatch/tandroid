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
import android.widget.OverScroller;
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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yw5(TLRPC.TL_error tL_error, bw1 bw1Var, TLRPC.User user) {
        this.a = (byte) 4;
        this.b = tL_error;
        this.d = bw1Var;
        this.c = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02d0, code lost:
    
        if (r10 != 16) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02db, code lost:
    
        if (r10 != 3) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02e7, code lost:
    
        if (r10 == 16) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a1, code lost:
    
        if (r0 != 16) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ac, code lost:
    
        if (r0 != 3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b8, code lost:
    
        if (r0 == 16) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ed  */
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
        byte b5 = 11;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                ax5 ax5Var = (ax5) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.c;
                bx5 bx5Var = ax5Var.a;
                if (tL_error == null) {
                    boolean z = tLObject instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    gx5 gx5Var = bx5Var.c;
                    if (!z) {
                        TLRPC.ChatFull chatFull = gx5Var.j1;
                        if (chatFull != null) {
                            int i8 = chatFull.invitesCount - 1;
                            chatFull.invitesCount = i8;
                            if (i8 < 0) {
                                chatFull.invitesCount = 0;
                            }
                            ak7.a0(gx5Var.a).y1(gx5Var.j1.invitesCount, gx5Var.W1);
                        }
                        mg1 mg1Var = gx5Var.Z1;
                        if (mg1Var != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = gx5Var.h1;
                            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                            xg1 xg1Var = mg1Var.a;
                            ArrayList arrayList = xg1Var.q0;
                            int size = arrayList.size();
                            tL_chatInviteExported.revoked = true;
                            TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                            tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported;
                            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                            tL_channelAdminLogEvent.user_id = nic.h(xg1Var.getAccountInstance().a).n;
                            i = ((e) xg1Var).currentAccount;
                            if (new e97(i, tL_channelAdminLogEvent, xg1Var.p0, xg1Var.o0, xg1Var.f, xg1Var.U, true).U >= 0) {
                                xg1Var.O0();
                                int size2 = arrayList.size() - size;
                                if (size2 > 0) {
                                    xg1Var.E0.N = true;
                                    ug1 ug1Var = xg1Var.F;
                                    ug1Var.p(ug1Var.h, size2);
                                    xg1Var.Y0();
                                }
                                xg1Var.A0.remove(tL_chatInviteExported.link);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject;
                        TLRPC.ChatFull chatFull2 = gx5Var.j1;
                        if (chatFull2 != null) {
                            chatFull2.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (gx5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = chatFull2.exported_invite;
                            break;
                        }
                    }
                }
                break;
            case 1:
                qx5 qx5Var = (qx5) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tL_error2 == null) {
                    qx5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull N0 = kh7.s1(qx5Var.a).N0(qx5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = qx5Var.p2;
                    }
                    if (qx5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qx5Var.p2.link));
                        c41.j(qx5Var.g2).j();
                        qx5Var.dismiss();
                    }
                }
                qx5Var.o2 = false;
                break;
            case 2:
                mx5 mx5Var = (mx5) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                mx5Var.h = null;
                mx5Var.c = arrayList2;
                mx5Var.d = arrayList3;
                j2a j2aVar = mx5Var.e;
                j2aVar.f(arrayList2, null);
                qx5 qx5Var2 = mx5Var.n;
                qx5Var2.E0(mx5Var.f - 1);
                mx5Var.f();
                if (!j2aVar.e() && mx5Var.b() <= 2) {
                    qx5Var2.p1.e(false, true);
                    break;
                }
                break;
            case 3:
                ny5 ny5Var = (ny5) this.d;
                OverScroller overScroller = (OverScroller) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ny5Var.D != null && overScroller.computeScrollOffset()) {
                    ny5Var.d0 = Math.max(0.0f, Math.min(ny5Var.c0, overScroller.getCurrY()));
                    ny5Var.D.invalidate();
                    ny5Var.D.postOnAnimation(runnableArr[0]);
                    break;
                }
                break;
            case 4:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                bw1 bw1Var = (bw1) this.d;
                TLRPC.User user = (TLRPC.User) this.c;
                String str = LaunchActivity.C1;
                if (tL_error3 == null) {
                    if (user != null && !bjc.D(user)) {
                        a10.v(ag6.a0(null, null, 2131747862, bjc.k(user, true)), c41.b0(bw1Var), R.raw.contact_check, 36);
                        break;
                    }
                } else {
                    c41.b0(bw1Var).g0(tL_error3, false);
                    break;
                }
                break;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                oh5 oh5Var = (oh5) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = LaunchActivity.C1;
                try {
                    oh5Var.run();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                if (tLObject3 instanceof TLRPC.TL_help_deepLinkInfo) {
                    TLRPC.TL_help_deepLinkInfo tL_help_deepLinkInfo = (TLRPC.TL_help_deepLinkInfo) tLObject3;
                    rj.u0(launchActivity, tL_help_deepLinkInfo.message, tL_help_deepLinkInfo.update_app);
                    break;
                }
                break;
            case 6:
                LaunchActivity launchActivity2 = (LaunchActivity) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                kvb kvbVar = (kvb) this.b;
                String str3 = LaunchActivity.C1;
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.i0();
                    break;
                } else {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject4;
                    launchActivity2.S0 = kvbVar;
                    launchActivity2.Q0 = ze4.s(null, tL_wallPaper.document);
                    launchActivity2.R0 = tL_wallPaper;
                    ze4.H(kvbVar.F).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    break;
                }
            case 7:
                LaunchActivity launchActivity3 = (LaunchActivity) this.d;
                oh5 oh5Var2 = (oh5) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str4 = LaunchActivity.C1;
                try {
                    oh5Var2.run();
                    if ("APP_VERSION_OUTDATED".equals(tL_error4.text)) {
                        rj.u0(launchActivity3, ag6.M0(2131743416, null), true);
                    } else {
                        launchActivity3.F0(rj.K(launchActivity3, null, ag6.M0(2131751062, null) + "\n" + tL_error4.text));
                    }
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 8:
                LaunchActivity launchActivity4 = (LaunchActivity) this.d;
                int[] iArr = (int[]) this.b;
                long[] jArr = (long[]) this.c;
                String str5 = LaunchActivity.C1;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    rt7.f(launchActivity4.P).k(rt7.A5, new Object[0]);
                    launchActivity4.p0(jArr, false);
                    break;
                }
                break;
            case 9:
                LaunchActivity launchActivity5 = (LaunchActivity) this.d;
                kvb kvbVar2 = (kvb) this.b;
                File file = (File) this.c;
                String str6 = LaunchActivity.C1;
                kvbVar2.b(file, kvbVar2.c);
                pl.e3(new z36(launchActivity5, b5));
                break;
            case 10:
                LaunchActivity launchActivity6 = (LaunchActivity) this.d;
                TLRPC.User user2 = (TLRPC.User) this.b;
                q56 q56Var = (q56) this.c;
                String str7 = LaunchActivity.C1;
                kh7.s1(launchActivity6.P).j4(user2, true, false);
                q56Var.a(user2);
                break;
            case 11:
                ik ikVar = (ik) this.d;
                String str8 = (String) this.b;
                String str9 = (String) this.c;
                LaunchActivity launchActivity7 = (LaunchActivity) ikVar.b;
                String str10 = LaunchActivity.C1;
                if (!"rebuild".equals(str8)) {
                    if (!"keys".equals(str8)) {
                        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                        String str11 = "Blue";
                        String string = sharedPreferences.getString("lastDayTheme", "Blue");
                        if (lvb.O0(string) != null && !lvb.O0(string).o()) {
                            str11 = string;
                        }
                        String str12 = "Dark Blue";
                        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                        if (lvb.O0(string2) != null && lvb.O0(string2).o()) {
                            str12 = string2;
                        }
                        boolean z2 = "night".equals(str8) || !("day".equals(str8) || lvb.I.o());
                        if (z2) {
                            str11 = str12;
                        }
                        kvb O0 = lvb.O0(str11);
                        StringBuilder sb = new StringBuilder("DEBUG_THEME ");
                        sb.append(z2 ? "night" : "day");
                        sb.append(" (");
                        sb.append(O0.k());
                        sb.append("), style ");
                        sb.append(str9);
                        Log.i("tmessages", sb.toString());
                        if (!"instant".equals(str9)) {
                            if (!"fade".equals(str9)) {
                                rt7.e().k(rt7.y4, O0, Boolean.FALSE, new int[]{launchActivity7.y0.getMeasuredWidth() / 2, launchActivity7.y0.getMeasuredHeight() / 2}, -1, Boolean.valueOf(z2), null);
                                break;
                            } else {
                                lvb.I1(O0, false, -1, null);
                                break;
                            }
                        } else {
                            rt7.e().k(rt7.y4, O0, Boolean.FALSE, null, -1);
                            break;
                        }
                    } else {
                        HashSet r = jwb.r();
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = r.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(s8f.c(intValue));
                        }
                        Log.i("tmessages", "DEBUG_THEME keys on screen (" + r.size() + "): " + ((Object) sb2));
                        break;
                    }
                } else {
                    try {
                        launchActivity7.y0(true);
                        if (pl.Q1() && (actionBarLayout = launchActivity7.r0) != null) {
                            actionBarLayout.W(true, true);
                        }
                        Log.i("tmessages", "DEBUG_THEME rebuilt fragment views");
                        break;
                    } catch (Exception e3) {
                        ef4.g(e3, true);
                        return;
                    }
                }
                break;
            case 12:
                na6 na6Var = (na6) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                String str13 = (String) this.b;
                na6Var.c();
                if (tLObject5 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject5;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        rj.u0(na6Var.a, ag6.M0(2131743416, null), true);
                    }
                    fa6 fa6Var = new fa6(na6Var, str13, (byte) 2);
                    if (!password.has_password) {
                        efc efcVar = new efc(TextUtils.isEmpty(password.email_unconfirmed_pattern) ? 6 : 5, password);
                        efcVar.k0 = fa6Var;
                        na6Var.u(efcVar, false);
                        break;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.J = password;
                        twoStepVerificationActivity.K = false;
                        na6Var.u(twoStepVerificationActivity, false);
                        fa6Var.run();
                        break;
                    }
                }
                break;
            case 13:
                ja6 ja6Var = (ja6) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.User user3 = (TLRPC.User) this.b;
                if (tLObject6 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject6;
                    ja6Var.getMessagesController().k4(tL_users_userFull.users, false);
                    ja6Var.getMessagesController().d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                } else {
                    userFull = null;
                }
                psc.m(user3, false, userFull != null && userFull.video_calls_available, ja6Var.getParentActivity(), userFull, ja6Var.getAccountInstance());
                break;
            case 14:
                ya6 ya6Var = (ya6) this.d;
                za6 za6Var = (za6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.c;
                xa6 xa6Var = ya6Var.h;
                if (xa6Var != null && ya6Var.e == za6Var) {
                    xa6Var.a(clickableSpan);
                    ya6Var.e = null;
                    ya6Var.b.e(true);
                    break;
                }
                break;
            case 15:
                ie6 ie6Var = (ie6) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                int i10 = ie6Var.e;
                if (!ie6Var.w) {
                    if (tLObject7 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject7;
                        kh7.s1(i10).k4(groupcall.users, false);
                        kh7.s1(i10).d4(groupcall.chats, false);
                        ie6Var.s = groupcall.call;
                        rt7.f(i10).k(rt7.H2, Long.valueOf(ie6Var.s.id));
                    } else if (tL_error5 != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error5.text)) {
                        pl.e3(new ge6(ie6Var, (byte) 4));
                    }
                    if (ie6Var.I) {
                        Runnable runnable = ie6Var.K;
                        if (runnable != null) {
                            pl.r(runnable);
                        }
                        ge6 ge6Var = new ge6(ie6Var, (byte) 5);
                        ie6Var.K = ge6Var;
                        pl.f3(ge6Var, ie6Var.o() ? 5000 : 20000);
                        break;
                    }
                }
                break;
            case 16:
                int[] iArr2 = (int[]) this.d;
                int[] iArr3 = (int[]) this.b;
                Runnable runnable2 = (Runnable) this.c;
                int i11 = iArr2[0] + 1;
                iArr2[0] = i11;
                if (i11 >= iArr3[0] && runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 17:
                gh6 gh6Var = (gh6) this.d;
                Bitmap bitmap = (Bitmap) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                ImageView imageView = new ImageView(gh6Var.getParentActivity());
                imageView.setImageBitmap(bitmap);
                ViewGroup viewGroup = (ViewGroup) gLSurfaceView.getParent();
                try {
                    viewGroup.addView(imageView, viewGroup.indexOfChild(gLSurfaceView));
                } catch (Exception e4) {
                    ef4.g(e4, true);
                }
                pl.f3(new yw5(gh6Var, viewGroup, gLSurfaceView, (byte) 18), 100L);
                break;
            case 18:
                gh6 gh6Var2 = (gh6) this.d;
                try {
                    ((ViewGroup) this.b).removeView((GLSurfaceView) this.c);
                } catch (Exception e5) {
                    ef4.g(e5, true);
                }
                gh6Var2.J = true;
                gh6Var2.finishFragment();
                break;
            case 19:
                gh6 gh6Var3 = (gh6) this.d;
                qd[] qdVarArr = (qd[]) this.b;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.c;
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                qdVarArr[0] = null;
                gh6Var3.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                gh6Var3.finishFragment();
                break;
            case 20:
                uh6 uh6Var = (uh6) this.d;
                th6 th6Var = (th6) this.b;
                th6 th6Var2 = (th6) this.c;
                ArrayList arrayList4 = uh6Var.J;
                if (th6Var != null) {
                    arrayList4.remove(th6Var);
                }
                arrayList4.add(th6Var2);
                uh6Var.K.k(th6Var2.a, th6Var2);
                uh6.q();
                rt7.e().k(rt7.I4, new Object[0]);
                break;
            case 21:
                ((dm6) this.d).F1((String) this.b, (TLRPC.auth_SentCode) this.c);
                break;
            case 22:
                ((dm6) this.d).q1((Bundle) this.b, (TLRPC.auth_SentCode) ((TLObject) this.c), true);
                break;
            case 23:
                qz qzVar = (qz) this.d;
                EditText editText = (EditText) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                editText.removeTextChangedListener(qzVar);
                editText.removeCallbacks((Runnable) atomicReference.get());
                ((Runnable) atomicReference.get()).run();
                break;
            case 24:
                qj6 qj6Var = (qj6) this.d;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.b;
                dm6 dm6Var = qj6Var.a0;
                if (!(tLObject8 instanceof TL_account.TL_emailVerified) || dm6Var.G != 3) {
                    if (!(tLObject8 instanceof TL_account.TL_emailVerifiedLogin)) {
                        if (tLObject8 instanceof TLRPC.TL_auth_authorization) {
                            dm6Var.C1((TLRPC.TL_auth_authorization) tLObject8, false);
                            break;
                        }
                    } else {
                        dm6Var.q1(bundle, ((TL_account.TL_emailVerifiedLogin) tLObject8).sent_code, true);
                        break;
                    }
                } else {
                    dm6Var.finishFragment();
                    dm6Var.e0.run();
                    break;
                }
                break;
            case 25:
                pk6 pk6Var = (pk6) this.d;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) this.b;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) this.c;
                TLRPC.FileLocation fileLocation = photoSize.location;
                pk6Var.O = fileLocation;
                pk6Var.P = photoSize2.location;
                pk6Var.e.n(lr5.e(fileLocation), "50_50", pk6Var.f, null);
                break;
            case 26:
                gl6 gl6Var = (gl6) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                TL_account.confirmPhone confirmphone = (TL_account.confirmPhone) this.c;
                byte b7 = gl6Var.i0;
                dm6 dm6Var2 = gl6Var.v0;
                gl6Var.y(false);
                gl6Var.g0 = false;
                if (tL_error6 == null) {
                    Activity parentActivity = dm6Var2.getParentActivity();
                    if (parentActivity != null) {
                        gl6Var.o(new e86(gl6Var, parentActivity, (byte) 20));
                        break;
                    }
                } else {
                    gl6Var.h0 = tL_error6.text;
                    if (b7 == 3) {
                        int i12 = gl6Var.j0;
                        if (i12 != 4) {
                            b = 2;
                            if (i12 != 2) {
                                if (i12 != 17) {
                                }
                            }
                        }
                        gl6Var.r();
                        if (b7 == 15) {
                            rt7.e().a(gl6Var, rt7.l4);
                        } else if (b7 == 2) {
                            pl.A3(true);
                            rt7.e().a(gl6Var, rt7.l4);
                        } else if (b7 == 3) {
                            pl.z3(true);
                            rt7.e().a(gl6Var, rt7.m4);
                        }
                        gl6Var.f0 = true;
                        if (b7 != 3) {
                            i2 = ((e) dm6Var2).currentAccount;
                            rj.c0(i2, tL_error6, dm6Var2, confirmphone, new Object[0]);
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY") && !tL_error6.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error6.text.contains("PHONE_CODE_EXPIRED")) {
                                gl6Var.c(true);
                                dm6Var2.J1(0, true, null, true);
                                break;
                            }
                        } else {
                            gl6Var.w();
                            break;
                        }
                    } else {
                        b = 2;
                    }
                    if (b7 == b) {
                        int i13 = gl6Var.j0;
                        b2 = 4;
                        if (i13 != 4) {
                        }
                        gl6Var.r();
                        if (b7 == 15) {
                        }
                        gl6Var.f0 = true;
                        if (b7 != 3) {
                        }
                        if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        gl6Var.w();
                    } else {
                        b2 = 4;
                    }
                    if (b7 == b2) {
                        int i14 = gl6Var.j0;
                        if (i14 != b) {
                            if (i14 != 17) {
                            }
                        }
                        gl6Var.r();
                    }
                    if (b7 == 15) {
                    }
                    gl6Var.f0 = true;
                    if (b7 != 3) {
                    }
                    if (tL_error6.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    gl6Var.w();
                }
                break;
            case 27:
                gl6 gl6Var2 = (gl6) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                byte b8 = gl6Var2.i0;
                dm6 dm6Var3 = gl6Var2.v0;
                gl6Var2.y(false);
                gl6Var2.g0 = false;
                if (tL_error7 == null) {
                    TLRPC.User user4 = (TLRPC.User) tLObject9;
                    gl6Var2.t();
                    gl6Var2.s();
                    i3 = ((e) dm6Var3).currentAccount;
                    nic.h(i3).v(user4);
                    i4 = ((e) dm6Var3).currentAccount;
                    nic.h(i4).u(true);
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(user4);
                    i5 = ((e) dm6Var3).currentAccount;
                    ak7.a0(i5).o1(arrayList5, null, true, true);
                    i6 = ((e) dm6Var3).currentAccount;
                    kh7.s1(i6).j4(user4, false, false);
                    i7 = ((e) dm6Var3).currentAccount;
                    rt7.f(i7).k(49, new Object[0]);
                    dm6Var3.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b8 == 3) {
                        pl.U();
                    }
                    gl6Var2.o(new tk6(gl6Var2, (byte) 5));
                    break;
                } else {
                    gl6Var2.h0 = tL_error7.text;
                    gl6Var2.g0 = false;
                    dm6Var3.K1(false, true);
                    if (b8 == 3) {
                        int i15 = gl6Var2.j0;
                        if (i15 != 4) {
                            b3 = 2;
                            if (i15 != 2) {
                                if (i15 != 17) {
                                }
                            }
                        }
                        gl6Var2.r();
                        if (b8 == 15) {
                            rt7.e().a(gl6Var2, rt7.l4);
                        } else if (b8 == 2) {
                            pl.A3(true);
                            rt7.e().a(gl6Var2, rt7.l4);
                        } else if (b8 == 3) {
                            pl.z3(true);
                            rt7.e().a(gl6Var2, rt7.m4);
                        }
                        gl6Var2.f0 = true;
                        if (b8 != 3) {
                            if (tL_error7.text.contains("PHONE_NUMBER_INVALID")) {
                                dm6Var3.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, "InvalidPhoneNumber"));
                            } else if (tL_error7.text.contains("PHONE_CODE_EMPTY") || tL_error7.text.contains("PHONE_CODE_INVALID")) {
                                gl6Var2.w();
                                break;
                            } else if (tL_error7.text.contains("PHONE_CODE_EXPIRED")) {
                                gl6Var2.c(true);
                                dm6Var3.J1(0, true, null, true);
                                dm6Var3.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, "CodeExpired"));
                            } else if (tL_error7.text.startsWith("FLOOD_WAIT")) {
                                dm6Var3.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, "FloodWait"));
                            } else {
                                dm6Var3.z1(ag6.M0(2131745742, null), ag6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error7.text);
                            }
                            int i16 = 0;
                            while (true) {
                                ql2 ql2Var = gl6Var2.f;
                                em2[] em2VarArr = ql2Var.f;
                                if (i16 >= em2VarArr.length) {
                                    ql2Var.e = false;
                                    em2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    em2VarArr[i16].setText("");
                                    i16++;
                                }
                            }
                        }
                    } else {
                        b3 = 2;
                    }
                    if (b8 == b3) {
                        int i17 = gl6Var2.j0;
                        b4 = 4;
                        if (i17 != 4) {
                        }
                        gl6Var2.r();
                        if (b8 == 15) {
                        }
                        gl6Var2.f0 = true;
                        if (b8 != 3) {
                        }
                    } else {
                        b4 = 4;
                    }
                    if (b8 == b4) {
                        int i18 = gl6Var2.j0;
                        if (i18 != b3) {
                            if (i18 != 17) {
                            }
                        }
                        gl6Var2.r();
                    }
                    if (b8 == 15) {
                    }
                    gl6Var2.f0 = true;
                    if (b8 != 3) {
                    }
                }
                break;
            case 28:
                gl6 gl6Var3 = (gl6) this.d;
                Bundle bundle2 = (Bundle) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                gl6Var3.r0 = bundle2;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject10;
                gl6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    gl6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    gl6Var3.j0 = 16;
                }
                gl6Var3.v0.q1(bundle2, tL_auth_sentCode, true);
                break;
            default:
                ml6 ml6Var = (ml6) this.d;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                b61 b61Var = ml6Var.b;
                dm6 dm6Var4 = ml6Var.w;
                ml6Var.s = -1;
                if (!(tLObject11 instanceof TLRPC.auth_SentCode)) {
                    if (tL_error8 != null) {
                        String str14 = tL_error8.text;
                        if (str14 != null && str14.startsWith("FLOOD_WAIT_")) {
                            pl.f3(new hl6(ml6Var, b6), Integer.parseInt(tL_error8.text.substring(11)) * 1000);
                            break;
                        } else {
                            String str15 = tL_error8.text;
                            if (str15 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str15)) {
                                dm6Var4.J1(0, true, null, true);
                                dm6Var4.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                                break;
                            } else {
                                ml6Var.e = tL_error8.text;
                                ml6Var.f = false;
                                b61Var.setLoading(false);
                                new c41(dm6Var4.a0, null).H(R.raw.error, ag6.a0(null, null, 2131743474, tL_error8.text));
                                break;
                            }
                        }
                    }
                } else {
                    ml6Var.f = false;
                    b61Var.setLoading(false);
                    zo5 parentLayout = dm6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) cq1.n(1, fragmentStack);
                        ArrayList arrayList6 = new ArrayList(fragmentStack);
                        int size3 = arrayList6.size();
                        int i19 = 0;
                        while (i19 < size3) {
                            Object obj = arrayList6.get(i19);
                            i19++;
                            e eVar2 = (e) obj;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    dm6Var4.q1(ml6Var.d, (TLRPC.auth_SentCode) tLObject11, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yw5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = obj3;
    }

    public /* synthetic */ yw5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
