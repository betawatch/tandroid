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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        mh8 mh8Var;
        int i;
        ctc ctcVar;
        byte b = 6;
        byte b2 = 2;
        int i2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ((qn1) this.c).a(this.b);
                break;
            case 1:
                mn0 mn0Var = (mn0) this.c;
                int i3 = this.b;
                gq7 gq7Var = (gq7) mn0Var.c;
                gq7Var.K0(i3, true);
                if (i3 == 0) {
                    gq7Var.J0();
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
                ((yu7) this.c).a(Integer.valueOf(this.b));
                break;
            case 4:
                ((vx7) this.c).A0(this.b);
                break;
            case 5:
                int i5 = this.b;
                xn5 xn5Var = (xn5) this.c;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bgc.h(i5).n);
                xn5Var.getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                break;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i6 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i7 = i6 + 1;
                if (i7 < 6 && (mh8Var = photoViewer.f0) != null) {
                    mh8Var.invalidate();
                    gl.e3(new zh7(photoViewer, i7, b), 100L);
                    break;
                }
                break;
            case 7:
                bi8 bi8Var = (bi8) this.c;
                int i8 = this.b;
                zg8 zg8Var = bi8Var.a;
                TextView textView = zg8Var.e;
                sb sbVar = zg8Var.h;
                RadialProgressView radialProgressView = zg8Var.n;
                TextView textView2 = zg8Var.d;
                textView.setVisibility(8);
                zg8Var.f.setVisibility(8);
                LinearLayout linearLayout = zg8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new ai8(bi8Var, null == true ? 1 : 0));
                }
                if (sbVar.getAlpha() == 1.0f) {
                    sbVar.animate().cancel();
                    sbVar.animate().alpha(0.0f).setDuration(150L).setListener(new ai8(bi8Var, b3));
                }
                if (i8 != 2) {
                    if (i8 != 5) {
                        if (i8 != 150) {
                            if (i8 == 100) {
                                textView2.setText(ve6.M0(2131742381, null));
                                break;
                            } else if (i8 != 101) {
                            }
                        }
                        textView2.setText(ve6.M0(2131742382, null));
                        textView.setText(ve6.M0(2131742380, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new xu7(bi8Var, (byte) 17));
                        break;
                    } else {
                        textView2.setText(ve6.M0(2131742384, null));
                        break;
                    }
                } else {
                    textView2.setText(ve6.M0(2131742383, null));
                    break;
                }
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i9 = this.b;
                RectF rectF = ProfileActivity.Z6;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ve6.M0(2131746366, null);
                alertDialog$Builder.a.U = ve6.M0(2131746367, null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new vg((Object) profileActivity, i9, (byte) 19));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            case 9:
                nw8 nw8Var = (nw8) this.c;
                int i10 = this.b;
                nw8Var.h.e.getNotificationCenter().n(nw8Var.h.e, nr7.s1);
                ProfileActivity profileActivity2 = nw8Var.h.e;
                if (i10 == 2) {
                    profileActivity2.getMessagesController().v4(0L, "PREMIUM_GRACE");
                    y01.u(nw8Var.getContext(), nw8Var.h.e.getMessagesController().l4.x2.f);
                } else {
                    profileActivity2.getMessagesController().v4(0L, i10 == 0 ? "VALIDATE_PHONE_NUMBER" : "VALIDATE_PASSWORD");
                }
                nw8Var.h.e.getNotificationCenter().b(nw8Var.h.e, nr7.s1);
                nw8Var.h.e.Y3(false, false);
                break;
            case 10:
                h29 h29Var = (h29) this.c;
                int i11 = this.b;
                gl.u1(h29Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = h29Var.a;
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
                q69 q69Var = (q69) this.c;
                int i12 = this.b;
                q69Var.W0 = false;
                if (q69Var.X0) {
                    q69Var.x(true);
                    break;
                } else {
                    q69Var.b1 = i12;
                    q69Var.D();
                    q69Var.s();
                    break;
                }
            case 13:
                y99 y99Var = (y99) this.c;
                int i13 = this.b;
                t96 t96Var = y99Var.e;
                try {
                    if (t96Var.getLayout().getLineForOffset(i13) == 0) {
                        t96Var.getEditableText().insert(i13, "\n");
                        break;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
                break;
            case 14:
                wj9 wj9Var = (wj9) this.c;
                int i14 = this.b;
                zj9 zj9Var = wj9Var.f;
                if (wj9Var.c && zj9Var.F != null && zj9Var.a != null) {
                    wj9Var.d = true;
                    wj9Var.a.n(false);
                    try {
                        wj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    xj9 xj9Var = zj9Var.F;
                    xk0 xk0Var = zj9Var.a;
                    hn9 hn9Var = ((zm9) xj9Var).a;
                    hn9Var.q3(false);
                    hn9Var.p3.F(new en9(hn9Var, xk0Var, i14), wj9Var);
                    break;
                }
                break;
            case 15:
                ss9 ss9Var = (ss9) this.c;
                int i15 = this.b;
                ct9 ct9Var = ss9Var.N;
                if (ct9Var != null && ct9Var.s != (i = ((i15 % 360) + 360) % 360)) {
                    ct9Var.s = i;
                    ct9Var.v();
                    break;
                }
                break;
            case 16:
                int i16 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i16 == 1) {
                        nr7.e().k(nr7.S4, 1, ve6.M0(2131743480, null));
                    } else if (i16 == 2) {
                        nr7.f(k5Var.a).k(nr7.l5, 6);
                    }
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 17:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.q0();
                ufa ufaVar = sessionsActivity.a;
                if (ufaVar != null) {
                    ufaVar.f();
                    break;
                }
                break;
            case 18:
                ConnectionsManager.getInstance(((i2b) this.c).a).cancelRequest(this.b, true);
                break;
            case 19:
                l8b l8bVar = (l8b) this.c;
                nr7.f(this.b).k(nr7.t3, Boolean.FALSE);
                l8bVar.i();
                break;
            case 20:
                dbb dbbVar = (dbb) this.c;
                int i17 = this.b;
                ArrayList arrayList = dbbVar.g;
                dbbVar.u(arrayList);
                vz0 vz0Var = dbbVar.J;
                Collections.sort(arrayList, vz0Var);
                ArrayList arrayList2 = dbbVar.h;
                dbbVar.u(arrayList2);
                Collections.sort(arrayList2, vz0Var);
                nr7.f(i17).k(nr7.y5, new Object[0]);
                break;
            case 21:
                ugb ugbVar = (ugb) this.c;
                int i18 = this.b;
                int i19 = ugbVar.c;
                ugbVar.k();
                ugbVar.Y1 = false;
                cdb cdbVar = ugbVar.L1;
                File file = cdbVar.O0;
                if (file != null) {
                    file.delete();
                    cdbVar = ugbVar.L1;
                    cdbVar.O0 = null;
                }
                ugbVar.W(cdbVar, true);
                CharSequence[] charSequenceArr = {ugbVar.d1.getText()};
                ArrayList Y = fg7.s1(i19).l5() ? ov6.d0(i19).Y(charSequenceArr, true, true) : new ArrayList();
                ArrayList Y2 = fg7.s1(i19).l5() ? ov6.d0(i19).Y(new CharSequence[]{ugbVar.L1.C0}, true, true) : new ArrayList();
                cdb cdbVar2 = ugbVar.L1;
                cdbVar2.k = (TextUtils.equals(cdbVar2.C0, charSequenceArr[0]) && ov6.M(Y, Y2)) ? false : true;
                ugbVar.L1.C0 = new SpannableString(ugbVar.d1.getText());
                ugbVar.y();
                ugbVar.x();
                cdb cdbVar3 = ugbVar.L1;
                ugbVar.P1 = (cdbVar3 == null || !cdbVar3.K) ? 0 : 1;
                ugbVar.L1 = (cdb) ugbVar.I1.get(i18);
                ugbVar.N(0, 1);
                ugbVar.M(0, 1);
                ugbVar.e1.b.g3.O(false);
                ugbVar.d1.setText(ugbVar.L1.C0);
                break;
            case 22:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                break;
            case 23:
                e9c e9cVar = (e9c) this.c;
                int i20 = this.b;
                e9cVar.U0();
                e9cVar.X1 = i20;
                u8c.J0(e9cVar.W1);
                e9cVar.V0();
                break;
            case 24:
                Utilities.u(this.b + 1, (shc[]) this.c);
                break;
            case 25:
                ((wnc) this.c).w.C0(this.b);
                break;
            case 26:
                spc spcVar = (spc) this.c;
                int i21 = this.b;
                spcVar.G.setSignalBarCount(i21);
                csc cscVar = spcVar.w;
                if (i21 <= 1) {
                    if (cscVar.W != 3) {
                        cscVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(cscVar.I, nr7.d4);
                        cscVar.P = ofInt;
                        ofInt.addUpdateListener(new asc(cscVar, b2));
                        cscVar.P.setDuration(500L);
                        cscVar.P.start();
                    }
                    spcVar.G.c(true);
                    break;
                } else {
                    if (cscVar.W != 2) {
                        cscVar.W = 2;
                        cscVar.c();
                        ValueAnimator valueAnimator = cscVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            cscVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(cscVar.I, 0);
                        cscVar.P = ofInt2;
                        ofInt2.addUpdateListener(new asc(cscVar, null == true ? 1 : 0));
                        cscVar.P.setDuration(500L);
                        cscVar.P.start();
                    }
                    spcVar.G.c(false);
                    break;
                }
            case 27:
                ctc ctcVar2 = (ctc) this.c;
                int i22 = this.b;
                zsc zscVar = ctcVar2.a;
                if (ctcVar2.q0) {
                    if (i22 == 0) {
                        String trim = zscVar.n.trim();
                        if (!trim.isEmpty()) {
                            Log.d("VoiceLive", "Edit: " + trim.length() + " chars → field");
                            c cVar = zscVar.b;
                            zscVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i23 = ChatActivityEnterView.X7;
                            chatActivityEnterView.M2(trim, null);
                            break;
                        }
                    } else if (i22 == 1) {
                        String trim2 = zscVar.n.trim();
                        if (!trim2.isEmpty()) {
                            Log.d("VoiceLive", "Send: " + trim2.length() + " chars as text");
                            c cVar2 = zscVar.b;
                            zscVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i24 = ChatActivityEnterView.X7;
                            chatActivityEnterView2.M2(trim2, new bw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i22 != 3) {
                        if (i22 != 4) {
                            if (i22 == 5) {
                                c cVar3 = zscVar.b;
                                if (zscVar.c == 2) {
                                    cVar3.e();
                                    ov1 ov1Var = cVar3.a.E3;
                                    if (ov1Var != null) {
                                        ov1Var.presentFragment(new uta());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF2 = ctcVar2.g1;
                                float f = rectF2.left;
                                float f2 = rectF2.top;
                                float f3 = ctcVar2.k1;
                                new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                                if (!zscVar.n.trim().isEmpty() && (ctcVar = zscVar.h) != null) {
                                    c cVar4 = zscVar.b;
                                    tsc tscVar = new tsc(zscVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF3 = new RectF();
                                        ctcVar.l(rectF3);
                                        atc atcVar = new atc(ctcVar, ctcVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF3.left + ctcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF3.top + ctcVar.getTop());
                                        atcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(atcVar, layoutParams);
                                        atcVar.post(new wd7((Object) cVar4, (Object) atcVar, (Object) new tr9((Object) ctcVar, (byte) 18), (Object) tscVar, (Object) ctcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (zscVar.h != null && zscVar.c == 2) {
                            String[] I = DictationAsr.I();
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(ve6.M0(2131744982, null));
                            boolean y = DictationAsr.y();
                            int i25 = y ? 0 : -1;
                            for (int i26 = 0; i26 < I.length; i26++) {
                                arrayList3.add(io3.t(I[i26]));
                                if (!y && i25 < 0 && DictationAsr.A(I[i26])) {
                                    i25 = i26 + 1;
                                }
                            }
                            usc uscVar = new usc(zscVar, I, b3);
                            c cVar5 = zscVar.b;
                            ctc ctcVar3 = zscVar.h;
                            ArrayList x = zsc.x(I, y, uscVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF4 = new RectF();
                                rectF4.set(ctcVar3.R);
                                if (!rectF4.isEmpty()) {
                                    atc atcVar2 = new atc(ctcVar3, ctcVar3.getContext(), null == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF4.width(), (int) rectF4.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF4.left + ctcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF4.top + ctcVar3.getTop());
                                    atcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(atcVar2, layoutParams2);
                                    atcVar2.post(new qt(cVar5, atcVar2, new m25(ctcVar3), arrayList3, x, i25, uscVar));
                                    break;
                                }
                            }
                        }
                    } else if (zscVar.c == 3 && zscVar.h != null && zscVar.H != null) {
                        Log.d("VoiceLive", "review: back to the text before the style");
                        zscVar.n = zscVar.H;
                        zscVar.H = null;
                        zscVar.h.setStyleIcon(null);
                        zscVar.h.setStyleLabel(null);
                        zscVar.h.r(zscVar.n);
                        break;
                    }
                }
                break;
            case 28:
                ewc ewcVar = (ewc) this.c;
                int i27 = this.b;
                gl.d3(new uuc(ewcVar, i27, ewc.k(ewcVar.R, i27), b2));
                break;
            default:
                ixc ixcVar = (ixc) this.c;
                int i28 = this.b;
                if (ixcVar.r && !ixcVar.y && i28 == ixcVar.l0) {
                    ixcVar.postDelayed(ixcVar.m0, 500L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
