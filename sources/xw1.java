// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ xw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.W7;
        SharedPreferences.Editor edit = li7.s1(chatActivityEnterView.R).a4.edit();
        if (zk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (li7.s1(chatActivityEnterView.R).n4.M0.f && li7.s1(chatActivityEnterView.R).n4.L0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = li7.s1(chatActivityEnterView.R).Y1(djc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            am.U3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().t8 != null && zk0.e(chatActivityEnterView.getParentFragment().t8.birthday);
        ce ceVar = new ce(3, null, chatActivityEnterView.getContext());
        ceVar.r(200L);
        ceVar.setOnCancelListener(new pu0(chatActivityEnterView, xo0.l(chatActivityEnterView.R, null, new ex1(chatActivityEnterView, ceVar, i2, z, (byte) 0)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [bv, ye9] */
    /* JADX WARN: Type inference failed for: r0v187, types: [e02] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [bva] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r7v7, types: [org.telegram.tgnet.TLRPC$ChatFull] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        TLRPC.Peer peer;
        int i;
        int i2;
        byte b;
        ?? r17;
        ?? r16;
        boolean z;
        boolean z2;
        tz1 tz1Var;
        az1 az1Var;
        e02 e02Var;
        sd9 sd9Var;
        ca9 ca9Var;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        uvc uvcVar;
        byte b2 = this.a;
        byte b3 = 19;
        int i5 = 0;
        ?? r3 = 0;
        byte b4 = 1;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i6 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    kp3 kp3Var = chatActivityEnterView.j1;
                    if (kp3Var == null || !kp3Var.s()) {
                        kp3 kp3Var2 = chatActivityEnterView.j1;
                        if (kp3Var2 != null && kp3Var2.r()) {
                            az1 az1Var2 = chatActivityEnterView.F0;
                            if (az1Var2 != null) {
                                az1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        kp3 kp3Var3 = chatActivityEnterView.j1;
                        if (kp3Var3.p0 && kp3Var3.s()) {
                            kp3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.B2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                int i7 = ChatActivityEnterView.W7;
                jb jbVar = chatActivityEnterView.V;
                if ((jbVar == null || !jbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.Z0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                hw1 hw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.S7 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.T0()) {
                    if (chatActivityEnterView2.O3.i() > am.M(20.0f)) {
                        int E0 = chatActivityEnterView2.O3.E0();
                        int i9 = chatActivityEnterView2.O3.i();
                        if (i9 <= am.M(20.0f)) {
                            E0 += i9;
                        }
                        if (chatActivityEnterView2.X0) {
                            E0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (E0 < am.M(200.0f)) {
                            chatActivityEnterView2.v0 = new uw1(chatActivityEnterView2, (byte) 17);
                            chatActivityEnterView2.V();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.w() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        qy1 qy1Var = chatActivityEnterView2.r0;
                        if (qy1Var != null) {
                            qy1Var.e = false;
                            qy1Var.l(new zxa[0]);
                            break;
                        } else {
                            li7 s1 = li7.s1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.S7) {
                                peer = chatActivityEnterView2.O3.j();
                            } else {
                                li7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? N0 = li7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                                r14 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.w() != null && !chatActivityEnterView2.O3.w().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.w().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = ve2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.S7) {
                            } else {
                                hw1Var.getParentLayout().getOverlayContainerView();
                            }
                            qy1 qy1Var2 = new qy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer2, chatActivityEnterView2.O3.w(), new bf(chatActivityEnterView2, r14, s1, b3), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = qy1Var2;
                            qy1Var2.e = true;
                            qy1Var2.c = (short) 220;
                            qy1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i10 = -am.M(4.0f);
                            int[] iArr = new int[2];
                            if (!am.R1() || hw1Var == null) {
                                i = i10;
                            } else {
                                hw1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i10;
                            }
                            int E02 = chatActivityEnterView2.O3.E0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int i11 = chatActivityEnterView2.O3.i();
                            if (i11 <= am.M(20.0f)) {
                                E02 += i11;
                            }
                            if (chatActivityEnterView2.X0) {
                                E02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i10 << 1) + E02) - ((hw1Var == null || !hw1Var.isInBubbleMode()) ? am.m : 0)) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i10) - am.M(2.0f);
                            } else {
                                int i12 = (hw1Var == null || !hw1Var.isInBubbleMode()) ? am.m : 0;
                                chatActivityEnterView2.r0.p.getLayoutParams().height = ((E02 - i12) - am.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i12;
                            }
                            final qy1 qy1Var3 = chatActivityEnterView2.r0;
                            View view2 = qy1Var3.v;
                            ye9 ye9Var = qy1Var3.w;
                            TLRPC.Peer peer3 = qy1Var3.s;
                            mfa mfaVar = qy1Var3.p;
                            u76 u76Var = qy1Var3.u;
                            ArrayList arrayList = qy1Var3.A;
                            int size = arrayList.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj = arrayList.get(i13);
                                i13++;
                                ((zxa) obj).d();
                            }
                            arrayList.clear();
                            u76Var.setPivotX(am.M(8.0f));
                            u76Var.setPivotY(u76Var.getMeasuredHeight() - am.M(8.0f));
                            mfaVar.setPivotX(0.0f);
                            mfaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = qy1Var3.t.peers;
                            if (peer3 != null) {
                                int M = am.M(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                r16 = 2;
                                int i14 = 0;
                                while (i14 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i14).peer;
                                    View view3 = view2;
                                    ye9 ye9Var2 = ye9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i14++;
                                                view2 = view3;
                                                ye9Var = ye9Var2;
                                            }
                                        }
                                    }
                                    qy1Var3.x.g1(i14, (size2 - ((arrayList2.size() - 2) * M)) + am.M(7.0f) + ((i14 == arrayList2.size() + (-1) || ye9Var2.getMeasuredHeight() >= size2) ? 0 : ye9Var2.getMeasuredHeight() % M));
                                    if (ye9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                r17 = 3;
                                r16 = 2;
                            }
                            u76Var.setScaleX(0.25f);
                            u76Var.setScaleY(0.25f);
                            mfaVar.setAlpha(0.25f);
                            zxa zxaVar = new zxa(u76Var, zxa.q);
                            zxaVar.m = kq1.l(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            zxaVar.b(new av3() { // from class: kfa
                                @Override // av3
                                public final void a(zxa zxaVar2, float f4, float f5) {
                                    byte b6 = b5;
                                    qy1 qy1Var4 = qy1Var3;
                                    switch (b6) {
                                        case 0:
                                            qy1Var4.p.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            qy1Var4.p.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            zxa zxaVar2 = new zxa(u76Var, zxa.r);
                            zxaVar2.m = kq1.l(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            zxaVar2.b(new av3() { // from class: kfa
                                @Override // av3
                                public final void a(zxa zxaVar22, float f4, float f5) {
                                    byte b62 = b6;
                                    qy1 qy1Var4 = qy1Var3;
                                    switch (b62) {
                                        case 0:
                                            qy1Var4.p.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            qy1Var4.p.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            yu3 yu3Var = zxa.v;
                            zxa zxaVar3 = new zxa(u76Var, yu3Var);
                            zxaVar3.m = kq1.l(1.0f, 750.0f, 1.0f);
                            zxa zxaVar4 = new zxa(mfaVar, yu3Var);
                            zxaVar4.m = kq1.l(1.0f, 750.0f, 1.0f);
                            zxa[] zxaVarArr = new zxa[4];
                            zxaVarArr[0] = zxaVar;
                            zxaVarArr[1] = zxaVar2;
                            zxaVarArr[r16] = zxaVar3;
                            zxaVarArr[r17] = zxaVar4;
                            for (zxa zxaVar5 : Arrays.asList(zxaVarArr)) {
                                arrayList.add(zxaVar5);
                                zxaVar5.a(new g31(qy1Var3, zxaVar5, (byte) 6));
                                zxaVar5.h();
                            }
                            qy1 qy1Var4 = chatActivityEnterView2.r0;
                            chatActivityEnterView2.t0 = i;
                            chatActivityEnterView2.u0 = i2;
                            qy1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.q0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.s0 = new uw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.S7) {
                        chatActivityEnterView2.N0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.N0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                int i15 = ChatActivityEnterView.W7;
                hw1 hw1Var2 = chatActivityEnterView.E3;
                by1 by1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.a7 == null) {
                        chatActivityEnterView.b7 = true;
                        float f4 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.a7 = ofFloat;
                        ofFloat.addUpdateListener(new zn1(chatActivityEnterView, f4, b4));
                        chatActivityEnterView.a7.addListener(new v7(chatActivityEnterView, f4, (byte) 3));
                        chatActivityEnterView.a7.setDuration(180L);
                        chatActivityEnterView.a7.setInterpolator(r63.i);
                        chatActivityEnterView.a7.start();
                        break;
                    }
                } else {
                    jb jbVar2 = chatActivityEnterView.V;
                    if (jbVar2 == null || !jbVar2.f) {
                        if (by1Var.x) {
                            uz5 uz5Var = chatActivityEnterView.w7;
                            if (uz5Var != null) {
                                uz5Var.v();
                                chatActivityEnterView.w7 = null;
                                break;
                            } else {
                                az1 az1Var3 = chatActivityEnterView.F0;
                                if (az1Var3 != null && hw1Var2 != null) {
                                    az1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    uz5 uz5Var2 = new uz5(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, by1Var, false, false, true);
                                    uz5Var2.p0 = am.M(280.0f);
                                    hw1.F6(new h87(uz5Var2, chatActivityEnterView.F0), hw1Var2.h, true, true, true, true);
                                    uz5Var2.l0 = true;
                                    uz5Var2.p = new ek1(chatActivityEnterView, uz5Var2, (byte) 28);
                                    chatActivityEnterView.w7 = uz5Var2;
                                    uz5Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.B0) {
                            chatActivityEnterView.i2();
                            break;
                        } else if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 0) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                tz1 tz1Var2 = chatActivityEnterView.V0;
                                if (tz1Var2 != null) {
                                    tz1Var2.s(false);
                                }
                                az1 az1Var4 = chatActivityEnterView.F0;
                                if (az1Var4 != null) {
                                    az1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.o4) {
                                chatActivityEnterView.Z1(false, true, false, true);
                                chatActivityEnterView.a4 = true;
                                am.g3(new mx1(chatActivityEnterView, (byte) 4), 200L);
                                break;
                            } else {
                                chatActivityEnterView.o1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.h2(1, 0, true, true);
                            tz1 tz1Var3 = chatActivityEnterView.V0;
                            az1 az1Var5 = chatActivityEnterView.F0;
                            boolean z3 = az1Var5 != null && az1Var5.length() > 0;
                            if (hw1Var2 != null) {
                                xl5 xl5Var = hw1Var2.N1;
                                if (xl5Var != null) {
                                    if (xl5Var.W) {
                                        xl5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                hw1Var2.N1 = null;
                                if (z2) {
                                    z = true;
                                    tz1Var3.B(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            tz1Var3.B(z3, z);
                        }
                    }
                }
                break;
            case 4:
                int i16 = ChatActivityEnterView.W7;
                jb jbVar3 = chatActivityEnterView.V;
                if ((jbVar3 == null || !jbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.c2();
                    break;
                }
                break;
            case 5:
                int i17 = ChatActivityEnterView.W7;
                chatActivityEnterView.l1();
                break;
            case 6:
                int i18 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                break;
            case 7:
                int i19 = ChatActivityEnterView.W7;
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.o0();
                    break;
                }
                break;
            case 8:
                int i20 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 >= 0) {
                        zz1 C = chatActivityEnterView.C();
                        chatActivityEnterView.R2 = C;
                        a61 d = a61.d(chatActivityEnterView.R);
                        String str = chatActivityEnterView.Q2.link;
                        String str2 = C.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                        mx1 mx1Var = new mx1(chatActivityEnterView, (byte) 5);
                        TL_account.TL_businessChatLink c = d.c(str);
                        if (c != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c.title;
                            d.b(c, tL_inputBusinessChatLink, mx1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            am.D3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                    }
                }
                break;
            case 9:
                int i21 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (az1Var = chatActivityEnterView.F0) == null || !az1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                chatActivityEnterView.V0.s(true);
                                chatActivityEnterView.V0.z();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (tz1Var = chatActivityEnterView.V0) != null) {
                                tz1Var.O(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.O(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.Z1(!chatActivityEnterView.o4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 10:
                int i22 = ChatActivityEnterView.W7;
                nq0 nq0Var = chatActivityEnterView.m0;
                boolean z4 = nq0Var.w;
                nq0Var.setOpened(!z4);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.J0()) {
                    if (!z4) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.r1();
                            break;
                        } else {
                            am.g3(new mx1(chatActivityEnterView, (byte) 19), 275L);
                            chatActivityEnterView.M0(false);
                            break;
                        }
                    }
                } else {
                    yy1 yy1Var = chatActivityEnterView.n0;
                    if (z4) {
                        if (yy1Var != null) {
                            yy1Var.c();
                            break;
                        }
                    } else {
                        if (yy1Var == null) {
                            yy1 yy1Var2 = new yy1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.n0 = yy1Var2;
                            bv bvVar = yy1Var2.c;
                            chatActivityEnterView.getContext();
                            bvVar.setLayoutManager(new pa6());
                            ?? r0 = chatActivityEnterView.n0.c;
                            mq0 mq0Var = new mq0();
                            mq0Var.c = new ArrayList();
                            mq0Var.d = new ArrayList();
                            mq0Var.e = new ArrayList();
                            chatActivityEnterView.o0 = mq0Var;
                            r0.setAdapter(mq0Var);
                            chatActivityEnterView.n0.c.setOnItemClickListener(new zy1(chatActivityEnterView));
                            chatActivityEnterView.n0.c.setOnItemLongClickListener(new oy1(chatActivityEnterView));
                            chatActivityEnterView.n0.setClipToPadding(false);
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, b1f.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            vn6 vn6Var = chatActivityEnterView.z7;
                            if (vn6Var != null) {
                                chatActivityEnterView.o0.E(vn6Var);
                            }
                            chatActivityEnterView.s2();
                        }
                        yy1 yy1Var3 = chatActivityEnterView.n0;
                        if (yy1Var3.getVisibility() != 0) {
                            yy1Var3.setVisibility(0);
                            yy1Var3.c.z0(0);
                            yy1Var3.n = true;
                            yy1Var3.f = false;
                            break;
                        } else if (yy1Var3.f) {
                            yy1Var3.f = false;
                            yy1Var3.a();
                            yy1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 11:
                int i23 = ChatActivityEnterView.W7;
                az1 az1Var6 = chatActivityEnterView.F0;
                String obj2 = az1Var6 != null ? az1Var6.getText().toString() : "";
                int indexOf = obj2.indexOf(32);
                if (indexOf != -1 && indexOf != obj2.length() - 1) {
                    chatActivityEnterView.setFieldText(obj2.substring(0, indexOf + 1));
                    break;
                } else {
                    chatActivityEnterView.setFieldText("");
                    break;
                }
            case 12:
                int i24 = ChatActivityEnterView.W7;
                dc7 dc7Var = chatActivityEnterView.M0;
                if (dc7Var == null || dc7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.D1();
                        break;
                    }
                }
                break;
            case 13:
                int i25 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                break;
            case 14:
                int i26 = ChatActivityEnterView.W7;
                vy1 vy1Var = chatActivityEnterView.O0;
                if (vy1Var != null && vy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                ck.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new my1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 15:
                int i27 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                vy1 vy1Var2 = chatActivityEnterView3.O0;
                if (vy1Var2 != null && vy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                int i28 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                vy1 vy1Var3 = chatActivityEnterView4.O0;
                if (vy1Var3 != null && vy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                break;
            case 17:
                int i29 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.U7 == 3 && (e02Var = chatActivityEnterView.O3) != null) {
                    e02Var.l1();
                    break;
                }
                break;
            case 18:
                int i30 = ChatActivityEnterView.W7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (sd9Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || sd9Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (ca9Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.A1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        ca9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - am.M(3.0f);
                        chatActivityEnterView.A7 = SystemClock.uptimeMillis() + 380;
                        dy1 dy1Var = chatActivityEnterView.g2;
                        if (dy1Var != null) {
                            dy1Var.invalidate();
                        }
                        am.g3(new ek1(chatActivityEnterView, tL_document, (byte) 26), 100L);
                        try {
                            chatActivityEnterView.h1.performHapticFeedback(3, 2);
                        } catch (Exception unused4) {
                        }
                        l lVar = chatActivityEnterView.D2;
                        if (lVar != null) {
                            lVar.invalidate();
                        }
                        chatActivityEnterView.H5 = 0.0f;
                        chatActivityEnterView.G5 = 0.0f;
                        ValueAnimator valueAnimator = chatActivityEnterView.F5;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.F5 = ofFloat2;
                        ofFloat2.setDuration(160L);
                        chatActivityEnterView.F5.setInterpolator(r63.g);
                        chatActivityEnterView.F5.addUpdateListener(new yw1(chatActivityEnterView, r3 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        dwc dwcVar = chatActivityEnterView.r1;
                        if (dwcVar != null && (uvcVar = dwcVar.L) != null && uvcVar.R) {
                            uvcVar.R = false;
                            uvcVar.f0 = -1;
                            uvcVar.invalidate();
                        }
                        sd9 sd9Var2 = chatActivityEnterView.i1;
                        py1 py1Var = new py1(chatActivityEnterView);
                        RectF rectF = sd9Var2.f0;
                        s3b s3bVar = sd9Var2.I0;
                        if (sd9Var2.S0 == null && !sd9Var2.W0) {
                            int width2 = sd9Var2.getWidth();
                            int height2 = sd9Var2.getHeight();
                            if (!sd9Var2.d0 || width2 <= 0 || height2 <= 0) {
                                py1Var.a();
                                break;
                            } else {
                                sd9Var2.setPlaying(false);
                                sd9Var2.p0 = false;
                                sd9Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f5 = width2;
                                    rectF.set(0.0f, 0.0f, f5, height2);
                                    sd9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i31 = width2;
                                    int i32 = height2;
                                    sd9Var2.Z0 = sd9Var2.f();
                                    sd9Var2.Y0 = width < f5 / 2.0f;
                                    int max = Math.max(1, Math.round(am.p * 0.75f));
                                    int i33 = 0;
                                    for (int i34 = 0; i34 < i32; i34 += max) {
                                        for (int i35 = 0; i35 < i31; i35 += max) {
                                            int i36 = iArr4[(i34 * i31) + i35];
                                            if ((i36 >>> 24) > 60) {
                                                if (sd9Var2.e(i36)) {
                                                    i33++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f6 = i33 > 1100 ? 1100.0f / i33 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    s3bVar.a();
                                    s3bVar.T = 0.0f;
                                    s3bVar.S = 0.0f;
                                    s3bVar.e(sd9Var2.Z0);
                                    s3bVar.b = s3b.l(jwb.w0(jwb.Pe, sd9Var2.a), sd9Var2.Z0);
                                    float f7 = am.p;
                                    int i37 = 0;
                                    int i38 = 0;
                                    int i39 = 0;
                                    while (i37 < i32) {
                                        int i40 = 0;
                                        while (i40 < i31) {
                                            int i41 = iArr4[(i37 * i31) + i40];
                                            int i42 = i31;
                                            int i43 = i32;
                                            if ((i41 >>> 24) > 60) {
                                                i39++;
                                                int i44 = i39 * 7;
                                                if (sd9.c(i44 + 3) <= (sd9Var2.e(i41) ? f6 : min)) {
                                                    float f8 = sd9Var2.Y0 ? i40 / f5 : 1.0f - (i40 / f5);
                                                    float c2 = (((sd9.c(i44 + 13) * 0.04f) + (0.42f * f8)) * 760.0f) / 1000.0f;
                                                    float c3 = sd9.c(i44 + 11);
                                                    float c4 = sd9.c(i44 + 12);
                                                    float f9 = c3 - 0.5f;
                                                    f2 = f6;
                                                    float f10 = max;
                                                    i3 = max;
                                                    float f11 = (f9 * f10) + i40;
                                                    float f12 = i37;
                                                    i4 = i37;
                                                    float f13 = c4 - 0.5f;
                                                    float f14 = (f13 * f10) + f12;
                                                    f3 = min;
                                                    float i45 = kq1.i(c3, 0.25f, 0.25f, width - f11, f11);
                                                    f = height;
                                                    sd9Var2.I0.j(f11, f14, i45, Math.min(f14, f) - (((sd9.c(i44 + 14) * 9.0f) + 3.0f) * f7), j10.x(f13, 4.0f, f7, width), j10.x(f9, 4.0f, f7, f), gwb.z(f8, 0.3f, 0.8f, (sd9.c(i44 + 15) * 0.2f) + 0.45f), c2);
                                                    i38++;
                                                    i40 += i3;
                                                    height = f;
                                                    min = f3;
                                                    i31 = i42;
                                                    i32 = i43;
                                                    f6 = f2;
                                                    max = i3;
                                                    i37 = i4;
                                                }
                                            }
                                            f = height;
                                            i3 = max;
                                            i4 = i37;
                                            f2 = f6;
                                            f3 = min;
                                            i40 += i3;
                                            height = f;
                                            min = f3;
                                            i31 = i42;
                                            i32 = i43;
                                            f6 = f2;
                                            max = i3;
                                            i37 = i4;
                                        }
                                        i37 += max;
                                        i32 = i32;
                                    }
                                    sd9Var2.S0 = createBitmap;
                                    sd9Var2.T0 = i38;
                                    sd9Var2.V0 = py1Var;
                                    sd9Var2.U0 = SystemClock.uptimeMillis();
                                    sd9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    py1Var.a();
                                    return;
                                }
                            }
                        }
                    }
                }
                break;
            case 19:
                int i46 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.s(false);
                    az1 az1Var7 = chatActivityEnterView.F0;
                    if (az1Var7 != null) {
                        az1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (!chatActivityEnterView.T0() || chatActivityEnterView.U2 != 1) {
                        chatActivityEnterView.h2(1, 1, true, true);
                    } else if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 1) {
                        chatActivityEnterView.h2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    az1 az1Var8 = chatActivityEnterView.F0;
                    if (az1Var8 != null) {
                        az1Var8.requestFocus();
                    }
                    chatActivityEnterView.n1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, false, false, true);
                    break;
                }
                break;
            case 20:
                int i47 = ChatActivityEnterView.W7;
                e02 e02Var3 = chatActivityEnterView.O3;
                if (e02Var3 != null && !e02Var3.e()) {
                    ?? r02 = chatActivityEnterView.O3;
                    j02 j02Var = chatActivityEnterView.G0;
                    r02.e1(j02Var, ((kua) j02Var.c).getText(), true);
                    break;
                }
                break;
            case 21:
                a(view);
                break;
            default:
                int i48 = ChatActivityEnterView.W7;
                chatActivityEnterView.v0();
                break;
        }
    }
}
