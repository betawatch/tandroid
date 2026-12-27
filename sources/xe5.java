// default package

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xe5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        j9d j9dVar;
        Object obj;
        Object obj2;
        Object obj3;
        q56 q56Var;
        ji1 ji1Var;
        int i;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 6;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((bf5) obj6).l((TL_wallet.walletStakingInfo) obj5);
                break;
            case 1:
                wp7.w1(((ug5) obj6).a).f4((TLRPC.Updates) obj5, false);
                break;
            case 2:
                hh5 hh5Var = (hh5) obj6;
                gy7 gy7Var = (gy7) obj5;
                if (!hh5Var.e) {
                    gy7Var.f0 = true;
                    Runnable runnable = hh5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((nl5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((nm5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((nm5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    wg2 wg2Var = (wg2) arrayList.get(i2);
                    if (wg2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, wg2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(wg2Var.a, wg2Var.b);
                    }
                    i2++;
                }
                break;
            case 4:
                nl5 nl5Var = (nl5) obj6;
                q28.f(nl5Var.m1.a).k(78, 6, ((TLRPC.TL_error) obj5).text);
                nl5Var.dismiss();
                break;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                break;
            case 6:
                nm5 nm5Var = (nm5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = nm5Var.J.h;
                wg2 wg2Var2 = nm5Var.x;
                boolean z = wg2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = wg2Var2.a;
                hashMap.put(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, bitmap);
                break;
            case 7:
                nm5 nm5Var2 = (nm5) obj5;
                ((on5) obj6).getClass();
                nm5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new lm5(nm5Var2, b2)).setDuration(150L).start();
                break;
            case 8:
                ((np5) obj6).o0((TLRPC.TL_error) obj5);
                break;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                np5 np5Var = ((jp5) obj6).a.h;
                if (tLObject != null) {
                    np5Var.q0((TLRPC.TL_messages_stickerSet) tLObject);
                    break;
                } else {
                    np5Var.q0(null);
                    break;
                }
            case 10:
                jp5 jp5Var = (jp5) obj6;
                String str = (String) obj5;
                kp5 kp5Var = jp5Var.a;
                kp5Var.e = str;
                z6d z6dVar = new z6d();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                z6dVar.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str;
                kp5Var.c = kp5Var.h.getConnectionsManager().sendRequest(z6dVar, new k34(jp5Var, str, (byte) 11), 66);
                break;
            case 11:
                mp5 mp5Var = (mp5) obj6;
                String str2 = (String) obj5;
                mp5Var.h = str2;
                np5 np5Var2 = mp5Var.r;
                if (np5Var2.R) {
                    h9d h9dVar = new h9d();
                    h9dVar.q = str2;
                    j9dVar = h9dVar;
                } else {
                    j9d j9dVar2 = new j9d();
                    j9dVar2.q = str2;
                    j9dVar = j9dVar2;
                }
                mp5Var.n = np5Var2.getConnectionsManager().sendRequest(j9dVar, new oi5(mp5Var, str2, str2, true ? 1 : 0), 66);
                break;
            case 12:
                os5 os5Var = (os5) ((yo0) obj6).c;
                ArrayList arrayList3 = os5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                os5Var.n = false;
                za zaVar = os5Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 13:
                us5 us5Var = (us5) obj6;
                v2h.q(us5Var.k);
                us5Var.i.remove((String) obj5);
                if (us5Var.m != null) {
                    us5Var.e(-9223372036854775807L);
                    break;
                }
                break;
            case 14:
                jc5 jc5Var = ((vt5) obj6).c;
                Uri uri = ((vs5) obj5).y;
                xg3 xg3Var = (xg3) ((ws5) jc5Var.b).b.d.get(uri);
                if (xg3Var != null) {
                    xg3Var.e(uri, true);
                    break;
                }
                break;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((jy5) obj6).a());
                    break;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                an.h3(new xe5(((lz5) obj6).h(), (Runnable) obj5, (byte) 17));
                break;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                gk4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 18:
                lz5 lz5Var = (lz5) obj6;
                lz5Var.B.add((cz5) obj5);
                an.h3(new bk4(lz5Var, obj4, i2, b2));
                break;
            case 19:
                yy5 yy5Var = (yy5) obj6;
                zy5 zy5Var = yy5Var.a;
                lz5 lz5Var2 = yy5Var.e;
                gz5 gz5Var = new gz5(lz5Var2, zy5Var, (String) obj5);
                zy5Var.t = gz5Var;
                lz5Var2.n.add(gz5Var);
                lz5Var2.R(false);
                break;
            case 20:
                az5 az5Var = (az5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                lz5 lz5Var3 = az5Var.e;
                ry5 ry5Var = lz5Var3.e;
                zy5 zy5Var2 = az5Var.c;
                if (bitmapDrawable instanceof qi9) {
                    qi9 qi9Var = (qi9) bitmapDrawable;
                    Object obj7 = (Drawable) ry5Var.j(zy5Var2.d);
                    if (obj7 == null) {
                        ry5Var.p(zy5Var2.d, qi9Var);
                        obj3 = qi9Var;
                    } else {
                        qi9Var.y(false);
                        obj3 = obj7;
                    }
                    lz5Var3.D(zy5Var2.d);
                    obj = zy5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof fo) {
                    fo foVar = (fo) bitmapDrawable;
                    if (foVar.r0) {
                        String str3 = zy5Var2.d;
                        ThreadLocal threadLocal = lz5.I;
                        Object u = lz5Var3.u(str3);
                        if (u == null) {
                            ry5Var.p(zy5Var2.d, foVar);
                            obj2 = foVar;
                        } else {
                            foVar.u();
                            obj2 = u;
                        }
                        lz5Var3.D(zy5Var2.d);
                        obj = zy5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (g09.B(bitmapDrawable)) {
                    BitmapDrawable v = lz5Var3.v(zy5Var2.d);
                    if (v == null) {
                        if (zy5Var2.d.endsWith("_f")) {
                            lz5Var3.d.p(zy5Var2.d, bitmapDrawable);
                        } else {
                            if (!zy5Var2.d.endsWith("_isc") && !zy5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= an.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= an.p * 80.0f) {
                                lz5Var3.b.p(zy5Var2.d, bitmapDrawable);
                            } else if (!zy5Var2.d.endsWith("_nocache")) {
                                lz5Var3.c.p(zy5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        an.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        lz5Var3.D(zy5Var2.d);
                        obj4 = zy5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                lz5Var3.s.c(new in4((Object) az5Var, obj4, obj, (byte) 27), zy5Var2.a ? 1L : 0L);
                break;
            case 21:
                ((kz5) obj6).d.v.remove((String) obj5);
                break;
            case 22:
                c06 c06Var = (c06) obj6;
                Uri uri2 = (Uri) obj5;
                c06Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) c06Var.a.getParentActivity();
                    if (launchActivity != null) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        xn8 xn8Var = new xn8(bundle);
                        xn8Var.e = false;
                        xn8Var.f = false;
                        xn8Var.c = c06Var;
                        launchActivity.u0(xn8Var);
                        break;
                    }
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    c06Var.r(false, lz5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
                break;
            case 23:
                q56 q56Var2 = (q56) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        q56Var2.l1.put(Long.valueOf(q56Var2.k1.admin_id), (TLRPC.User) vector.objects.get(0));
                        q56Var2.M1.f();
                        break;
                    }
                }
                break;
            case 24:
                k56 k56Var = (k56) obj6;
                if (((TLRPC.TL_error) obj5) == null && (ji1Var = (q56Var = k56Var.a.c).c2) != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = q56Var.k1;
                    ti1 ti1Var = ji1Var.a;
                    ArrayList arrayList4 = ti1Var.t0;
                    int size = arrayList4.size();
                    int i5 = ti1Var.I.h;
                    TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                    TLRPC.TL_channelAdminLogEventActionExportedInviteDelete tL_channelAdminLogEventActionExportedInviteDelete = new TLRPC.TL_channelAdminLogEventActionExportedInviteDelete();
                    tL_channelAdminLogEventActionExportedInviteDelete.invite = tL_chatInviteExported;
                    tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteDelete;
                    tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                    tL_channelAdminLogEvent.user_id = aee.h(ti1Var.getAccountInstance().a).n;
                    i = ((e) ti1Var).currentAccount;
                    if (new hh7(i, tL_channelAdminLogEvent, ti1Var.s0, ti1Var.r0, ti1Var.f, ti1Var.X, true).U != wd2.y) {
                        ti1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            ti1Var.H0.N = true;
                            qi1 qi1Var = ti1Var.I;
                            qi1Var.p(qi1Var.h, size2);
                            ti1Var.g1();
                        }
                        ti1Var.D0.remove(tL_chatInviteExported.link);
                        break;
                    }
                }
                break;
            case 25:
                n7 n7Var = (n7) obj5;
                ((a66) obj6).s0(true);
                n7Var.requestFocus();
                an.h3(new r56(n7Var, true ? 1 : 0));
                break;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                break;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((TLRPC.ChatFull) obj6).guard_bot_id);
                ((pd2) obj5).presentFragment(new ProfileActivity(bundle2, null));
                break;
            case 28:
                an.i3(new a31((ba6) obj6, (q81) obj5, b3), 150L);
                break;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                break;
        }
    }
}
