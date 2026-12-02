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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        nh8 nh8Var;
        int i;
        etc etcVar;
        byte b = 6;
        byte b2 = 3;
        byte b3 = 2;
        int i2 = 0;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ((qn1) this.c).a(this.b);
                break;
            case 1:
                mn0 mn0Var = (mn0) this.c;
                int i3 = this.b;
                hq7 hq7Var = (hq7) mn0Var.c;
                hq7Var.Q0(i3, true);
                if (i3 == 0) {
                    hq7Var.P0();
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
                ((zu7) this.c).a(Integer.valueOf(this.b));
                break;
            case 4:
                ((wx7) this.c).A0(this.b);
                break;
            case 5:
                int i5 = this.b;
                wn5 wn5Var = (wn5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", dgc.h(i5).n);
                wn5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i7 = i6 + 1;
                if (i7 < 6 && (nh8Var = photoViewer.f0) != null) {
                    nh8Var.invalidate();
                    gl.e3(new xh7(photoViewer, i7, b), 100L);
                    break;
                }
                break;
            case 7:
                ci8 ci8Var = (ci8) this.c;
                int i8 = this.b;
                ah8 ah8Var = ci8Var.a;
                TextView textView = ah8Var.e;
                sb sbVar = ah8Var.h;
                RadialProgressView radialProgressView = ah8Var.n;
                TextView textView2 = ah8Var.d;
                textView.setVisibility(8);
                ah8Var.f.setVisibility(8);
                LinearLayout linearLayout = ah8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new bi8(ci8Var, null == true ? 1 : 0));
                }
                if (sbVar.getAlpha() == 1.0f) {
                    sbVar.animate().cancel();
                    sbVar.animate().alpha(0.0f).setDuration(150L).setListener(new bi8(ci8Var, b4));
                }
                if (i8 != 2) {
                    if (i8 != 5) {
                        if (i8 != 150) {
                            if (i8 == 100) {
                                textView2.setText(ue6.M0(2131742376, null));
                                break;
                            } else if (i8 != 101) {
                            }
                        }
                        textView2.setText(ue6.M0(2131742377, null));
                        textView.setText(ue6.M0(2131742375, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new yu7(ci8Var, (byte) 17));
                        break;
                    } else {
                        textView2.setText(ue6.M0(2131742379, null));
                        break;
                    }
                } else {
                    textView2.setText(ue6.M0(2131742378, null));
                    break;
                }
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131746361, null);
                alertDialog$Builder.a.U = ue6.M0(2131746362, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new vg((Object) profileActivity, i9, (byte) 19));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 9:
                ow8 ow8Var = (ow8) this.c;
                int i10 = this.b;
                ow8Var.h.e.getNotificationCenter().n(ow8Var.h.e, or7.s1);
                ProfileActivity profileActivity2 = ow8Var.h.e;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    y01.u(ow8Var.getContext(), ow8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    profileActivity2.getMessagesController().v4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                ow8Var.h.e.getNotificationCenter().b(ow8Var.h.e, or7.s1);
                ow8Var.h.e.Z3(false, false);
                break;
            case 10:
                i29 i29Var = (i29) this.c;
                int i11 = this.b;
                gl.u1(i29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = i29Var.a;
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
                s69 s69Var = (s69) this.c;
                int i12 = this.b;
                s69Var.W0 = false;
                if (s69Var.X0) {
                    s69Var.x(true);
                    break;
                } else {
                    s69Var.b1 = i12;
                    s69Var.D();
                    s69Var.s();
                    break;
                }
            case 13:
                aa9 aa9Var = (aa9) this.c;
                int i13 = this.b;
                t96 t96Var = aa9Var.e;
                try {
                    if (t96Var.getLayout().getLineForOffset(i13) == 0) {
                        t96Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
                break;
            case 14:
                xj9 xj9Var = (xj9) this.c;
                int i14 = this.b;
                ak9 ak9Var = xj9Var.f;
                if (xj9Var.c && ak9Var.F != null && ak9Var.a != null) {
                    xj9Var.d = true;
                    xj9Var.a.n(false);
                    try {
                        xj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    yj9 yj9Var = ak9Var.F;
                    xk0 xk0Var = ak9Var.a;
                    in9 in9Var = ((an9) yj9Var).a;
                    in9Var.q3(false);
                    in9Var.p3.F(new fn9(in9Var, xk0Var, i14), xj9Var);
                    break;
                }
                break;
            case 15:
                ts9 ts9Var = (ts9) this.c;
                int i15 = this.b;
                dt9 dt9Var = ts9Var.N;
                if (dt9Var != null && dt9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    dt9Var.s = i;
                    dt9Var.v();
                    break;
                }
                break;
            case 16:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        or7.e().k(or7.S4, 1, ue6.M0(2131743475, null));
                    } else if (i16 == 2) {
                        or7.f(k5Var.a).k(or7.l5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                vfa vfaVar = sessionsActivity.a;
                if (vfaVar != null) {
                    vfaVar.f();
                    break;
                }
                break;
            case 18:
                ConnectionsManager.getInstance(((j2b) this.c).a).cancelRequest(this.b, true);
                break;
            case 19:
                m8b m8bVar = (m8b) this.c;
                or7.f(this.b).k(or7.t3, Boolean.FALSE);
                m8bVar.i();
                break;
            case 20:
                ebb ebbVar = (ebb) this.c;
                int i17 = this.b;
                ArrayList arrayList = ebbVar.g;
                ebbVar.u(arrayList);
                vz0 vz0Var = ebbVar.J;
                Collections.sort(arrayList, vz0Var);
                ArrayList arrayList2 = ebbVar.h;
                ebbVar.u(arrayList2);
                Collections.sort(arrayList2, vz0Var);
                or7.f(i17).k(or7.y5, new Object[0]);
                break;
            case 21:
                vgb vgbVar = (vgb) this.c;
                int i18 = this.b;
                int i19 = vgbVar.c;
                vgbVar.k();
                vgbVar.Y1 = false;
                ddb ddbVar = vgbVar.L1;
                File file = ddbVar.O0;
                if (file != null) {
                    file.delete();
                    ddbVar = vgbVar.L1;
                    ddbVar.O0 = null;
                }
                vgbVar.W(ddbVar, true);
                CharSequence[] charSequenceArr = {vgbVar.d1.getText()};
                ArrayList Y = fg7.s1(i19).l5() ? nv6.d0(i19).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = fg7.s1(i19).l5() ? nv6.d0(i19).Y(new CharSequence[]{vgbVar.L1.C0}, true, true) : new ArrayList();
                ddb ddbVar2 = vgbVar.L1;
                ddbVar2.k = (TextUtils.equals(ddbVar2.C0, charSequenceArr[0]) && nv6.M(Y, Y2)) ? false : true;
                vgbVar.L1.C0 = new SpannableString(vgbVar.d1.getText());
                vgbVar.y();
                vgbVar.x();
                ddb ddbVar3 = vgbVar.L1;
                vgbVar.P1 = (ddbVar3 == null || !ddbVar3.K) ? 0 : 1;
                vgbVar.L1 = (ddb) vgbVar.I1.get(i18);
                vgbVar.N(0, 1);
                vgbVar.M(0, 1);
                vgbVar.e1.b.g3.O(false);
                vgbVar.d1.setText(vgbVar.L1.C0);
                break;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 23:
                g9c g9cVar = (g9c) this.c;
                int i20 = this.b;
                g9cVar.U0();
                g9cVar.X1 = i20;
                w8c.J0(g9cVar.W1);
                g9cVar.V0();
                break;
            case 24:
                Utilities.u(this.b + 1, (vhc[]) this.c);
                break;
            case 25:
                ((aoc) this.c).w.C0(this.b);
                break;
            case 26:
                vpc vpcVar = (vpc) this.c;
                int i21 = this.b;
                vpcVar.G.setSignalBarCount(i21);
                esc escVar = vpcVar.w;
                if (i21 <= 1) {
                    if (escVar.W != 3) {
                        escVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(escVar.I, or7.d4);
                        escVar.P = ofInt;
                        ofInt.addUpdateListener(new csc(escVar, b3));
                        escVar.P.setDuration(500L);
                        escVar.P.start();
                    }
                    vpcVar.G.c(true);
                    break;
                } else {
                    if (escVar.W != 2) {
                        escVar.W = 2;
                        escVar.c();
                        ValueAnimator valueAnimator = escVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            escVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(escVar.I, 0);
                        escVar.P = ofInt2;
                        ofInt2.addUpdateListener(new csc(escVar, null == true ? 1 : 0));
                        escVar.P.setDuration(500L);
                        escVar.P.start();
                    }
                    vpcVar.G.c(false);
                    break;
                }
            case 27:
                etc etcVar2 = (etc) this.c;
                int i22 = this.b;
                btc btcVar = etcVar2.a;
                if (etcVar2.q0) {
                    if (i22 == 0) {
                        String trim = btcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = btcVar.b;
                            btcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i23 = ChatActivityEnterView.X7;
                            chatActivityEnterView.N2(trim, null);
                            break;
                        }
                    } else if (i22 == 1) {
                        String trim2 = btcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = btcVar.b;
                            btcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i24 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.N2(trim2, new bw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i22 != 3) {
                        if (i22 != 4) {
                            if (i22 == 5) {
                                c cVar3 = btcVar.b;
                                if (btcVar.c == 2) {
                                    cVar3.e();
                                    ov1 ov1Var = cVar3.a.E3;
                                    if (ov1Var != null) {
                                        ov1Var.presentFragment(new vta());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF2 = etcVar2.g1;
                                float f = rectF2.left;
                                float f2 = rectF2.top;
                                float f3 = etcVar2.k1;
                                new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                                if (!btcVar.n.trim().isEmpty() && (etcVar = btcVar.h) != null) {
                                    c cVar4 = btcVar.b;
                                    vsc vscVar = new vsc(btcVar, b4);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF3 = new RectF();
                                        etcVar.l(rectF3);
                                        ctc ctcVar = new ctc(etcVar, etcVar.getContext(), b4);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF3.left + etcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF3.top + etcVar.getTop());
                                        ctcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(ctcVar, layoutParams);
                                        ctcVar.post(new wd7((Object) cVar4, (Object) ctcVar, (Object) new vr9((Object) etcVar, (byte) 18), (Object) vscVar, (Object) etcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (btcVar.h != null && btcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ue6.M0(2131744977, null));
                            boolean y = DictationAsr.y();
                            int i25 = y ? 0 : -1;
                            for (int i26 = 0; i26 < I.length; i26++) {
                                arrayList3.add(ho3.t(I[i26]));
                                if (!y && i25 < 0 && DictationAsr.A(I[i26])) {
                                    i25 = i26 + 1;
                                }
                            }
                            wsc wscVar = new wsc(btcVar, I, b4);
                            c cVar5 = btcVar.b;
                            etc etcVar3 = btcVar.h;
                            ArrayList x = btc.x(I, y, wscVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                rectF4.set(etcVar3.R);
                                if (!rectF4.isEmpty()) {
                                    ctc ctcVar2 = new ctc(etcVar3, etcVar3.getContext(), null == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF4.left + etcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF4.top + etcVar3.getTop());
                                    ctcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(ctcVar2, layoutParams2);
                                    ctcVar2.post(new qt(cVar5, ctcVar2, new l25(etcVar3), arrayList3, x, i25, wscVar));
                                    break;
                                }
                            }
                        }
                    } else if (btcVar.c == 3 && btcVar.h != null && btcVar.H != null) {
                        Log.d("VoiceLive", "review: back to the text before the style");
                        btcVar.n = btcVar.H;
                        btcVar.H = null;
                        btcVar.h.setStyleIcon(null);
                        btcVar.h.setStyleLabel(null);
                        btcVar.h.r(btcVar.n);
                        break;
                    }
                }
                break;
            case 28:
                fwc fwcVar = (fwc) this.c;
                int i27 = this.b;
                gl.d3(new ogc(fwcVar, i27, fwc.k(fwcVar.R, i27), b2));
                break;
            default:
                jxc jxcVar = (jxc) this.c;
                int i28 = this.b;
                if (jxcVar.r && !jxcVar.y && i28 == jxcVar.l0) {
                    jxcVar.postDelayed(jxcVar.m0, 500L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
