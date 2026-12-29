// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yl7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        bn8 bn8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((ta) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((oo1) this.c).a(this.b);
                return;
            case 2:
                ap0 ap0Var = (ap0) this.c;
                int i2 = this.b;
                xu7 xu7Var = (xu7) ap0Var.c;
                xu7Var.b[i2].A = true;
                xu7Var.y1(i2, true);
                if (i2 == 0) {
                    xu7Var.x1();
                    return;
                }
                return;
            case 3:
                rv7.a(this.b, (d3c) this.c);
                return;
            case 4:
                yv7 yv7Var = (yv7) this.c;
                yv7Var.K = this.b;
                xa xaVar = yv7Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i3 = this.b;
                notificationsSettingsActivity.Z = true;
                notificationsSettingsActivity.c.g(i3);
                return;
            case 6:
                ((l08) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((a48) this.c).B0(this.b);
                return;
            case 8:
                int i4 = this.b;
                lr5 lr5Var = (lr5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", t9f.h(i4).n);
                lr5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (bn8Var = photoViewer.i0) == null) {
                    return;
                }
                bn8Var.invalidate();
                nm.i3(new yl7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                qn8 qn8Var = (qn8) this.c;
                int i7 = this.b;
                pm8 pm8Var = qn8Var.a;
                TextView textView = pm8Var.e;
                ub ubVar = pm8Var.h;
                RadialProgressView radialProgressView = pm8Var.n;
                TextView textView2 = pm8Var.d;
                textView.setVisibility(8);
                pm8Var.f.setVisibility(8);
                LinearLayout linearLayout = pm8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new pn8(qn8Var, b));
                }
                if (ubVar.getAlpha() == 1.0f) {
                    ubVar.animate().cancel();
                    ubVar.animate().alpha(0.0f).setDuration(150L).setListener(new pn8(qn8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(fj6.M0(2131742144, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(fj6.M0(2131742145, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(fj6.M0(2131742142, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(fj6.M0(2131742143, null));
                textView.setText(fj6.M0(2131742141, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new cr6(qn8Var, (byte) 24));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131746178, null);
                alertDialog$Builder.a.X = fj6.M0(2131746179, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new oi((Object) profileActivity, i8, (byte) 20));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                y19 y19Var = (y19) this.c;
                int i9 = this.b;
                y19Var.h.e.getNotificationCenter().n(y19Var.h.e, ex7.u1);
                ProfileActivity profileActivity2 = y19Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().A4(0L, "PREMIUM_GRACE");
                    f21.u(y19Var.getContext(), (String) y19Var.h.e.getMessagesController().r4.G2.g);
                } else {
                    profileActivity2.getMessagesController().A4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                y19Var.h.e.getNotificationCenter().b(y19Var.h.e, ex7.u1);
                y19Var.h.e.w4(false, false);
                return;
            case 13:
                d59 d59Var = (d59) this.c;
                int i10 = this.b;
                d59Var.getClass();
                MediaController x = MediaController.x();
                dc7 dc7Var = x.y0;
                long z = dc7Var == null ? -1L : x.z(dc7Var);
                ReentrantLock reentrantLock = d59Var.a;
                reentrantLock.lock();
                try {
                    if (d59Var.h == i10 && z >= 0) {
                        d59Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                w79 w79Var = (w79) this.c;
                int i11 = this.b;
                nm.x1(w79Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = w79Var.a;
                    if (b >= editTextBoldCursorArr.length) {
                        return;
                    }
                    if (b != 0 && ((i11 != 3 || b != 4) && ((i11 != 2 || (b != 4 && b != 1)) && (i11 != 1 || (b != 1 && b != 2 && b != 3))))) {
                        editTextBoldCursorArr[b].setText((CharSequence) null);
                    }
                    b++;
                }
                break;
            case 15:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (d2d) this.c);
                return;
            case 16:
                hc9 hc9Var = (hc9) this.c;
                int i12 = this.b;
                hc9Var.X0 = false;
                if (hc9Var.Y0) {
                    hc9Var.y(true);
                    return;
                }
                hc9Var.c1 = i12;
                hc9Var.E();
                hc9Var.t();
                return;
            case 17:
                jf9 jf9Var = (jf9) this.c;
                int i13 = this.b;
                od6 od6Var = jf9Var.e;
                try {
                    if (od6Var.getLayout().getLineForOffset(i13) == 0) {
                        od6Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 18:
                wo9 wo9Var = (wo9) this.c;
                int i14 = this.b;
                zo9 zo9Var = wo9Var.f;
                if (!wo9Var.c || zo9Var.I == null || zo9Var.a == null) {
                    return;
                }
                wo9Var.d = true;
                wo9Var.a.m(false);
                try {
                    wo9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                xo9 xo9Var = zo9Var.I;
                nm0 nm0Var = zo9Var.a;
                fs9 fs9Var = ((xr9) xo9Var).a;
                fs9Var.t3(false);
                fs9Var.s3.h0(new cs9(fs9Var, nm0Var, i14), wo9Var);
                return;
            case 19:
                yx9 yx9Var = (yx9) this.c;
                int i15 = this.b;
                hy9 hy9Var = yx9Var.X;
                if (hy9Var == null || hy9Var.v == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                hy9Var.v = i;
                hy9Var.C();
                return;
            case 20:
                int i16 = this.b;
                j5 j5Var = (j5) this.c;
                try {
                    if (i16 == 1) {
                        ex7.e().k(ex7.Y4, 1, fj6.M0(2131743248, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        ex7.f(j5Var.a).k(ex7.r5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                n82 n82Var = sessionsActivity.a;
                if (n82Var != null) {
                    n82Var.f();
                    return;
                }
                return;
            case 22:
                yua yuaVar = (yua) this.c;
                int i17 = this.b;
                if (yuaVar.getUserConfig().o()) {
                    if (yuaVar.R.f()) {
                        eac j = yuaVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (yuaVar.currentAccount == t9f.w0 && !yuaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        yuaVar.R.a(j);
                    }
                    if (!yuaVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = yuaVar.r();
                    boolean z2 = yuaVar.a;
                    if (r) {
                        yuaVar.d("resume", z2 || yuaVar.p());
                        return;
                    } else if (z2 || yuaVar.p()) {
                        yuaVar.u(null);
                        return;
                    } else {
                        yuaVar.y();
                        return;
                    }
                }
                return;
            case 23:
                sya syaVar = (sya) this.c;
                int i18 = this.b;
                xa xaVar2 = syaVar.a;
                if (xaVar2 != null) {
                    xaVar2.k1(new oi((Object) syaVar, i18, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((h7b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                fdb fdbVar = (fdb) this.c;
                ex7.f(this.b).k(ex7.y3, Boolean.FALSE);
                fdbVar.i();
                return;
            case 26:
                xfb xfbVar = (xfb) this.c;
                int i19 = this.b;
                ArrayList arrayList = xfbVar.g;
                xfbVar.u(arrayList);
                b11 b11Var = xfbVar.J;
                Collections.sort(arrayList, b11Var);
                ArrayList arrayList2 = xfbVar.h;
                xfbVar.u(arrayList2);
                Collections.sort(arrayList2, b11Var);
                ex7.f(i19).k(ex7.E5, new Object[0]);
                return;
            case 27:
                rlb rlbVar = (rlb) this.c;
                int i20 = this.b;
                int i21 = rlbVar.c;
                rlbVar.k();
                rlbVar.b2 = false;
                fib fibVar = rlbVar.O1;
                File file = fibVar.O0;
                if (file != null) {
                    file.delete();
                    fibVar = rlbVar.O1;
                    fibVar.O0 = null;
                }
                rlbVar.W(fibVar, true);
                CharSequence[] charSequenceArr = {rlbVar.g1.getText()};
                ArrayList Z = mk7.w1(i21).q5() ? zz6.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = mk7.w1(i21).q5() ? zz6.e0(i21).Z(new CharSequence[]{rlbVar.O1.C0}, true, true) : new ArrayList();
                fib fibVar2 = rlbVar.O1;
                fibVar2.k = (TextUtils.equals(fibVar2.C0, charSequenceArr[0]) && zz6.N(Z, Z2)) ? false : true;
                rlbVar.O1.C0 = new SpannableString(rlbVar.g1.getText());
                rlbVar.y();
                rlbVar.x();
                fib fibVar3 = rlbVar.O1;
                rlbVar.S1 = (fibVar3 == null || !fibVar3.K) ? 0 : 1;
                rlbVar.O1 = (fib) rlbVar.L1.get(i20);
                rlbVar.N(0, 1);
                rlbVar.M(0, 1);
                rlbVar.h1.b.j3.O(false);
                rlbVar.g1.setText(rlbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ske skeVar = (ske) this.c;
                int i22 = this.b;
                xa xaVar3 = skeVar.a;
                if (xaVar3 != null) {
                    xaVar3.k1(new oi((Object) skeVar, i22, (byte) 23));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ yl7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
