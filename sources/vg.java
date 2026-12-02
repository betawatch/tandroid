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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg implements lu7, nq5, xz0, mi7, gj, jb9, ro3, fb6, wf6, ed, fb9, ru2, uhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vg(cr1 cr1Var, int i, boolean z) {
        this.a = (byte) 3;
        this.c = cr1Var;
        this.b = i;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ro3
    public final void a(float[] fArr, long j, int i) {
        switch (this.a) {
            case 7:
                ip3 ip3Var = (ip3) this.c;
                int i2 = this.b;
                if (!ip3Var.h && i2 == ip3Var.p) {
                    if (fArr != null && DictationAsr.E()) {
                        ip3Var.c.d(DictationLid.d, fArr, i);
                    }
                    so3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
                    if (l != null) {
                        byte b = 0;
                        if (l.c) {
                            String str = l.a;
                            un3 un3Var = ip3Var.l;
                            sn3 M = DictationAsr.M(str, un3Var, false, false);
                            r10 = M != null ? new un3(M, str, (ArrayList) un3Var.d, b) : null;
                            if (r10 != null) {
                                DictationLid.j(l.a);
                                ip3Var.k(l.a);
                            }
                        } else {
                            r10 = DictationAsr.Z(DictationLid.d, fArr, ip3Var.l, false);
                            if (r10 != null) {
                                ip3Var.k(r10.u());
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
                        sn3 sn3Var = (sn3) r10.b;
                        un3 un3Var2 = ip3Var.l;
                        if (sn3Var != ((sn3) un3Var2.b) || !((String) r10.c).equals((String) un3Var2.c)) {
                            ip3Var.i(r10);
                            break;
                        }
                    }
                    ip3Var.e();
                    break;
                }
                break;
            default:
                xb6 xb6Var = (xb6) this.c;
                xb6Var.x.b.add(new m70(xb6Var, this.b, fArr, i, j));
                break;
        }
    }

    @Override // ru2
    public final void accept(Object obj) {
        w56 w56Var;
        w56 w56Var2;
        a07 a07Var = (a07) this.c;
        int i = this.b;
        try {
            try {
                w56Var2 = (w56) ((bb6) obj).get();
                y1f.l(w56Var2, "LibraryResult must not be null");
            } catch (InterruptedException e) {
                e = e;
                bld.g("MediaSessionStub", "Library operation failed", e);
                String str = w56.d;
                rea reaVar = new rea("no error message provided", -1, Bundle.EMPTY);
                w56Var = new w56(reaVar.a, SystemClock.elapsedRealtime(), reaVar);
                w56Var2 = w56Var;
                zz6 zz6Var = a07Var.e;
                zz6Var.getClass();
                zz6Var.d(i, w56Var2);
            } catch (CancellationException e2) {
                bld.g("MediaSessionStub", "Library operation cancelled", e2);
                String str2 = w56.d;
                rea reaVar2 = new rea("no error message provided", 1, Bundle.EMPTY);
                w56Var = new w56(reaVar2.a, SystemClock.elapsedRealtime(), reaVar2);
                w56Var2 = w56Var;
                zz6 zz6Var2 = a07Var.e;
                zz6Var2.getClass();
                zz6Var2.d(i, w56Var2);
            } catch (ExecutionException e3) {
                e = e3;
                bld.g("MediaSessionStub", "Library operation failed", e);
                String str3 = w56.d;
                rea reaVar3 = new rea("no error message provided", -1, Bundle.EMPTY);
                w56Var = new w56(reaVar3.a, SystemClock.elapsedRealtime(), reaVar3);
                w56Var2 = w56Var;
                zz6 zz6Var22 = a07Var.e;
                zz6Var22.getClass();
                zz6Var22.d(i, w56Var2);
            }
            zz6 zz6Var222 = a07Var.e;
            zz6Var222.getClass();
            zz6Var222.d(i, w56Var2);
        } catch (RemoteException e4) {
            bld.g("MediaSessionStub", "Failed to send result to browser " + a07Var, e4);
        }
    }

    @Override // wf6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        HashMap hashMap = (HashMap) this.c;
        String str = LaunchActivity.C1;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            z77 z77Var = (z77) ((Map.Entry) it.next()).getValue();
            TLRPC.MessageMedia messageMedia2 = messageMedia;
            oca.B(this.b).q0(mca.d(messageMedia2, z77.B0(z77Var.k), z77Var, null, null, null, true, 0));
            messageMedia = messageMedia2;
        }
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        i20 i20Var = (i20) this.c;
        if (this.b == i20Var.b) {
            s20 s20Var = i20Var.e;
            Bitmap n = imageReceiver.n();
            int M = ((n == null || !imageReceiver.C()) && !imageReceiver.B()) ? 0 : gl.M(64.0f);
            j20 j20Var = s20Var.y1;
            ValueAnimator valueAnimator = s20Var.I2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                s20Var.I2 = null;
            }
            if (j20Var.getCustomPaddingRight() != M) {
                ValueAnimator ofInt = ValueAnimator.ofInt(j20Var.getCustomPaddingRight(), M);
                s20Var.I2 = ofInt;
                if (M == 0) {
                    ofInt.setStartDelay(200L);
                    s20Var.I2.setDuration(100L);
                } else {
                    ofInt.setDuration(200L);
                }
                s20Var.I2.setInterpolator(new DecelerateInterpolator());
                s20Var.I2.addUpdateListener(new g0(s20Var, (byte) 10));
                s20Var.I2.start();
            }
            if (s20Var.X1.getTag() != null) {
                s20Var.Y1.setImageBitmap(n);
            }
        }
    }

    @Override // lu7
    public final String c(int i) {
        Calendar calendar = (Calendar) this.c;
        int i2 = this.b;
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, 0);
        calendar.add(2, i - 120);
        if (calendar.get(1) != i2) {
            return ue6.D0().u0().format(calendar.getTimeInMillis());
        }
        ue6 D0 = ue6.D0();
        if (D0.r == null) {
            synchronized (D0) {
                if (D0.r == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    D0.r = ue6.k(D0.O0(2131742311, "formatterMonthOnly", null), "MMMM", locale);
                }
            }
        }
        return D0.r.format(calendar.getTimeInMillis());
    }

    @Override // xz0
    public final void cancel() {
        ConnectionsManager.getInstance(((u01) this.c).a).cancelRequest(this.b, true);
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        return ((hq7) this.c).M0(this.b, hdcVar, view);
    }

    @Override // jb9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                ((ContactsActivity) obj).l0(view, i2, i);
                break;
            default:
                bm7 bm7Var = (bm7) obj;
                yl7 yl7Var = bm7Var.P1;
                HashSet hashSet = bm7Var.U1;
                if (view instanceof a8a) {
                    TLRPC.User user = ((a8a) view).getUser();
                    long j = user.id;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                        bm7Var.Z1.put(Long.valueOf(j), user);
                    }
                    if (hashSet.size() != i2 + 1) {
                        yl7Var.b(true, hashSet, new ul7(bm7Var, (byte) 2), null);
                        bm7Var.W0(true, false);
                        if (!TextUtils.isEmpty(bm7Var.a2)) {
                            bm7Var.a2 = null;
                            yl7Var.setText("");
                            gl.r(bm7Var.k2);
                            bm7Var.V0(true, true);
                            break;
                        }
                    } else {
                        hashSet.remove(Long.valueOf(j));
                        String G = ue6.G(bm7Var.g2, "BotMultiContactsSelectorLimit", new Object[0]);
                        px0 px0Var = bm7Var.c;
                        new p31(px0Var, bm7Var.H0).Q(R.raw.chats_infotip, 36, G).k(true);
                        try {
                            px0Var.performHapticFeedback(3, 2);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
        }
    }

    @Override // mi7
    public final void i(boolean z) {
        ov1 ov1Var = ((cr1) this.c).b;
        int i = this.b;
        if (i == 15 && ae2.T(ov1Var.e)) {
            TLRPC.Chat chat = ov1Var.e;
            if (!chat.megagroup || ae2.t0(chat)) {
                ov1Var.getMessagesController().V(2, ov1Var.l6, z);
                return;
            }
        }
        if (i == 15) {
            ov1Var.Ha(ov1Var.s4, z);
            return;
        }
        or7 notificationCenter = ov1Var.getNotificationCenter();
        int i2 = or7.s;
        notificationCenter.n(ov1Var, i2);
        ov1Var.getNotificationCenter().k(i2, new Object[0]);
        ov1Var.finishFragment();
        ov1Var.getNotificationCenter().k(or7.J2, Long.valueOf(ov1Var.l6), ov1Var.f, ov1Var.e, Boolean.valueOf(z));
    }

    @Override // fb6
    public final void invoke(Object obj) {
        rk8 rk8Var = (rk8) obj;
        rk8Var.r(this.b, (iw6) this.c);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 10:
                String str = LaunchActivity.C1;
                ArrayList arrayList = ((LaunchActivity) obj).e0;
                if (!arrayList.isEmpty()) {
                    fg7.s1(i2).H3("spambot", (e) m00.g(1, arrayList), 1, null);
                    break;
                }
                break;
            case 13:
                xk6 xk6Var = ((wk6) obj).h0;
                if (dgc.t0 != i2) {
                    ((LaunchActivity) xk6Var.getParentActivity()).N0(i2);
                }
                xk6Var.finishFragment();
                break;
            case 17:
                l58 l58Var = ((v48) obj).a;
                l58Var.C1(l58Var.Z[i2]);
                break;
            case 18:
                ((PrivacyControlActivity) obj).presentFragment(new PrivacyControlActivity(i2, false), true);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                if (Y1 != null) {
                    Y1.flags2 &= -4194305;
                    Y1.note = null;
                    profileActivity.getMessagesStorage().l2(Y1, true);
                }
                TLRPC.TL_updateContactNote tL_updateContactNote = new TLRPC.TL_updateContactNote();
                tL_updateContactNote.id = profileActivity.getMessagesController().o1(profileActivity.e1);
                tL_updateContactNote.note = new TLRPC.TL_textWithEntities();
                profileActivity.getConnectionsManager().sendRequest(tL_updateContactNote, null);
                profileActivity.f4();
                profileActivity.d.s(i2);
                break;
        }
    }

    @Override // fb9
    public final int run() {
        a86 a86Var = ((ub6) this.c).c;
        int M = gl.M(60.0f);
        int i = this.b;
        a86Var.g1(i, M);
        return i;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        int i3 = this.b;
        switch (b) {
            case 4:
                gl.e3(new zs(i, i3, obj, (byte) 3), 16L);
                break;
            default:
                gl.e3(new zs(i, i3, obj, (byte) 4), 16L);
                break;
        }
    }

    public /* synthetic */ vg(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    public /* synthetic */ vg(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    private final void d(View view, float f, float f2) {
    }

    private final void f(View view, float f, float f2) {
    }
}
