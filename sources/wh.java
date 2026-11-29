// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh implements js7, jp5, l01, fh7, hk, j99, so3, z96, pe6, fe, f99, tu2, qfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wh(or1 or1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = or1Var;
        this.b = i;
    }

    @Override // fh7
    public final void A(boolean z) {
        zv1 zv1Var = ((or1) this.c).b;
        int i = this.b;
        if (i == 15 && de2.T(zv1Var.e)) {
            TLRPC.Chat chat = zv1Var.e;
            if (!chat.megagroup || de2.t0(chat)) {
                zv1Var.getMessagesController().V(2, zv1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            zv1Var.Ia(zv1Var.s4, z);
            return;
        }
        op7 notificationCenter = zv1Var.getNotificationCenter();
        int i2 = op7.s;
        notificationCenter.n(zv1Var, i2);
        zv1Var.getNotificationCenter().k(i2, new Object[0]);
        zv1Var.finishFragment();
        zv1Var.getNotificationCenter().k(op7.J2, Long.valueOf(zv1Var.l6), zv1Var.f, zv1Var.e, Boolean.valueOf(z));
    }

    @Override // so3
    public final void a(float[] fArr, long j, int i) {
        switch (this.a) {
            case 7:
                jp3 jp3Var = (jp3) this.c;
                int i2 = this.b;
                if (!jp3Var.h && i2 == jp3Var.p) {
                    if (fArr != null && DictationAsr.E()) {
                        jp3Var.c.d(DictationLid.d, fArr, i);
                    }
                    to3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    if (l != null) {
                        byte b = 0;
                        if (l.c) {
                            String str = l.a;
                            wn3 wn3Var = jp3Var.l;
                            un3 M = DictationAsr.M(str, wn3Var, false, false);
                            r10 = M != null ? new wn3(M, str, (ArrayList) wn3Var.d, b) : null;
                            if (r10 != null) {
                                DictationLid.j(l.a);
                                jp3Var.k(l.a);
                            }
                        } else {
                            r10 = DictationAsr.Y(DictationLid.d, fArr, jp3Var.l, false);
                            if (r10 != null) {
                                jp3Var.k(r10.t());
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder("tinyasr stop: tinylid ");
                    sb.append(i);
                    sb.append(" ms speech in ");
                    sb.append(j);
                    sb.append(" ms: ");
                    sb.append(l);
                    sb.append(" → ");
                    sb.append(r10 != null ? r10 : "-");
                    Log.d("Dictation", sb.toString());
                    if (r10 != null) {
                        un3 un3Var = (un3) r10.b;
                        wn3 wn3Var2 = jp3Var.l;
                        if (un3Var != ((un3) wn3Var2.b) || !((String) r10.c).equals((String) wn3Var2.c)) {
                            jp3Var.i(r10);
                            break;
                        }
                    }
                    jp3Var.e();
                    break;
                }
                break;
            default:
                ra6 ra6Var = (ra6) this.c;
                ra6Var.x.b.add(new c80(ra6Var, this.b, fArr, i, j));
                break;
        }
    }

    @Override // tu2
    public final void accept(Object obj) {
        r46 r46Var;
        r46 r46Var2;
        uy6 uy6Var = (uy6) this.c;
        int i = this.b;
        try {
            try {
                r46Var2 = (r46) ((v96) obj).get();
                kze.l(r46Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                rid.g("MediaSessionStub", "Library operation failed", e);
                String str = r46.d;
                mca mcaVar = new mca("no error message provided", -1, Bundle.EMPTY);
                r46Var = new r46(mcaVar.a, SystemClock.elapsedRealtime(), mcaVar);
                r46Var2 = r46Var;
                ty6 ty6Var = uy6Var.e;
                ty6Var.getClass();
                ty6Var.d(i, r46Var2);
            } catch (CancellationException e2) {
                rid.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = r46.d;
                mca mcaVar2 = new mca("no error message provided", 1, Bundle.EMPTY);
                r46Var = new r46(mcaVar2.a, SystemClock.elapsedRealtime(), mcaVar2);
                r46Var2 = r46Var;
                ty6 ty6Var2 = uy6Var.e;
                ty6Var2.getClass();
                ty6Var2.d(i, r46Var2);
            } catch (ExecutionException e3) {
                e = e3;
                rid.g("MediaSessionStub", "Library operation failed", e);
                String str3 = r46.d;
                mca mcaVar3 = new mca("no error message provided", -1, Bundle.EMPTY);
                r46Var = new r46(mcaVar3.a, SystemClock.elapsedRealtime(), mcaVar3);
                r46Var2 = r46Var;
                ty6 ty6Var22 = uy6Var.e;
                ty6Var22.getClass();
                ty6Var22.d(i, r46Var2);
            }
            ty6 ty6Var222 = uy6Var.e;
            ty6Var222.getClass();
            ty6Var222.d(i, r46Var2);
        } catch (RemoteException e4) {
            rid.g("MediaSessionStub", "Failed to send result to browser " + uy6Var, e4);
        }
    }

    @Override // pe6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.C1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            s67 s67Var = (s67) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            jaa.B(this.b).q0(haa.d(messageMedia2, s67.B0(s67Var.k), s67Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // js7
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return nd6.D0().u0().format(calendar.getTimeInMillis());
        }
        nd6 D0 = nd6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = nd6.k(D0.O0(2131742365, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // l01
    public final void cancel() {
        ConnectionsManager.getInstance(((i11) this.c).a).cancelRequest(this.b, true);
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        qo7 qo7Var = (qo7) this.c;
        Object obj = ebcVar.H;
        if (!(obj instanceof s67) || !(view instanceof ya4)) {
            return Boolean.FALSE;
        }
        ya4 ya4Var = (ya4) view;
        s67 s67Var = (s67) obj;
        ArrayList arrayList = (ArrayList) ebcVar.I;
        HashMap hashMap = qo7Var.V;
        int i = this.b;
        po7 po7Var = (po7) hashMap.get(qo7.z0(i, s67Var));
        if (po7Var == null) {
            po7Var = qo7Var.U;
        }
        if (!po7Var.b() && qo7Var.fragmentView != null) {
            byte b = 1;
            byte b2 = 0;
            int i2 = i != 1 ? 1 : 0;
            if (arrayList == null || arrayList.isEmpty()) {
                arrayList = new ArrayList(Collections.singletonList(s67Var));
            }
            bw5 I = bw5.I(qo7Var, ya4Var);
            if (i2 != 0) {
                I.b(R.drawable.msg_rate_up, nd6.M0(2131747959, null), new eo7(qo7Var, i, s67Var, b2), false);
                a8 z = I.z();
                if (z != null && z.getImageView() != null) {
                    z.getImageView().setScaleX(1.25f);
                    z.getImageView().setScaleY(1.25f);
                }
                I.b(R.drawable.msg_rate_down, nd6.M0(2131747954, null), new eo7(qo7Var, i, s67Var, b), false);
                a8 z2 = I.z();
                if (z2 != null && z2.getImageView() != null) {
                    z2.getImageView().setScaleX(1.25f);
                    z2.getImageView().setScaleY(1.25f);
                }
                I.j();
            }
            I.b(R.drawable.msg_link2, nd6.M0(2131751695, null), new eo7(i, s67Var, qo7Var), false);
            I.b(R.drawable.msg_forward, nd6.M0(2131750515, null), new v56(qo7Var, i, s67Var, arrayList), false);
            int L = hm.L(16.0f) + mk9.y(8.0f, i2, hm.L(48.0f) * ((i2 != 0 ? 2 : 0) + 2));
            int[] iArr = new int[2];
            qo7Var.fragmentView.getLocationInWindow(iArr);
            int p0 = qo7Var.p0() + iArr[1];
            int L2 = hm.L(72.0f) + ((qo7Var.fragmentView.getRootView().getHeight() - iArr[1]) - qo7Var.fragmentView.getHeight()) + qo7Var.G;
            int height = (qo7Var.fragmentView.getRootView().getHeight() - p0) - L2;
            float w = ow6.w((height - L) - hm.L(32.0f), ya4Var.getHeight(), (r3 - hm.L(32.0f)) / ya4Var.getWidth(), 0.3f);
            float L3 = hm.L(20.0f) / w;
            I.X(new lo7(qo7Var.getThemedColor(brb.d6), L3));
            I.l = (int) L3;
            I.k = 0;
            I.u = true;
            I.v = true;
            I.L = true;
            I.U = w;
            I.T = true;
            I.P = p0;
            I.Q = L2;
            I.c0 = true;
            I.V = true;
            I.a0();
        }
        return Boolean.TRUE;
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).l0(view, i2, i);
                break;
            default:
                uk7 uk7Var = (uk7) obj;
                rk7 rk7Var = uk7Var.T1;
                HashSet hashSet = uk7Var.Y1;
                if (view instanceof w5a) {
                    TLRPC.User user = ((w5a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        uk7Var.d2.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        rk7Var.b(true, hashSet, new mk7(uk7Var, (byte) 2), null);
                        uk7Var.c1(true, false);
                        if (!TextUtils.isEmpty(uk7Var.e2)) {
                            uk7Var.e2 = null;
                            rk7Var.setText("");
                            hm.r(uk7Var.o2);
                            uk7Var.b1(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = nd6.G(uk7Var.k2, "BotMultiContactsSelectorLimit", new Object[0]);
                        dy0 dy0Var = uk7Var.c;
                        new d41(dy0Var, uk7Var.J0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            dy0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // z96
    public final void invoke(Object obj) {
        mi8 mi8Var = (mi8) obj;
        mi8Var.r(this.b, (dv6) this.c);
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // f99
    public final int run() {
        v66 v66Var = ((oa6) this.c).c;
        int L = hm.L(60.0f);
        int i = this.b;
        v66Var.g1(i, L);
        return i;
    }

    @Override // j99
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    ye7.t1(i2).I3("spambot", (e) b10.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 13:
                rj6 rj6Var = ((qj6) obj).h0;
                if (aec.t0 != i2) {
                    ((LaunchActivity) rj6Var.getParentActivity()).N0(i2);
                }
                rj6Var.finishFragment();
                break;
            case 17:
                j38 j38Var = ((u28) obj).a;
                j38Var.C1(j38Var.Z[i2]);
                break;
            case 18:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.e7;
                TLRPC.UserFull Z1 = profileActivity.getMessagesController().Z1(profileActivity.e1);
                if (Z1 != null) {
                    Z1.flags2 &= -4194305;
                    Z1.note = null;
                    profileActivity.getMessagesStorage().l2(Z1, true);
                }
                TLRPC.TL_updateContactNote tL_updateContactNote = new TLRPC.TL_updateContactNote();
                tL_updateContactNote.id = profileActivity.getMessagesController().p1(profileActivity.e1);
                tL_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tL_updateContactNote, null);
                profileActivity.i4();
                profileActivity.d.s(i2);
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        y20 y20Var = (y20) this.c;
        if (this.b == y20Var.b) {
            i30 i30Var = y20Var.e;
            Bitmap n = imageReceiver.n();
            int L = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : hm.L(64.0f);
            z20 z20Var = i30Var.C1;
            ValueAnimator valueAnimator = i30Var.M2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                i30Var.M2 = null;
            }
            if (z20Var.getCustomPaddingRight() != L) {
                ValueAnimator ofInt = ValueAnimator.ofInt(z20Var.getCustomPaddingRight(), L);
                i30Var.M2 = ofInt;
                if (L == 0) {
                    ofInt.setStartDelay(200L);
                    i30Var.M2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                i30Var.M2.setInterpolator(new DecelerateInterpolator());
                i30Var.M2.addUpdateListener(new g0(i30Var, (byte) 10));
                i30Var.M2.start();
            }
            if (i30Var.b2.getTag() != null) {
                i30Var.c2.setImageBitmap(n);
            }
        }
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                hm.d3(new bu(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                hm.d3(new bu(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    public /* synthetic */ wh(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ wh(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }

    private final void e(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
