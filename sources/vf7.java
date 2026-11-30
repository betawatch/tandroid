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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vf7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        af8 af8Var;
        int i;
        pqc pqcVar;
        byte b = 2;
        int i2 = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((en1) this.c).a(this.b);
                break;
            case 1:
                ((zn7) this.c).F0(this.b);
                break;
            case 2:
                bn0 bn0Var = (bn0) this.c;
                int i3 = this.b;
                zn7 zn7Var = (zn7) bn0Var.c;
                zn7Var.B0(i3, true);
                if (i3 == 0) {
                    zn7Var.A0();
                    break;
                }
                break;
            case 3:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i4 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i4);
                break;
            case 4:
                ((ms7) this.c).a(Integer.valueOf(this.b));
                break;
            case 5:
                ((kv7) this.c).G0(this.b);
                break;
            case 6:
                int i5 = this.b;
                vl5 vl5Var = (vl5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", pdc.h(i5).n);
                vl5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.d9;
                int i7 = i6 + 1;
                if (i7 < 6 && (af8Var = photoViewer.f0) != null) {
                    af8Var.invalidate();
                    gl.e3(new vf7((Object) photoViewer, i7, (byte) 7), 100L);
                    break;
                }
                break;
            case 8:
                pf8 pf8Var = (pf8) this.c;
                int i8 = this.b;
                ne8 ne8Var = pf8Var.a;
                TextView textView = ne8Var.e;
                sb sbVar = ne8Var.h;
                RadialProgressView radialProgressView = ne8Var.n;
                TextView textView2 = ne8Var.d;
                textView.setVisibility(8);
                ne8Var.f.setVisibility(8);
                LinearLayout linearLayout = ne8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new of8(pf8Var, null == true ? 1 : 0));
                }
                if (sbVar.getAlpha() == 1.0f) {
                    sbVar.animate().cancel();
                    sbVar.animate().alpha(0.0f).setDuration(150L).setListener(new of8(pf8Var, b2));
                }
                if (i8 != 2) {
                    if (i8 != 5) {
                        if (i8 != 150) {
                            if (i8 == 100) {
                                textView2.setText(sc6.M0(2131742454, null));
                                break;
                            } else if (i8 != 101) {
                            }
                        }
                        textView2.setText(sc6.M0(2131742455, null));
                        textView.setText(sc6.M0(2131742453, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new ls7(pf8Var, (byte) 17));
                        break;
                    } else {
                        textView2.setText(sc6.M0(2131742457, null));
                        break;
                    }
                } else {
                    textView2.setText(sc6.M0(2131742456, null));
                    break;
                }
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131746366, null);
                alertDialog$Builder.a.U = sc6.M0(2131746367, null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new vg((Object) profileActivity, i9, (byte) 19));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 10:
                bu8 bu8Var = (bu8) this.c;
                int i10 = this.b;
                bu8Var.h.e.getNotificationCenter().n(bu8Var.h.e, ep7.s1);
                ProfileActivity profileActivity2 = bu8Var.h.e;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    n01.u(bu8Var.getContext(), bu8Var.h.e.getMessagesController().l4.w2.f);
                } else {
                    profileActivity2.getMessagesController().v4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                bu8Var.h.e.getNotificationCenter().b(bu8Var.h.e, ep7.s1);
                bu8Var.h.e.Y3(false, false);
                break;
            case 11:
                vz8 vz8Var = (vz8) this.c;
                int i11 = this.b;
                gl.u1(vz8Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = vz8Var.a;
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
            case 12:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                break;
            case 13:
                i49 i49Var = (i49) this.c;
                int i12 = this.b;
                i49Var.W0 = false;
                if (i49Var.X0) {
                    i49Var.x(true);
                    break;
                } else {
                    i49Var.b1 = i12;
                    i49Var.D();
                    i49Var.s();
                    break;
                }
            case 14:
                q79 q79Var = (q79) this.c;
                int i13 = this.b;
                s76 s76Var = q79Var.e;
                try {
                    if (s76Var.getLayout().getLineForOffset(i13) == 0) {
                        s76Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
            case 15:
                mh9 mh9Var = (mh9) this.c;
                int i14 = this.b;
                ph9 ph9Var = mh9Var.f;
                if (mh9Var.c && ph9Var.F != null && ph9Var.a != null) {
                    mh9Var.d = true;
                    mh9Var.a.m(false);
                    try {
                        mh9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    nh9 nh9Var = ph9Var.F;
                    mk0 mk0Var = ph9Var.a;
                    xk9 xk9Var = ((pk9) nh9Var).a;
                    xk9Var.n3(false);
                    xk9Var.p3.S(new uk9(xk9Var, mk0Var, i14), mh9Var);
                    break;
                }
                break;
            case 16:
                hq9 hq9Var = (hq9) this.c;
                int i15 = this.b;
                rq9 rq9Var = hq9Var.N;
                if (rq9Var != null && rq9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    rq9Var.s = i;
                    rq9Var.v();
                    break;
                }
                break;
            case 17:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        ep7.e().k(ep7.S4, 1, sc6.M0(2131743480, null));
                    } else if (i16 == 2) {
                        ep7.f(k5Var.a).k(ep7.l5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 18:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.p0();
                kda kdaVar = sessionsActivity.a;
                if (kdaVar != null) {
                    kdaVar.f();
                    break;
                }
                break;
            case 19:
                ConnectionsManager.getInstance(((wza) this.c).a).cancelRequest(this.b, true);
                break;
            case 20:
                a6b a6bVar = (a6b) this.c;
                ep7.f(this.b).k(ep7.u3, Boolean.FALSE);
                a6bVar.i();
                break;
            case 21:
                s8b s8bVar = (s8b) this.c;
                int i17 = this.b;
                ArrayList arrayList = s8bVar.g;
                s8bVar.u(arrayList);
                kz0 kz0Var = s8bVar.J;
                Collections.sort(arrayList, kz0Var);
                ArrayList arrayList2 = s8bVar.h;
                s8bVar.u(arrayList2);
                Collections.sort(arrayList2, kz0Var);
                ep7.f(i17).k(ep7.y5, new Object[0]);
                break;
            case 22:
                jeb jebVar = (jeb) this.c;
                int i18 = this.b;
                int i19 = jebVar.c;
                jebVar.k();
                jebVar.Y1 = false;
                rab rabVar = jebVar.L1;
                File file = rabVar.O0;
                if (file != null) {
                    file.delete();
                    rabVar = jebVar.L1;
                    rabVar.O0 = null;
                }
                jebVar.W(rabVar, true);
                CharSequence[] charSequenceArr = {jebVar.d1.getText()};
                ArrayList Y = ce7.s1(i19).l5() ? ot6.d0(i19).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = ce7.s1(i19).l5() ? ot6.d0(i19).Y(new CharSequence[]{jebVar.L1.C0}, true, true) : new ArrayList();
                rab rabVar2 = jebVar.L1;
                rabVar2.k = (TextUtils.equals(rabVar2.C0, charSequenceArr[0]) && ot6.M(Y, Y2)) ? false : true;
                jebVar.L1.C0 = new SpannableString(jebVar.d1.getText());
                jebVar.y();
                jebVar.x();
                rab rabVar3 = jebVar.L1;
                jebVar.P1 = (rabVar3 == null || !rabVar3.K) ? 0 : 1;
                jebVar.L1 = (rab) jebVar.I1.get(i18);
                jebVar.N(0, 1);
                jebVar.M(0, 1);
                jebVar.e1.b.g3.O(false);
                jebVar.d1.setText(jebVar.L1.C0);
                break;
            case 23:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 24:
                s6c s6cVar = (s6c) this.c;
                int i20 = this.b;
                s6cVar.a1();
                s6cVar.b2 = i20;
                i6c.P0(s6cVar.a2);
                s6cVar.b1();
                break;
            case 25:
                Utilities.u(this.b + 1, (gfc[]) this.c);
                break;
            case 26:
                ((llc) this.c).w.B0(this.b);
                break;
            case 27:
                enc encVar = (enc) this.c;
                int i21 = this.b;
                encVar.G.setSignalBarCount(i21);
                ppc ppcVar = encVar.w;
                if (i21 <= 1) {
                    if (ppcVar.W != 3) {
                        ppcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(ppcVar.I, ep7.d4);
                        ppcVar.P = ofInt;
                        ofInt.addUpdateListener(new npc(ppcVar, b));
                        ppcVar.P.setDuration(500L);
                        ppcVar.P.start();
                    }
                    encVar.G.c(true);
                    break;
                } else {
                    if (ppcVar.W != 2) {
                        ppcVar.W = 2;
                        ppcVar.c();
                        ValueAnimator valueAnimator = ppcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            ppcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(ppcVar.I, 0);
                        ppcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new npc(ppcVar, null == true ? 1 : 0));
                        ppcVar.P.setDuration(500L);
                        ppcVar.P.start();
                    }
                    encVar.G.c(false);
                    break;
                }
            case 28:
                pqc pqcVar2 = (pqc) this.c;
                int i22 = this.b;
                mqc mqcVar = pqcVar2.a;
                if (pqcVar2.q0) {
                    if (i22 == 0) {
                        String trim = mqcVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = mqcVar.b;
                            mqcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i23 = ChatActivityEnterView.X7;
                            chatActivityEnterView.N2(trim, null);
                            break;
                        }
                    } else if (i22 == 1) {
                        String trim2 = mqcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = mqcVar.b;
                            mqcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i24 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.N2(trim2, new pv1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i22 != 3) {
                        if (i22 != 4) {
                            if (i22 == 5) {
                                c cVar3 = mqcVar.b;
                                if (mqcVar.c == 2) {
                                    cVar3.e();
                                    cv1 cv1Var = cVar3.a.E3;
                                    if (cv1Var != null) {
                                        cv1Var.presentFragment(new ira());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF2 = pqcVar2.g1;
                                float f = rectF2.left;
                                float f2 = rectF2.top;
                                float f3 = pqcVar2.k1;
                                new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                                if (!mqcVar.n.trim().isEmpty() && (pqcVar = mqcVar.h) != null) {
                                    c cVar4 = mqcVar.b;
                                    gqc gqcVar = new gqc(mqcVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF3 = new RectF();
                                        pqcVar.l(rectF3);
                                        nqc nqcVar = new nqc(pqcVar, pqcVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF3.left + pqcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF3.top + pqcVar.getTop());
                                        nqcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(nqcVar, layoutParams);
                                        nqcVar.post(new tb7((Object) cVar4, (Object) nqcVar, (Object) new kp9((Object) pqcVar, (byte) 18), (Object) gqcVar, (Object) pqcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (mqcVar.h != null && mqcVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(sc6.M0(2131744982, null));
                            boolean y = DictationAsr.y();
                            int i25 = y ? 0 : -1;
                            for (int i26 = 0; i26 < I.length; i26++) {
                                arrayList3.add(ln3.t(I[i26]));
                                if (!y && i25 < 0 && DictationAsr.A(I[i26])) {
                                    i25 = i26 + 1;
                                }
                            }
                            hqc hqcVar = new hqc(mqcVar, I, b2);
                            c cVar5 = mqcVar.b;
                            pqc pqcVar3 = mqcVar.h;
                            ArrayList x = mqc.x(I, y, hqcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                rectF4.set(pqcVar3.R);
                                if (!rectF4.isEmpty()) {
                                    nqc nqcVar2 = new nqc(pqcVar3, pqcVar3.getContext(), null == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF4.left + pqcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF4.top + pqcVar3.getTop());
                                    nqcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(nqcVar2, layoutParams2);
                                    nqcVar2.post(new rt(cVar5, nqcVar2, new t05(pqcVar3), arrayList3, x, i25, hqcVar));
                                    break;
                                }
                            }
                        }
                    } else if (mqcVar.c == 3 && mqcVar.h != null && mqcVar.H != null) {
                        Log.d("VoiceLive", "review: back to the text before the style");
                        mqcVar.n = mqcVar.H;
                        mqcVar.H = null;
                        mqcVar.h.setStyleIcon(null);
                        mqcVar.h.setStyleLabel(null);
                        mqcVar.h.r(mqcVar.n);
                        break;
                    }
                }
                break;
            default:
                qtc qtcVar = (qtc) this.c;
                int i27 = this.b;
                gl.d3(new gsc(qtcVar, i27, qtc.k(qtcVar.R, i27), b));
                break;
        }
    }

    public /* synthetic */ vf7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
