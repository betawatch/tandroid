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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ww1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.W7;
        SharedPreferences.Editor edit = qh7.s1(chatActivityEnterView.R).a4.edit();
        if (tk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (qh7.s1(chatActivityEnterView.R).n4.N0.f && qh7.s1(chatActivityEnterView.R).n4.M0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = qh7.s1(chatActivityEnterView.R).Y1(uic.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            ul.T3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().t8 != null && tk0.e(chatActivityEnterView.getParentFragment().t8.birthday);
        wd wdVar = new wd(3, null, chatActivityEnterView.getContext());
        wdVar.t(200L);
        wdVar.setOnCancelListener(new ku0(chatActivityEnterView, ro0.l(chatActivityEnterView.R, null, new dx1(chatActivityEnterView, wdVar, i2, z)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [ce9, xu] */
    /* JADX WARN: Type inference failed for: r0v187, types: [e02] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [kua] */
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
        wc9 wc9Var;
        g99 g99Var;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        kvc kvcVar;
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
                    ip3 ip3Var = chatActivityEnterView.j1;
                    if (ip3Var == null || !ip3Var.s()) {
                        ip3 ip3Var2 = chatActivityEnterView.j1;
                        if (ip3Var2 != null && ip3Var2.r()) {
                            az1 az1Var2 = chatActivityEnterView.F0;
                            if (az1Var2 != null) {
                                az1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        ip3 ip3Var3 = chatActivityEnterView.j1;
                        if (ip3Var3.p0 && ip3Var3.s()) {
                            ip3Var3.v();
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
                    chatActivityEnterView.O3.Y0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                gw1 gw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.S7 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.T0()) {
                    if (chatActivityEnterView2.O3.i() > ul.M(20.0f)) {
                        int I0 = chatActivityEnterView2.O3.I0();
                        int i9 = chatActivityEnterView2.O3.i();
                        if (i9 <= ul.M(20.0f)) {
                            I0 += i9;
                        }
                        if (chatActivityEnterView2.X0) {
                            I0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (I0 < ul.M(200.0f)) {
                            chatActivityEnterView2.v0 = new tw1(chatActivityEnterView2, (byte) 17);
                            chatActivityEnterView2.V();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.w() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        py1 py1Var = chatActivityEnterView2.r0;
                        if (py1Var != null) {
                            py1Var.e = false;
                            py1Var.l(new jxa[0]);
                            break;
                        } else {
                            qh7 s1 = qh7.s1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.S7) {
                                peer = chatActivityEnterView2.O3.j();
                            } else {
                                qh7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? N0 = qh7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                                r14 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.w() != null && !chatActivityEnterView2.O3.w().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.w().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = se2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.S7) {
                            } else {
                                gw1Var.getParentLayout().getOverlayContainerView();
                            }
                            py1 py1Var2 = new py1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer2, chatActivityEnterView2.O3.w(), new we(chatActivityEnterView2, r14, s1, b3), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = py1Var2;
                            py1Var2.e = true;
                            py1Var2.c = (short) 220;
                            py1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i10 = -ul.M(4.0f);
                            int[] iArr = new int[2];
                            if (!ul.Q1() || gw1Var == null) {
                                i = i10;
                            } else {
                                gw1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i10;
                            }
                            int I02 = chatActivityEnterView2.O3.I0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int i11 = chatActivityEnterView2.O3.i();
                            if (i11 <= ul.M(20.0f)) {
                                I02 += i11;
                            }
                            if (chatActivityEnterView2.X0) {
                                I02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i10 << 1) + I02) - ((gw1Var == null || !gw1Var.isInBubbleMode()) ? ul.m : 0)) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i10) - ul.M(2.0f);
                            } else {
                                int i12 = (gw1Var == null || !gw1Var.isInBubbleMode()) ? ul.m : 0;
                                chatActivityEnterView2.r0.p.getLayoutParams().height = ((I02 - i12) - ul.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i12;
                            }
                            final py1 py1Var3 = chatActivityEnterView2.r0;
                            View view2 = py1Var3.v;
                            ce9 ce9Var = py1Var3.w;
                            TLRPC.Peer peer3 = py1Var3.s;
                            zea zeaVar = py1Var3.p;
                            p66 p66Var = py1Var3.u;
                            ArrayList arrayList = py1Var3.A;
                            int size = arrayList.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj = arrayList.get(i13);
                                i13++;
                                ((jxa) obj).d();
                            }
                            arrayList.clear();
                            p66Var.setPivotX(ul.M(8.0f));
                            p66Var.setPivotY(p66Var.getMeasuredHeight() - ul.M(8.0f));
                            zeaVar.setPivotX(0.0f);
                            zeaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = py1Var3.t.peers;
                            if (peer3 != null) {
                                int M = ul.M(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                r16 = 2;
                                int i14 = 0;
                                while (i14 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i14).peer;
                                    View view3 = view2;
                                    ce9 ce9Var2 = ce9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i14++;
                                                view2 = view3;
                                                ce9Var = ce9Var2;
                                            }
                                        }
                                    }
                                    py1Var3.x.g1(i14, (size2 - ((arrayList2.size() - 2) * M)) + ul.M(7.0f) + ((i14 == arrayList2.size() + (-1) || ce9Var2.getMeasuredHeight() >= size2) ? 0 : ce9Var2.getMeasuredHeight() % M));
                                    if (ce9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                r17 = 3;
                                r16 = 2;
                            }
                            p66Var.setScaleX(0.25f);
                            p66Var.setScaleY(0.25f);
                            zeaVar.setAlpha(0.25f);
                            jxa jxaVar = new jxa(p66Var, jxa.q);
                            jxaVar.m = iq1.l(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            jxaVar.b(new yu3() { // from class: xea
                                @Override // yu3
                                public final void a(jxa jxaVar2, float f4, float f5) {
                                    byte b6 = b5;
                                    py1 py1Var4 = py1Var3;
                                    switch (b6) {
                                        case 0:
                                            py1Var4.p.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            py1Var4.p.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            jxa jxaVar2 = new jxa(p66Var, jxa.r);
                            jxaVar2.m = iq1.l(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            jxaVar2.b(new yu3() { // from class: xea
                                @Override // yu3
                                public final void a(jxa jxaVar22, float f4, float f5) {
                                    byte b62 = b6;
                                    py1 py1Var4 = py1Var3;
                                    switch (b62) {
                                        case 0:
                                            py1Var4.p.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            py1Var4.p.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            wu3 wu3Var = jxa.v;
                            jxa jxaVar3 = new jxa(p66Var, wu3Var);
                            jxaVar3.m = iq1.l(1.0f, 750.0f, 1.0f);
                            jxa jxaVar4 = new jxa(zeaVar, wu3Var);
                            jxaVar4.m = iq1.l(1.0f, 750.0f, 1.0f);
                            jxa[] jxaVarArr = new jxa[4];
                            jxaVarArr[0] = jxaVar;
                            jxaVarArr[1] = jxaVar2;
                            jxaVarArr[r16] = jxaVar3;
                            jxaVarArr[r17] = jxaVar4;
                            for (jxa jxaVar5 : Arrays.asList(jxaVarArr)) {
                                arrayList.add(jxaVar5);
                                jxaVar5.a(new b31(py1Var3, jxaVar5, (byte) 6));
                                jxaVar5.h();
                            }
                            py1 py1Var4 = chatActivityEnterView2.r0;
                            chatActivityEnterView2.t0 = i;
                            chatActivityEnterView2.u0 = i2;
                            py1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.q0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.s0 = new tw1(chatActivityEnterView2, (byte) 16);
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
                gw1 gw1Var2 = chatActivityEnterView.E3;
                ay1 ay1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.a7 == null) {
                        chatActivityEnterView.b7 = true;
                        float f4 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.a7 = ofFloat;
                        ofFloat.addUpdateListener(new xn1(chatActivityEnterView, f4, b4));
                        chatActivityEnterView.a7.addListener(new v7(chatActivityEnterView, f4, (byte) 3));
                        chatActivityEnterView.a7.setDuration(180L);
                        chatActivityEnterView.a7.setInterpolator(n63.i);
                        chatActivityEnterView.a7.start();
                        break;
                    }
                } else {
                    jb jbVar2 = chatActivityEnterView.V;
                    if (jbVar2 == null || !jbVar2.f) {
                        if (ay1Var.x) {
                            sy5 sy5Var = chatActivityEnterView.w7;
                            if (sy5Var != null) {
                                sy5Var.v();
                                chatActivityEnterView.w7 = null;
                                break;
                            } else {
                                az1 az1Var3 = chatActivityEnterView.F0;
                                if (az1Var3 != null && gw1Var2 != null) {
                                    az1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    sy5 sy5Var2 = new sy5(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, ay1Var, false, false, true);
                                    sy5Var2.p0 = ul.M(280.0f);
                                    gw1.E6(new p77(sy5Var2, chatActivityEnterView.F0), gw1Var2.h, true, true, true, true);
                                    sy5Var2.l0 = true;
                                    sy5Var2.p = new qk1(chatActivityEnterView, sy5Var2, (byte) 27);
                                    chatActivityEnterView.w7 = sy5Var2;
                                    sy5Var2.c0();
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
                                ul.f3(new mx1(chatActivityEnterView, (byte) 4), 200L);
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
                            if (gw1Var2 != null) {
                                uk5 uk5Var = gw1Var2.N1;
                                if (uk5Var != null) {
                                    if (uk5Var.W) {
                                        uk5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                gw1Var2.N1 = null;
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
                    chatActivityEnterView.O3.b2();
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
                        v51 d = v51.d(chatActivityEnterView.R);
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
                            ul.C3(3.5f, numberTextView, null);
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
                hq0 hq0Var = chatActivityEnterView.m0;
                boolean z4 = hq0Var.w;
                hq0Var.setOpened(!z4);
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
                            ul.f3(new mx1(chatActivityEnterView, (byte) 19), 275L);
                            chatActivityEnterView.M0(false);
                            break;
                        }
                    }
                } else {
                    xy1 xy1Var = chatActivityEnterView.n0;
                    if (z4) {
                        if (xy1Var != null) {
                            xy1Var.c();
                            break;
                        }
                    } else {
                        if (xy1Var == null) {
                            xy1 xy1Var2 = new xy1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.n0 = xy1Var2;
                            xu xuVar = xy1Var2.c;
                            chatActivityEnterView.getContext();
                            xuVar.setLayoutManager(new l96());
                            ?? r0 = chatActivityEnterView.n0.c;
                            gq0 gq0Var = new gq0();
                            gq0Var.c = new ArrayList();
                            gq0Var.d = new ArrayList();
                            gq0Var.e = new ArrayList();
                            chatActivityEnterView.o0 = gq0Var;
                            r0.setAdapter(gq0Var);
                            chatActivityEnterView.n0.c.setOnItemClickListener(new zy1(chatActivityEnterView));
                            chatActivityEnterView.n0.c.setOnItemLongClickListener(new ny1(chatActivityEnterView));
                            chatActivityEnterView.n0.setClipToPadding(false);
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, n0f.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            qm6 qm6Var = chatActivityEnterView.z7;
                            if (qm6Var != null) {
                                chatActivityEnterView.o0.E(qm6Var);
                            }
                            chatActivityEnterView.s2();
                        }
                        xy1 xy1Var3 = chatActivityEnterView.n0;
                        if (xy1Var3.getVisibility() != 0) {
                            xy1Var3.setVisibility(0);
                            xy1Var3.c.z0(0);
                            xy1Var3.n = true;
                            xy1Var3.f = false;
                            break;
                        } else if (xy1Var3.f) {
                            xy1Var3.f = false;
                            xy1Var3.a();
                            xy1Var3.d(false);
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
                kb7 kb7Var = chatActivityEnterView.M0;
                if (kb7Var == null || kb7Var.u0) {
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
                uy1 uy1Var = chatActivityEnterView.O0;
                if (uy1Var != null && uy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                xj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new ly1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 15:
                int i27 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                uy1 uy1Var2 = chatActivityEnterView3.O0;
                if (uy1Var2 != null && uy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                int i28 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                uy1 uy1Var3 = chatActivityEnterView4.O0;
                if (uy1Var3 != null && uy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                break;
            case 17:
                int i29 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.U7 == 3 && (e02Var = chatActivityEnterView.O3) != null) {
                    e02Var.k1();
                    break;
                }
                break;
            case 18:
                int i30 = ChatActivityEnterView.W7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (wc9Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || wc9Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (g99Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.A1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        g99Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - ul.M(3.0f);
                        chatActivityEnterView.A7 = SystemClock.uptimeMillis() + 380;
                        cy1 cy1Var = chatActivityEnterView.g2;
                        if (cy1Var != null) {
                            cy1Var.invalidate();
                        }
                        ul.f3(new qk1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                        chatActivityEnterView.F5.setInterpolator(n63.g);
                        chatActivityEnterView.F5.addUpdateListener(new xw1(chatActivityEnterView, r3 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        svc svcVar = chatActivityEnterView.r1;
                        if (svcVar != null && (kvcVar = svcVar.L) != null && kvcVar.R) {
                            kvcVar.R = false;
                            kvcVar.f0 = -1;
                            kvcVar.invalidate();
                        }
                        wc9 wc9Var2 = chatActivityEnterView.i1;
                        oy1 oy1Var = new oy1(chatActivityEnterView);
                        RectF rectF = wc9Var2.f0;
                        b3b b3bVar = wc9Var2.I0;
                        if (wc9Var2.S0 == null && !wc9Var2.W0) {
                            int width2 = wc9Var2.getWidth();
                            int height2 = wc9Var2.getHeight();
                            if (!wc9Var2.d0 || width2 <= 0 || height2 <= 0) {
                                oy1Var.a();
                                break;
                            } else {
                                wc9Var2.setPlaying(false);
                                wc9Var2.p0 = false;
                                wc9Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f5 = width2;
                                    rectF.set(0.0f, 0.0f, f5, height2);
                                    wc9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i31 = width2;
                                    int i32 = height2;
                                    wc9Var2.Z0 = wc9Var2.f();
                                    wc9Var2.Y0 = width < f5 / 2.0f;
                                    int max = Math.max(1, Math.round(ul.p * 0.75f));
                                    int i33 = 0;
                                    for (int i34 = 0; i34 < i32; i34 += max) {
                                        for (int i35 = 0; i35 < i31; i35 += max) {
                                            int i36 = iArr4[(i34 * i31) + i35];
                                            if ((i36 >>> 24) > 60) {
                                                if (wc9Var2.e(i36)) {
                                                    i33++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f6 = i33 > 1100 ? 1100.0f / i33 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    b3bVar.a();
                                    b3bVar.T = 0.0f;
                                    b3bVar.S = 0.0f;
                                    b3bVar.e(wc9Var2.Z0);
                                    b3bVar.b = b3b.l(svb.w0(svb.Pe, wc9Var2.a), wc9Var2.Z0);
                                    float f7 = ul.p;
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
                                                if (wc9.c(i44 + 3) <= (wc9Var2.e(i41) ? f6 : min)) {
                                                    float f8 = wc9Var2.Y0 ? i40 / f5 : 1.0f - (i40 / f5);
                                                    float c2 = (((wc9.c(i44 + 13) * 0.04f) + (0.42f * f8)) * 760.0f) / 1000.0f;
                                                    float c3 = wc9.c(i44 + 11);
                                                    float c4 = wc9.c(i44 + 12);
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
                                                    float i45 = iq1.i(c3, 0.25f, 0.25f, width - f11, f11);
                                                    f = height;
                                                    wc9Var2.I0.j(f11, f14, i45, Math.min(f14, f) - (((wc9.c(i44 + 14) * 9.0f) + 3.0f) * f7), f10.x(f13, 4.0f, f7, width), f10.x(f9, 4.0f, f7, f), pvb.z(f8, 0.3f, 0.8f, (wc9.c(i44 + 15) * 0.2f) + 0.45f), c2);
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
                                    wc9Var2.S0 = createBitmap;
                                    wc9Var2.T0 = i38;
                                    wc9Var2.V0 = oy1Var;
                                    wc9Var2.U0 = SystemClock.uptimeMillis();
                                    wc9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    oy1Var.a();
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
                    i02 i02Var = chatActivityEnterView.G0;
                    r02.d1(i02Var, ((tta) i02Var.c).getText(), true);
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
