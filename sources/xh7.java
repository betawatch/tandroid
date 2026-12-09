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
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zk8 zk8Var;
        int i;
        byte b = 20;
        int i2 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = ml7.a0(i3).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (tL_webBrowserSettings != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast.requery();
                            executeFast.bindTlObject(1, tL_webBrowserSettings);
                            executeFast.step();
                            executeFast.dispose();
                            break;
                        }
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((va) this.c).a(Integer.valueOf(this.b));
                break;
            case 2:
                ((oo1) this.c).a(this.b);
                break;
            case 3:
                jo0 jo0Var = (jo0) this.c;
                int i4 = this.b;
                zs7 zs7Var = (zs7) jo0Var.c;
                zs7Var.b[i4].z = true;
                zs7Var.s1(i4, true);
                if (i4 == 0) {
                    zs7Var.r1();
                    break;
                }
                break;
            case 4:
                qt7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 5:
                xt7 xt7Var = (xt7) this.c;
                xt7Var.H = this.b;
                za zaVar = xt7Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            case 6:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i5 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i5);
                break;
            case 7:
                ((ky7) this.c).a(Integer.valueOf(this.b));
                break;
            case 8:
                ((g18) this.c).A0(this.b);
                break;
            case 9:
                int i6 = this.b;
                jq5 jq5Var = (jq5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", njc.h(i6).n);
                jq5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i8 = i7 + 1;
                if (i8 < 6 && (zk8Var = photoViewer.f0) != null) {
                    zk8Var.invalidate();
                    bm.g3(new xh7((Object) photoViewer, i8, (byte) 10), 100L);
                    break;
                }
                break;
            case 11:
                ol8 ol8Var = (ol8) this.c;
                int i9 = this.b;
                lk8 lk8Var = ol8Var.a;
                TextView textView = lk8Var.e;
                wb wbVar = lk8Var.h;
                RadialProgressView radialProgressView = lk8Var.n;
                TextView textView2 = lk8Var.d;
                textView.setVisibility(8);
                lk8Var.f.setVisibility(8);
                LinearLayout linearLayout = lk8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new nl8(ol8Var, null == true ? 1 : 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new nl8(ol8Var, b2));
                }
                if (i9 == 2) {
                    textView2.setText(kh6.M0(2131742324, null));
                    break;
                } else if (i9 == 5) {
                    textView2.setText(kh6.M0(2131742325, null));
                    break;
                } else {
                    if (i9 != 150) {
                        if (i9 == 100) {
                            textView2.setText(kh6.M0(2131742322, null));
                            break;
                        } else if (i9 != 101) {
                        }
                    }
                    textView2.setText(kh6.M0(2131742323, null));
                    textView.setText(kh6.M0(2131742321, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new sc7(ol8Var, (byte) 20));
                    break;
                }
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131746313, null);
                alertDialog$Builder.a.U = kh6.M0(2131746314, null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new qh((Object) profileActivity, i10, (byte) 19));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 13:
                c09 c09Var = (c09) this.c;
                int i11 = this.b;
                c09Var.h.f.getNotificationCenter().n(c09Var.h.f, dv7.u1);
                ProfileActivity profileActivity2 = c09Var.h.f;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(c09Var.getContext(), c09Var.h.f.getMessagesController().n4.z2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i11 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                c09Var.h.f.getNotificationCenter().b(c09Var.h.f, dv7.u1);
                c09Var.h.f.j4(false, false);
                break;
            case 14:
                z59 z59Var = (z59) this.c;
                int i12 = this.b;
                bm.w1(z59Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = z59Var.a;
                    if (i2 >= editTextBoldCursorArr.length) {
                        break;
                    } else {
                        if (i2 != 0 && ((i12 != 3 || i2 != 4) && ((i12 != 2 || (i2 != 4 && i2 != 1)) && (i12 != 1 || (i2 != 1 && i2 != 2 && i2 != 3))))) {
                            editTextBoldCursorArr[i2].setText((CharSequence) null);
                        }
                        i2++;
                    }
                }
                break;
            case 15:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 16:
                ha9 ha9Var = (ha9) this.c;
                int i13 = this.b;
                ha9Var.W0 = false;
                if (!ha9Var.X0) {
                    ha9Var.b1 = i13;
                    ha9Var.E();
                    ha9Var.t();
                    break;
                } else {
                    ha9Var.y(true);
                    break;
                }
            case 17:
                nd9 nd9Var = (nd9) this.c;
                int i14 = this.b;
                ic6 ic6Var = nd9Var.e;
                try {
                    if (ic6Var.getLayout().getLineForOffset(i14) == 0) {
                        ic6Var.getEditableText().insert(i14, "\n");
                        break;
                    }
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
                break;
            case 18:
                ym9 ym9Var = (ym9) this.c;
                int i15 = this.b;
                bn9 bn9Var = ym9Var.f;
                if (ym9Var.c && bn9Var.F != null && bn9Var.a != null) {
                    ym9Var.d = true;
                    ym9Var.a.n(false);
                    try {
                        ym9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    zm9 zm9Var = bn9Var.F;
                    vl0 vl0Var = bn9Var.a;
                    jq9 jq9Var = ((bq9) zm9Var).a;
                    jq9Var.r3(false);
                    jq9Var.q3.H(new gq9(jq9Var, vl0Var, i15), ym9Var);
                    break;
                }
                break;
            case 19:
                vv9 vv9Var = (vv9) this.c;
                int i16 = this.b;
                fw9 fw9Var = vv9Var.N;
                if (fw9Var != null && fw9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    fw9Var.s = i;
                    fw9Var.v();
                    break;
                }
                break;
            case 20:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        dv7.e().k(dv7.U4, 1, kh6.M0(2131743421, null));
                    } else if (i17 == 2) {
                        dv7.f(k5Var.a).k(dv7.n5, 6);
                    }
                    break;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                xia xiaVar = sessionsActivity.a;
                if (xiaVar != null) {
                    xiaVar.f();
                    break;
                }
                break;
            case 22:
                ota otaVar = (ota) this.c;
                int i18 = this.b;
                qta qtaVar = otaVar.a;
                if (otaVar.getUserConfig().o() && qtaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = otaVar.a(i18 < 0 ? "foreground" : "resume");
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (otaVar.currentAccount == njc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!qtaVar.g && qtaVar.e()) {
                        qtaVar.c(a);
                        qtaVar.j();
                        break;
                    }
                }
                break;
            case 23:
                fxa fxaVar = (fxa) this.c;
                int i19 = this.b;
                za zaVar2 = fxaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh(fxaVar, i19, b));
                    break;
                }
                break;
            case 24:
                ConnectionsManager.getInstance(((s5b) this.c).a).cancelRequest(this.b, true);
                break;
            case 25:
                wbb wbbVar = (wbb) this.c;
                dv7.f(this.b).k(dv7.v3, Boolean.FALSE);
                wbbVar.i();
                break;
            case 26:
                reb rebVar = (reb) this.c;
                int i20 = this.b;
                ArrayList arrayList = rebVar.g;
                rebVar.u(arrayList);
                s01 s01Var = rebVar.J;
                Collections.sort(arrayList, s01Var);
                ArrayList arrayList2 = rebVar.h;
                rebVar.u(arrayList2);
                Collections.sort(arrayList2, s01Var);
                dv7.f(i20).k(dv7.A5, new Object[0]);
                break;
            case 27:
                gkb gkbVar = (gkb) this.c;
                int i21 = this.b;
                int i22 = gkbVar.c;
                gkbVar.k();
                gkbVar.Y1 = false;
                pgb pgbVar = gkbVar.L1;
                File file = pgbVar.O0;
                if (file != null) {
                    file.delete();
                    pgbVar = gkbVar.L1;
                    pgbVar.O0 = null;
                }
                gkbVar.W(pgbVar, true);
                CharSequence[] charSequenceArr = {gkbVar.d1.getText()};
                ArrayList Y = xi7.s1(i22).m5() ? dy6.d0(i22).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = xi7.s1(i22).m5() ? dy6.d0(i22).Y(new CharSequence[]{gkbVar.L1.C0}, true, true) : new ArrayList();
                pgb pgbVar2 = gkbVar.L1;
                pgbVar2.k = (TextUtils.equals(pgbVar2.C0, charSequenceArr[0]) && dy6.M(Y, Y2)) ? false : true;
                gkbVar.L1.C0 = new SpannableString(gkbVar.d1.getText());
                gkbVar.y();
                gkbVar.x();
                pgb pgbVar3 = gkbVar.L1;
                gkbVar.P1 = (pgbVar3 == null || !pgbVar3.K) ? 0 : 1;
                gkbVar.L1 = (pgb) gkbVar.I1.get(i21);
                gkbVar.N(0, 1);
                gkbVar.M(0, 1);
                gkbVar.e1.b.h3.O(false);
                gkbVar.d1.setText(gkbVar.L1.C0);
                break;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            default:
                ncc nccVar = (ncc) this.c;
                int i23 = this.b;
                nccVar.U0();
                nccVar.X1 = i23;
                dcc.K0(nccVar.W1);
                nccVar.V0();
                break;
        }
    }

    public /* synthetic */ xh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
