// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yg7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ig8 ig8Var;
        int i;
        zrc zrcVar;
        byte b = 19;
        byte b2 = 6;
        byte b3 = 2;
        int i2 = 0;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ((en1) this.c).a(this.b);
                break;
            case 1:
                bn0 bn0Var = (bn0) this.c;
                int i3 = this.b;
                ep7 ep7Var = (ep7) bn0Var.c;
                ep7Var.I0(i3, true);
                if (i3 == 0) {
                    ep7Var.H0();
                    break;
                }
                break;
            case 2:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i4 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i4);
                break;
            case 3:
                ((ut7) this.c).a(Integer.valueOf(this.b));
                break;
            case 4:
                ((rw7) this.c).G0(this.b);
                break;
            case 5:
                int i5 = this.b;
                zm5 zm5Var = (zm5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", wec.h(i5).n);
                zm5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i7 = i6 + 1;
                if (i7 < 6 && (ig8Var = photoViewer.f0) != null) {
                    ig8Var.invalidate();
                    hl.e3(new yg7(photoViewer, i7, b2), 100L);
                    break;
                }
                break;
            case 7:
                xg8 xg8Var = (xg8) this.c;
                int i8 = this.b;
                vf8 vf8Var = xg8Var.a;
                TextView textView = vf8Var.e;
                tb tbVar = vf8Var.h;
                RadialProgressView radialProgressView = vf8Var.n;
                TextView textView2 = vf8Var.d;
                textView.setVisibility(8);
                vf8Var.f.setVisibility(8);
                LinearLayout linearLayout = vf8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new wg8(xg8Var, null == true ? 1 : 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new wg8(xg8Var, b4));
                }
                if (i8 != 2) {
                    if (i8 != 5) {
                        if (i8 != 150) {
                            if (i8 == 100) {
                                textView2.setText(xd6.M0(2131742381, null));
                                break;
                            } else if (i8 != 101) {
                            }
                        }
                        textView2.setText(xd6.M0(2131742382, null));
                        textView.setText(xd6.M0(2131742380, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new tt7(xg8Var, (byte) 17));
                        break;
                    } else {
                        textView2.setText(xd6.M0(2131742384, null));
                        break;
                    }
                } else {
                    textView2.setText(xd6.M0(2131742383, null));
                    break;
                }
                break;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131746366, null);
                alertDialog$Builder.a.U = xd6.M0(2131746367, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new wg(profileActivity, i9, b));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 9:
                kv8 kv8Var = (kv8) this.c;
                int i10 = this.b;
                kv8Var.h.e.getNotificationCenter().n(kv8Var.h.e, lq7.s1);
                ProfileActivity profileActivity2 = kv8Var.h.e;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    n01.u(kv8Var.getContext(), kv8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    profileActivity2.getMessagesController().v4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                kv8Var.h.e.getNotificationCenter().b(kv8Var.h.e, lq7.s1);
                kv8Var.h.e.Y3(false, false);
                break;
            case 10:
                e19 e19Var = (e19) this.c;
                int i11 = this.b;
                hl.u1(e19Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = e19Var.a;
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
            case 11:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 12:
                o59 o59Var = (o59) this.c;
                int i12 = this.b;
                o59Var.W0 = false;
                if (o59Var.X0) {
                    o59Var.x(true);
                    break;
                } else {
                    o59Var.b1 = i12;
                    o59Var.D();
                    o59Var.s();
                    break;
                }
            case 13:
                w89 w89Var = (w89) this.c;
                int i13 = this.b;
                v86 v86Var = w89Var.e;
                try {
                    if (v86Var.getLayout().getLineForOffset(i13) == 0) {
                        v86Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            case 14:
                ti9 ti9Var = (ti9) this.c;
                int i14 = this.b;
                wi9 wi9Var = ti9Var.f;
                if (ti9Var.c && wi9Var.F != null && wi9Var.a != null) {
                    ti9Var.d = true;
                    ti9Var.a.m(false);
                    try {
                        ti9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ui9 ui9Var = wi9Var.F;
                    mk0 mk0Var = wi9Var.a;
                    em9 em9Var = ((wl9) ui9Var).a;
                    em9Var.n3(false);
                    em9Var.p3.P(new bm9(em9Var, mk0Var, i14), ti9Var);
                    break;
                }
                break;
            case 15:
                pr9 pr9Var = (pr9) this.c;
                int i15 = this.b;
                zr9 zr9Var = pr9Var.N;
                if (zr9Var != null && zr9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    zr9Var.s = i;
                    zr9Var.v();
                    break;
                }
                break;
            case 16:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        lq7.e().k(lq7.S4, 1, xd6.M0(2131743480, null));
                    } else if (i16 == 2) {
                        lq7.f(k5Var.a).k(lq7.l5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
                break;
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.q0();
                qea qeaVar = sessionsActivity.a;
                if (qeaVar != null) {
                    qeaVar.f();
                    break;
                }
                break;
            case 18:
                ConnectionsManager.getInstance(((e1b) this.c).a).cancelRequest(this.b, true);
                break;
            case 19:
                g7b g7bVar = (g7b) this.c;
                lq7.f(this.b).k(lq7.t3, Boolean.FALSE);
                g7bVar.i();
                break;
            case 20:
                z9b z9bVar = (z9b) this.c;
                int i17 = this.b;
                ArrayList arrayList = z9bVar.g;
                z9bVar.u(arrayList);
                kz0 kz0Var = z9bVar.J;
                Collections.sort(arrayList, kz0Var);
                ArrayList arrayList2 = z9bVar.h;
                z9bVar.u(arrayList2);
                Collections.sort(arrayList2, kz0Var);
                lq7.f(i17).k(lq7.y5, new Object[0]);
                break;
            case 21:
                qfb qfbVar = (qfb) this.c;
                int i18 = this.b;
                int i19 = qfbVar.c;
                qfbVar.k();
                qfbVar.Y1 = false;
                zbb zbbVar = qfbVar.L1;
                File file = zbbVar.O0;
                if (file != null) {
                    file.delete();
                    zbbVar = qfbVar.L1;
                    zbbVar.O0 = null;
                }
                qfbVar.W(zbbVar, true);
                CharSequence[] charSequenceArr = {qfbVar.d1.getText()};
                ArrayList Y = ef7.s1(i19).l5() ? qu6.d0(i19).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = ef7.s1(i19).l5() ? qu6.d0(i19).Y(new CharSequence[]{qfbVar.L1.C0}, true, true) : new ArrayList();
                zbb zbbVar2 = qfbVar.L1;
                zbbVar2.k = (TextUtils.equals(zbbVar2.C0, charSequenceArr[0]) && qu6.M(Y, Y2)) ? false : true;
                qfbVar.L1.C0 = new SpannableString(qfbVar.d1.getText());
                qfbVar.y();
                qfbVar.x();
                zbb zbbVar3 = qfbVar.L1;
                qfbVar.P1 = (zbbVar3 == null || !zbbVar3.K) ? 0 : 1;
                qfbVar.L1 = (zbb) qfbVar.I1.get(i18);
                qfbVar.N(0, 1);
                qfbVar.M(0, 1);
                qfbVar.e1.b.g3.O(false);
                qfbVar.d1.setText(qfbVar.L1.C0);
                break;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 23:
                z7c z7cVar = (z7c) this.c;
                int i20 = this.b;
                z7cVar.a1();
                z7cVar.b2 = i20;
                p7c.P0(z7cVar.a2);
                z7cVar.b1();
                break;
            case 24:
                Utilities.u(this.b + 1, (ngc[]) this.c);
                break;
            case 25:
                ((tmc) this.c).w.B0(this.b);
                break;
            case 26:
                noc nocVar = (noc) this.c;
                int i21 = this.b;
                nocVar.G.setSignalBarCount(i21);
                zqc zqcVar = nocVar.w;
                if (i21 <= 1) {
                    if (zqcVar.W != 3) {
                        zqcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(zqcVar.I, lq7.d4);
                        zqcVar.P = ofInt;
                        ofInt.addUpdateListener(new xqc(zqcVar, b3));
                        zqcVar.P.setDuration(500L);
                        zqcVar.P.start();
                    }
                    nocVar.G.c(true);
                    break;
                } else {
                    if (zqcVar.W != 2) {
                        zqcVar.W = 2;
                        zqcVar.c();
                        ValueAnimator valueAnimator = zqcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            zqcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(zqcVar.I, 0);
                        zqcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new xqc(zqcVar, null == true ? 1 : 0));
                        zqcVar.P.setDuration(500L);
                        zqcVar.P.start();
                    }
                    nocVar.G.c(false);
                    break;
                }
            case 27:
                zrc zrcVar2 = (zrc) this.c;
                int i22 = this.b;
                wrc wrcVar = zrcVar2.a;
                if (zrcVar2.q0) {
                    if (i22 == 0) {
                        String trim = wrcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = wrcVar.b;
                            wrcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i23 = ChatActivityEnterView.X7;
                            chatActivityEnterView.N2(trim, null);
                            break;
                        }
                    } else if (i22 == 1) {
                        String trim2 = wrcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = wrcVar.b;
                            wrcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i24 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.N2(trim2, new pv1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i22 != 3) {
                        if (i22 != 4) {
                            if (i22 == 5) {
                                c cVar3 = wrcVar.b;
                                if (wrcVar.c == 2) {
                                    cVar3.e();
                                    cv1 cv1Var = cVar3.a.E3;
                                    if (cv1Var != null) {
                                        cv1Var.presentFragment(new qsa());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF2 = zrcVar2.g1;
                                float f = rectF2.left;
                                float f2 = rectF2.top;
                                float f3 = zrcVar2.k1;
                                new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                                if (!wrcVar.n.trim().isEmpty() && (zrcVar = wrcVar.h) != null) {
                                    c cVar4 = wrcVar.b;
                                    qrc qrcVar = new qrc(wrcVar, b4);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF3 = new RectF();
                                        zrcVar.l(rectF3);
                                        xrc xrcVar = new xrc(zrcVar, zrcVar.getContext(), b4);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF3.left + zrcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF3.top + zrcVar.getTop());
                                        xrcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(xrcVar, layoutParams);
                                        xrcVar.post(new vc7((Object) cVar4, (Object) xrcVar, (Object) new rq9(zrcVar, b), (Object) qrcVar, (Object) zrcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (wrcVar.h != null && wrcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(xd6.M0(2131744982, null));
                            boolean y = DictationAsr.y();
                            int i25 = y ? 0 : -1;
                            for (int i26 = 0; i26 < I.length; i26++) {
                                arrayList3.add(on3.t(I[i26]));
                                if (!y && i25 < 0 && DictationAsr.A(I[i26])) {
                                    i25 = i26 + 1;
                                }
                            }
                            rrc rrcVar = new rrc(wrcVar, I, b4);
                            c cVar5 = wrcVar.b;
                            zrc zrcVar3 = wrcVar.h;
                            ArrayList x = wrc.x(I, y, rrcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                rectF4.set(zrcVar3.R);
                                if (!rectF4.isEmpty()) {
                                    xrc xrcVar2 = new xrc(zrcVar3, zrcVar3.getContext(), null == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF4.left + zrcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF4.top + zrcVar3.getTop());
                                    xrcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(xrcVar2, layoutParams2);
                                    xrcVar2.post(new rt(cVar5, xrcVar2, new o15(zrcVar3), arrayList3, x, i25, rrcVar));
                                    break;
                                }
                            }
                        }
                    } else if (wrcVar.c == 3 && wrcVar.h != null && wrcVar.H != null) {
                        Log.d("VoiceLive", "review: back to the text before the style");
                        wrcVar.n = wrcVar.H;
                        wrcVar.H = null;
                        wrcVar.h.setStyleIcon(null);
                        wrcVar.h.setStyleLabel(null);
                        wrcVar.h.r(wrcVar.n);
                        break;
                    }
                }
                break;
            case 28:
                bvc bvcVar = (bvc) this.c;
                int i27 = this.b;
                hl.d3(new rtc(bvcVar, i27, bvc.k(bvcVar.R, i27), b3));
                break;
            default:
                ewc ewcVar = (ewc) this.c;
                int i28 = this.b;
                if (ewcVar.r && !ewcVar.y && i28 == ewcVar.l0) {
                    ewcVar.postDelayed(ewcVar.m0, 500L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yg7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
