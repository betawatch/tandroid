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
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        kj8 kj8Var;
        int i;
        int i2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((sa) this.c).a(Integer.valueOf(this.b));
                break;
            case 1:
                ((do1) this.c).a(this.b);
                break;
            case 2:
                zn0 zn0Var = (zn0) this.c;
                int i3 = this.b;
                lr7 lr7Var = (lr7) zn0Var.c;
                lr7Var.b[i3].z = true;
                lr7Var.n1(i3, true);
                if (i3 == 0) {
                    lr7Var.m1();
                    break;
                }
                break;
            case 3:
                es7.a(this.b, (TL_feed.FeedSettings) this.c);
                break;
            case 4:
                ls7 ls7Var = (ls7) this.c;
                ls7Var.I = this.b;
                wa waVar = ls7Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i4 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i4);
                break;
            case 6:
                ((yw7) this.c).a(Integer.valueOf(this.b));
                break;
            case 7:
                ((uz7) this.c).A0(this.b);
                break;
            case 8:
                int i5 = this.b;
                zo5 zo5Var = (zo5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", nic.h(i5).n);
                zo5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i7 = i6 + 1;
                if (i7 < 6 && (kj8Var = photoViewer.f0) != null) {
                    kj8Var.invalidate();
                    pl.f3(new yi7((Object) photoViewer, i7, (byte) 9), 100L);
                    break;
                }
                break;
            case 10:
                ak8 ak8Var = (ak8) this.c;
                int i8 = this.b;
                xi8 xi8Var = ak8Var.a;
                TextView textView = xi8Var.e;
                tb tbVar = xi8Var.h;
                RadialProgressView radialProgressView = xi8Var.n;
                TextView textView2 = xi8Var.d;
                textView.setVisibility(8);
                xi8Var.f.setVisibility(8);
                LinearLayout linearLayout = xi8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new zj8(ak8Var, null == true ? 1 : 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new zj8(ak8Var, b));
                }
                if (i8 == 2) {
                    textView2.setText(ag6.M0(2131742332, null));
                    break;
                } else if (i8 == 5) {
                    textView2.setText(ag6.M0(2131742333, null));
                    break;
                } else {
                    if (i8 != 150) {
                        if (i8 == 100) {
                            textView2.setText(ag6.M0(2131742330, null));
                            break;
                        } else if (i8 != 101) {
                        }
                    }
                    textView2.setText(ag6.M0(2131742331, null));
                    textView.setText(ag6.M0(2131742329, null));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new is7(ak8Var, (byte) 18));
                    break;
                }
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.a7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ag6.M0(2131746321, null);
                alertDialog$Builder.a.U = ag6.M0(2131746322, null);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new eh((Object) profileActivity, i9, (byte) 19));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 12:
                ly8 ly8Var = (ly8) this.c;
                int i10 = this.b;
                ly8Var.h.e.getNotificationCenter().n(ly8Var.h.e, rt7.u1);
                ProfileActivity profileActivity2 = ly8Var.h.e;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    l11.u(ly8Var.getContext(), ly8Var.h.e.getMessagesController().n4.z2.f);
                } else {
                    profileActivity2.getMessagesController().w4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                ly8Var.h.e.getNotificationCenter().b(ly8Var.h.e, rt7.u1);
                ly8Var.h.e.Z3(false, false);
                break;
            case 13:
                h49 h49Var = (h49) this.c;
                int i11 = this.b;
                pl.v1(h49Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = h49Var.a;
                    if (i2 >= editTextBoldCursorArr.length) {
                        break;
                    } else {
                        if (i2 != 0 && ((i11 != 3 || i2 != 4) && ((i11 != 2 || (i2 != 4 && i2 != 1)) && (i11 != 1 || (i2 != 1 && i2 != 2 && i2 != 3))))) {
                            editTextBoldCursorArr[i2].setText((CharSequence) null);
                        }
                        i2++;
                    }
                }
                break;
            case 14:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 15:
                t89 t89Var = (t89) this.c;
                int i12 = this.b;
                t89Var.W0 = false;
                if (!t89Var.X0) {
                    t89Var.b1 = i12;
                    t89Var.E();
                    t89Var.t();
                    break;
                } else {
                    t89Var.y(true);
                    break;
                }
            case 16:
                zb9 zb9Var = (zb9) this.c;
                int i13 = this.b;
                ya6 ya6Var = zb9Var.e;
                try {
                    if (ya6Var.getLayout().getLineForOffset(i13) == 0) {
                        ya6Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
                break;
            case 17:
                tl9 tl9Var = (tl9) this.c;
                int i14 = this.b;
                wl9 wl9Var = tl9Var.f;
                if (tl9Var.c && wl9Var.F != null && wl9Var.a != null) {
                    tl9Var.d = true;
                    tl9Var.a.m(false);
                    try {
                        tl9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ul9 ul9Var = wl9Var.F;
                    kl0 kl0Var = wl9Var.a;
                    dp9 dp9Var = ((vo9) ul9Var).a;
                    dp9Var.q3(false);
                    dp9Var.p3.H(new ap9(dp9Var, kl0Var, i14), tl9Var);
                    break;
                }
                break;
            case 18:
                ou9 ou9Var = (ou9) this.c;
                int i15 = this.b;
                yu9 yu9Var = ou9Var.N;
                if (yu9Var != null && yu9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    yu9Var.s = i;
                    yu9Var.v();
                    break;
                }
                break;
            case 19:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        rt7.e().k(rt7.U4, 1, ag6.M0(2131743429, null));
                    } else if (i16 == 2) {
                        rt7.f(k5Var.a).k(rt7.n5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                rha rhaVar = sessionsActivity.a;
                if (rhaVar != null) {
                    rhaVar.f();
                    break;
                }
                break;
            case 21:
                esa esaVar = (esa) this.c;
                int i17 = this.b;
                gsa gsaVar = esaVar.a;
                if (esaVar.getUserConfig().o() && gsaVar.e()) {
                    TL_account.inputSimBindDiagnosticEvent a = esaVar.a(i17 < 0 ? "foreground" : "resume");
                    if (i17 >= 0) {
                        a.background_seconds = Math.min(31536000, i17);
                        a.flags |= 4;
                    }
                    if (esaVar.currentAccount == nic.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!gsaVar.g && gsaVar.e()) {
                        gsaVar.c(a);
                        gsaVar.j();
                        break;
                    }
                }
                break;
            case 22:
                bwa bwaVar = (bwa) this.c;
                int i18 = this.b;
                wa waVar2 = bwaVar.a;
                if (waVar2 != null) {
                    waVar2.i1(new eh((Object) bwaVar, i18, (byte) 20));
                    break;
                }
                break;
            case 23:
                ConnectionsManager.getInstance(((o4b) this.c).a).cancelRequest(this.b, true);
                break;
            case 24:
                sab sabVar = (sab) this.c;
                rt7.f(this.b).k(rt7.v3, Boolean.FALSE);
                sabVar.i();
                break;
            case 25:
                mdb mdbVar = (mdb) this.c;
                int i19 = this.b;
                ArrayList arrayList = mdbVar.g;
                mdbVar.u(arrayList);
                i01 i01Var = mdbVar.J;
                Collections.sort(arrayList, i01Var);
                ArrayList arrayList2 = mdbVar.h;
                mdbVar.u(arrayList2);
                Collections.sort(arrayList2, i01Var);
                rt7.f(i19).k(rt7.A5, new Object[0]);
                break;
            case 26:
                bjb bjbVar = (bjb) this.c;
                int i20 = this.b;
                int i21 = bjbVar.c;
                bjbVar.k();
                bjbVar.Y1 = false;
                lfb lfbVar = bjbVar.L1;
                File file = lfbVar.O0;
                if (file != null) {
                    file.delete();
                    lfbVar = bjbVar.L1;
                    lfbVar.O0 = null;
                }
                bjbVar.W(lfbVar, true);
                CharSequence[] charSequenceArr = {bjbVar.d1.getText()};
                ArrayList Y = kh7.s1(i21).m5() ? sw6.d0(i21).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = kh7.s1(i21).m5() ? sw6.d0(i21).Y(new CharSequence[]{bjbVar.L1.C0}, true, true) : new ArrayList();
                lfb lfbVar2 = bjbVar.L1;
                lfbVar2.k = (TextUtils.equals(lfbVar2.C0, charSequenceArr[0]) && sw6.M(Y, Y2)) ? false : true;
                bjbVar.L1.C0 = new SpannableString(bjbVar.d1.getText());
                bjbVar.y();
                bjbVar.x();
                lfb lfbVar3 = bjbVar.L1;
                bjbVar.P1 = (lfbVar3 == null || !lfbVar3.K) ? 0 : 1;
                bjbVar.L1 = (lfb) bjbVar.I1.get(i20);
                bjbVar.N(0, 1);
                bjbVar.M(0, 1);
                bjbVar.e1.b.g3.O(false);
                bjbVar.d1.setText(bjbVar.L1.C0);
                break;
            case 27:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 28:
                nbc nbcVar = (nbc) this.c;
                int i22 = this.b;
                nbcVar.U0();
                nbcVar.X1 = i22;
                dbc.K0(nbcVar.W1);
                nbcVar.V0();
                break;
            default:
                Utilities.u(this.b + 1, (fkc[]) this.c);
                break;
        }
    }

    public /* synthetic */ yi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
