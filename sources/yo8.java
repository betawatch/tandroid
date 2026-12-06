// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yo8(qla qlaVar, qm6 qm6Var, int i, byte b) {
        this.a = b;
        this.b = qlaVar;
        this.c = qm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x040f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        et4 et4Var;
        et4 et4Var2;
        n71 n71Var;
        Object obj = null;
        int i = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                fp8 fp8Var = (fp8) this.b;
                ul.g((String) this.c);
                fp8Var.b(true);
                return;
            case 1:
                fp8 fp8Var2 = (fp8) this.b;
                ul.g(k97.h0(((TLRPC.PollAnswer) this.c).text, false));
                fp8Var2.b(true);
                return;
            case 2:
                fp8 fp8Var3 = (fp8) this.b;
                byte[] bArr = (byte[]) this.c;
                vea B = vea.B(fp8Var3.I.K1);
                k97 k97Var = fp8Var3.I;
                if (k97Var != null && (k97.n1(k97Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = k97.B0(k97Var.k);
                    int f1 = k97Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    ar3 ar3Var = Utilities.d;
                    Objects.requireNonNull(ar3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new kg2(ar3Var, objArr == true ? 1 : 0), new hp8(B, (byte) 22));
                }
                fp8Var3.b(true);
                return;
            case 3:
                kt4 kt4Var = (kt4) this.b;
                ad2 ad2Var = (ad2) this.c;
                kt4Var.getClass();
                ad2Var.run();
                ((HashMap) kt4Var.b).remove(ad2Var);
                return;
            case 4:
                iq8 iq8Var = (iq8) this.b;
                TLObject tLObject = (TLObject) this.c;
                iq8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    iq8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        iq8Var.a(false);
                        return;
                    } else {
                        iq8Var.d();
                        iq8Var.c.h3.O(true);
                        return;
                    }
                }
                return;
            case 5:
                ((mkc) this.b).a((Bitmap) this.c);
                return;
            case 6:
                ((jt8) this.b).k((ufb) this.c);
                return;
            case 7:
                uo3 uo3Var = (uo3) this.b;
                ufb ufbVar = (ufb) this.c;
                jt8 jt8Var = (jt8) uo3Var.d;
                Bitmap bitmap = jt8Var.a;
                if (bitmap != null) {
                    bitmap.recycle();
                    if (ufbVar.M0 == jt8Var.a) {
                        ufbVar.M0 = null;
                    }
                    jt8Var.a = null;
                    jt8Var.invalidate();
                    return;
                }
                return;
            case 8:
                tt8 tt8Var = (tt8) this.b;
                rt8 rt8Var = (rt8) this.c;
                synchronized (tt8Var.a) {
                    if (tt8Var.f) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) tt8Var.d.get(rt8Var);
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            if (((st8) obj2).a != null) {
                                pt8 pt8Var = (pt8) tt8Var.c.get(rt8Var);
                                if (pt8Var != null) {
                                    et4Var2 = pt8Var.a;
                                } else {
                                    byte b = 18;
                                    if (tt8Var.a()) {
                                        try {
                                            v66 c = tt8Var.h.a.c(rt8Var.a, rt8Var.b);
                                            c.b();
                                            et4Var = new et4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                if4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            et4Var = new et4(obj, e, b);
                                        }
                                        synchronized (tt8Var.a) {
                                            if (tt8Var.f) {
                                                return;
                                            }
                                            if (pt8Var == null && ((Throwable) et4Var.c) == null) {
                                                tt8Var.c(rt8Var, et4Var);
                                            }
                                            ArrayList arrayList2 = (ArrayList) tt8Var.d.remove(rt8Var);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                while (i < size2) {
                                                    Object obj3 = arrayList2.get(i);
                                                    i++;
                                                    st8 st8Var = (st8) obj3;
                                                    try {
                                                        qt8 qt8Var = st8Var.a;
                                                        st8Var.a = null;
                                                        if (qt8Var != null) {
                                                            qt8Var.a(et4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            if4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    et4Var2 = new et4(obj, tt8Var.n, b);
                                }
                                et4Var = et4Var2;
                                synchronized (tt8Var.a) {
                                }
                            }
                        }
                    }
                    tt8Var.d.remove(rt8Var);
                    return;
                }
            case 9:
                ((PrivacyControlActivity) this.b).I0((TLObject) this.c);
                return;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.B0();
                    return;
                }
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.B0();
                return;
            case 12:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                osb osbVar = (osb) this.c;
                boolean z = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z;
                osbVar.setChecked(z);
                return;
            case 13:
                ((su8) this.b).getMessagesController().u5(null, ((Long) this.c).longValue());
                return;
            case 14:
                wv8 wv8Var = (wv8) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = wv8Var.a;
                int i3 = wv8Var.s;
                int size3 = arrayList3.size();
                wv8Var.s = size3;
                if (i3 != size3 && wv8Var.Q != null) {
                    wv8Var.g();
                }
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    tv8 tv8Var = (tv8) arrayList4.get(i4);
                    if (tv8Var.o && !tv8Var.p) {
                        arrayList3.add(tv8Var);
                    } else if (wv8.i(tv8Var.a, arrayList3) == null) {
                        wv8 wv8Var2 = tv8Var.y;
                        float f = wv8Var2.L;
                        RectF rectF = tv8Var.c;
                        RectF rectF2 = tv8Var.f;
                        lf6 lf6Var = tv8Var.r;
                        if (lf6Var != null) {
                            lf6Var.a();
                            tv8Var.t = false;
                            tv8Var.s = false;
                        }
                        tv8Var.o = true;
                        Object[] objArr2 = rectF.left - 1.0f <= f;
                        Object[] objArr3 = rectF.right + 1.0f >= ((float) wv8Var2.getMeasuredWidth()) - f;
                        if (objArr2 != false && objArr3 != false) {
                            objArr3 = false;
                            objArr2 = false;
                        }
                        tv8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (objArr2 == true) {
                            rectF2.right = rectF2.left;
                        } else if (objArr3 == true) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = tv8Var.a;
                            if ((b2 == 3 || b2 == 2) && wv8Var2.F == 1) {
                                rectF2.left = rectF2.right;
                            } else {
                                float centerX = rectF2.centerX();
                                rectF2.right = centerX;
                                rectF2.left = centerX;
                            }
                        }
                        tv8Var.e.e(true, 0.0f);
                        arrayList3.add(tv8Var);
                    }
                }
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                wv8Var.invalidate();
                return;
            case 15:
                wv8 wv8Var3 = (wv8) this.b;
                tv8 tv8Var2 = (tv8) this.c;
                vv8 vv8Var = wv8Var3.y;
                byte b3 = tv8Var2.a;
                RectF rectF3 = tv8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((xv8) vv8Var).b;
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.E2(f2, f3, b3);
                return;
            case 16:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.s7;
                long j = profileActivity2.B2;
                if (j == 0) {
                    profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                    if (ul.Q1()) {
                        profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.f1));
                    } else {
                        profileActivity2.getNotificationCenter().k(4, new Object[0]);
                    }
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.getUserConfig().e())));
                    profileActivity2.J1 = (byte) 0;
                    profileActivity2.finishFragment();
                    return;
                }
                TLRPC.User X1 = profileActivity2.getMessagesController().X1(Long.valueOf(j));
                profileActivity2.getMessagesController().d0(profileActivity2.f1, X1);
                if (profileActivity2.F2 != null && X1 != null && h41.a(profileActivity2)) {
                    h41.D(profileActivity2, X1, profileActivity2.F2.title).j();
                }
                if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                    profileActivity2.j4(true, false);
                    return;
                }
                return;
            case 17:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF6 = ProfileActivity.s7;
                ul.g("https://" + profileActivity3.getMessagesController().P2 + "/" + se2.K(chat, false));
                return;
            case 18:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.s7;
                profileActivity4.getClass();
                ((ksb) view).setChecked(profileActivity4.t2.f());
                return;
            case 19:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.s7;
                z31.e();
                q11.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 20:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                y92 y92Var = (y92) this.c;
                RectF rectF9 = ProfileActivity.s7;
                u92 u92Var = y92Var.e;
                xl3 xl3Var = profileActivity6.l5;
                View D = (xl3Var == null || xl3Var.getFragmentView() == null) ? profileActivity6.m5.D() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.D6;
                profileActivity6.C6 = wqc.c(u92Var, D, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.c2();
                return;
            case 21:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF11 = ProfileActivity.s7;
                profileActivity7.F2 = profileActivity7.getMessagesStorage().P(profileActivity7.f1);
                countDownLatch.countDown();
                return;
            case 22:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                RectF rectF12 = ProfileActivity.s7;
                if (!zArr2[0] && (n71Var = profileActivity8.D5) != null) {
                    n71Var.run();
                }
                profileActivity8.D5 = null;
                return;
            case 23:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                Object[] objArr4 = (Object[]) this.c;
                RectF rectF13 = ProfileActivity.s7;
                profileActivity9.getNotificationCenter().n(profileActivity9, 4);
                profileActivity9.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr4[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity9.presentFragment(new gw1(bundle), true);
                return;
            case 24:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.s7;
                profileActivity10.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                return;
            case 25:
                bx8 bx8Var = (bx8) this.b;
                qm6 qm6Var = (qm6) this.c;
                ProfileActivity profileActivity11 = bx8Var.Q2.c;
                h41.x(profileActivity11.getParentActivity(), profileActivity11.s5, qm6Var.m(), qm6Var.m() == 1 ? ((TLRPC.Dialog) qm6Var.n(0)).id : 0L, svb.w0(svb.uj, bx8Var.H0), svb.w0(svb.wj, bx8Var.H0)).j();
                return;
            case 26:
                vx8 vx8Var = (vx8) this.b;
                qm6 qm6Var2 = (qm6) this.c;
                ProfileActivity profileActivity12 = vx8Var.Q2;
                h41.x(profileActivity12.getParentActivity(), profileActivity12.s5, qm6Var2.m(), qm6Var2.m() == 1 ? ((TLRPC.Dialog) qm6Var2.n(0)).id : 0L, svb.w0(svb.uj, vx8Var.H0), svb.w0(svb.wj, vx8Var.H0)).j();
                return;
            case 27:
                ((vy8) this.b).f.presentFragment(ProfileActivity.a3(((Long) this.c).longValue()));
                return;
            case 28:
                e eVar = (e) this.b;
                nvb nvbVar = (nvb) this.c;
                pf1 pf1Var = new pf1(null);
                pf1Var.d = nvbVar;
                eVar.presentFragment(pf1Var);
                return;
            default:
                gz8 gz8Var = (gz8) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                gz8Var.d.addAll(arrayList5);
                int i5 = gz8Var.f;
                qh7.s1(i5).k2 = arrayList5;
                qh7.s1(i5).l2 = gz8Var.F;
                if (gz8Var.x) {
                    return;
                }
                gz8Var.f();
                return;
        }
    }

    public /* synthetic */ yo8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
