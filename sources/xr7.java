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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xr7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ut8 ut8Var;
        int i;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((xp1) this.c).a(this.b);
                return;
            case 2:
                wp0 wp0Var = (wp0) this.c;
                int i2 = this.b;
                y08 y08Var = (y08) wp0Var.c;
                y08Var.b[i2].A = true;
                y08Var.y1(i2, true);
                if (i2 == 0) {
                    y08Var.x1();
                    return;
                }
                return;
            case 3:
                p18.a(this.b, (i3c) this.c);
                return;
            case 4:
                w18 w18Var = (w18) this.c;
                w18Var.K = this.b;
                za zaVar = w18Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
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
                ((l68) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((z98) this.c).B0(this.b);
                return;
            case 8:
                int i4 = this.b;
                yw5 yw5Var = (yw5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", mfe.h(i4).n);
                yw5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i5 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i6 = i5 + 1;
                if (i6 >= 6 || (ut8Var = photoViewer.i0) == null) {
                    return;
                }
                ut8Var.invalidate();
                an.i3(new xr7((Object) photoViewer, i6, (byte) 9), 100L);
                return;
            case 10:
                ju8 ju8Var = (ju8) this.c;
                int i7 = this.b;
                ht8 ht8Var = ju8Var.a;
                TextView textView = ht8Var.e;
                wb wbVar = ht8Var.h;
                RadialProgressView radialProgressView = ht8Var.n;
                TextView textView2 = ht8Var.d;
                textView.setVisibility(8);
                ht8Var.f.setVisibility(8);
                LinearLayout linearLayout = ht8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new iu8(ju8Var, b));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new iu8(ju8Var, b2));
                }
                if (i7 == 2) {
                    textView2.setText(qo6.M0(2131742179, null));
                    return;
                }
                if (i7 == 5) {
                    textView2.setText(qo6.M0(2131742180, null));
                    return;
                }
                if (i7 != 150) {
                    if (i7 == 100) {
                        textView2.setText(qo6.M0(2131742177, null));
                        return;
                    } else if (i7 != 101) {
                        return;
                    }
                }
                textView2.setText(qo6.M0(2131742178, null));
                textView.setText(qo6.M0(2131742176, null));
                textView.setVisibility(0);
                textView.setOnClickListener(new pw6(ju8Var, (byte) 24));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i8 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131746211, null);
                alertDialog$Builder.a.X = qo6.M0(2131746212, null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new qi((Object) profileActivity, i8, (byte) 20));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                a99 a99Var = (a99) this.c;
                int i9 = this.b;
                a99Var.h.e.getNotificationCenter().n(a99Var.h.e, e38.u1);
                ProfileActivity profileActivity2 = a99Var.h.e;
                if (i9 == 2) {
                    profileActivity2.getMessagesController().C4(0L, "PREMIUM_GRACE");
                    g31.u(a99Var.getContext(), a99Var.h.e.getMessagesController().r4.F2.f);
                } else {
                    profileActivity2.getMessagesController().C4(0L, i9 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                a99Var.h.e.getNotificationCenter().b(a99Var.h.e, e38.u1);
                a99Var.h.e.w4(false, false);
                return;
            case 13:
                gc9 gc9Var = (gc9) this.c;
                int i10 = this.b;
                gc9Var.getClass();
                MediaController x = MediaController.x();
                vh7 vh7Var = x.y0;
                long z = vh7Var == null ? -1L : x.z(vh7Var);
                ReentrantLock reentrantLock = gc9Var.a;
                reentrantLock.lock();
                try {
                    if (gc9Var.h == i10 && z >= 0) {
                        gc9Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                df9 df9Var = (df9) this.c;
                int i11 = this.b;
                an.x1(df9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = df9Var.a;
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
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 16:
                pj9 pj9Var = (pj9) this.c;
                int i12 = this.b;
                pj9Var.X0 = false;
                if (pj9Var.Y0) {
                    pj9Var.y(true);
                    return;
                }
                pj9Var.c1 = i12;
                pj9Var.E();
                pj9Var.t();
                return;
            case 17:
                vm9 vm9Var = (vm9) this.c;
                int i13 = this.b;
                pj6 pj6Var = vm9Var.e;
                try {
                    if (pj6Var.getLayout().getLineForOffset(i13) == 0) {
                        pj6Var.getEditableText().insert(i13, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 18:
                iw9 iw9Var = (iw9) this.c;
                int i14 = this.b;
                lw9 lw9Var = iw9Var.f;
                if (!iw9Var.c || lw9Var.I == null || lw9Var.a == null) {
                    return;
                }
                iw9Var.d = true;
                iw9Var.a.m(false);
                try {
                    iw9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                jw9 jw9Var = lw9Var.I;
                jn0 jn0Var = lw9Var.a;
                uz9 uz9Var = ((mz9) jw9Var).a;
                uz9Var.t3(false);
                uz9Var.s3.E0(new rz9(uz9Var, jn0Var, i14), iw9Var);
                return;
            case 19:
                m5a m5aVar = (m5a) this.c;
                int i15 = this.b;
                v5a v5aVar = m5aVar.X;
                if (v5aVar == null || v5aVar.v == (i = ((i15 % 360) + 360) % 360)) {
                    return;
                }
                v5aVar.v = i;
                v5aVar.C();
                return;
            case 20:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        e38.e().k(e38.Y4, 1, qo6.M0(2131743282, null));
                    } else if (i16 != 2) {
                        return;
                    } else {
                        e38.f(k5Var.a).k(e38.r5, 6);
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                mta mtaVar = sessionsActivity.a;
                if (mtaVar != null) {
                    mtaVar.f();
                    return;
                }
                return;
            case 22:
                c4b c4bVar = (c4b) this.c;
                int i17 = this.b;
                if (c4bVar.getUserConfig().o()) {
                    if (c4bVar.R.f()) {
                        TL_account.inputSimBindDiagnosticEvent j = c4bVar.j(i17 < 0 ? "foreground" : "resume");
                        if (i17 >= 0) {
                            j.background_seconds = Math.min(31536000, i17);
                            j.flags |= 4;
                        }
                        if (c4bVar.currentAccount == mfe.w0 && !c4bVar.a) {
                            j.ui_event = "main_shown";
                        }
                        c4bVar.R.a(j);
                    }
                    if (!c4bVar.x || i17 < 0) {
                        return;
                    }
                    boolean r = c4bVar.r();
                    boolean z2 = c4bVar.a;
                    if (r) {
                        c4bVar.d("resume", z2 || c4bVar.p());
                        return;
                    } else if (z2 || c4bVar.p()) {
                        c4bVar.u(null);
                        return;
                    } else {
                        c4bVar.y();
                        return;
                    }
                }
                return;
            case 23:
                z7b z7bVar = (z7b) this.c;
                int i18 = this.b;
                za zaVar2 = z7bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new qi((Object) z7bVar, i18, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((sgb) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                umb umbVar = (umb) this.c;
                e38.f(this.b).k(e38.y3, Boolean.FALSE);
                umbVar.i();
                return;
            case 26:
                npb npbVar = (npb) this.c;
                int i19 = this.b;
                ArrayList arrayList = npbVar.g;
                npbVar.u(arrayList);
                c21 c21Var = npbVar.J;
                Collections.sort(arrayList, c21Var);
                ArrayList arrayList2 = npbVar.h;
                npbVar.u(arrayList2);
                Collections.sort(arrayList2, c21Var);
                e38.f(i19).k(e38.E5, new Object[0]);
                return;
            case 27:
                lvb lvbVar = (lvb) this.c;
                int i20 = this.b;
                int i21 = lvbVar.c;
                lvbVar.k();
                lvbVar.b2 = false;
                urb urbVar = lvbVar.O1;
                File file = urbVar.O0;
                if (file != null) {
                    file.delete();
                    urbVar = lvbVar.O1;
                    urbVar.O0 = null;
                }
                lvbVar.W(urbVar, true);
                CharSequence[] charSequenceArr = {lvbVar.g1.getText()};
                ArrayList Z = kq7.w1(i21).s5() ? q57.e0(i21).Z(charSequenceArr, true, true) : new ArrayList();
                ArrayList Z2 = kq7.w1(i21).s5() ? q57.e0(i21).Z(new CharSequence[]{lvbVar.O1.C0}, true, true) : new ArrayList();
                urb urbVar2 = lvbVar.O1;
                urbVar2.k = (TextUtils.equals(urbVar2.C0, charSequenceArr[0]) && q57.N(Z, Z2)) ? false : true;
                lvbVar.O1.C0 = new SpannableString(lvbVar.g1.getText());
                lvbVar.y();
                lvbVar.x();
                urb urbVar3 = lvbVar.O1;
                lvbVar.S1 = (urbVar3 == null || !urbVar3.K) ? 0 : 1;
                lvbVar.O1 = (urb) lvbVar.L1.get(i20);
                lvbVar.N(0, 1);
                lvbVar.M(0, 1);
                lvbVar.h1.b.j3.O(false);
                lvbVar.g1.setText(lvbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                l8e l8eVar = (l8e) this.c;
                int i22 = this.b;
                l8eVar.V0();
                l8eVar.a2 = i22;
                a8e.L0(l8eVar.Z1);
                l8eVar.W0();
                return;
        }
    }

    public /* synthetic */ xr7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
