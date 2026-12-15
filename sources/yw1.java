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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ yw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.U7;
        SharedPreferences.Editor edit = mj7.s1(chatActivityEnterView.R).a4.edit();
        if (zk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (mj7.s1(chatActivityEnterView.R).n4.L0.f && mj7.s1(chatActivityEnterView.R).n4.K0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = mj7.s1(chatActivityEnterView.R).Y1(glc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            bm.U3(chatActivityEnterView.z2, false);
        }
        TLRPC.User h = chatActivityEnterView.getParentFragment().h();
        if (h == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().t8 != null && zk0.e(chatActivityEnterView.getParentFragment().t8.birthday);
        de deVar = new de(3, null, chatActivityEnterView.getContext());
        deVar.r(200L);
        deVar.setOnCancelListener(new pu0(chatActivityEnterView, xo0.l(chatActivityEnterView.R, null, new ex1(chatActivityEnterView, deVar, h, z, (byte) 0)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [cv, eg9] */
    /* JADX WARN: Type inference failed for: r0v187, types: [e02] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [nwa] */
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
        ye9 ye9Var;
        hb9 hb9Var;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        yxc yxcVar;
        byte b2 = this.a;
        byte b3 = 19;
        int i5 = 0;
        ?? r3 = 0;
        byte b4 = 1;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i6 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    zp3 zp3Var = chatActivityEnterView.j1;
                    if (zp3Var == null || !zp3Var.s()) {
                        zp3 zp3Var2 = chatActivityEnterView.j1;
                        if (zp3Var2 != null && zp3Var2.r()) {
                            az1 az1Var2 = chatActivityEnterView.F0;
                            if (az1Var2 != null) {
                                az1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        zp3 zp3Var3 = chatActivityEnterView.j1;
                        if (zp3Var3.p0 && zp3Var3.s()) {
                            zp3Var3.v();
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
                int i7 = ChatActivityEnterView.U7;
                kb kbVar = chatActivityEnterView.V;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.L0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                gw1 gw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.Q7 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.T0()) {
                    if (chatActivityEnterView2.O3.f() > bm.M(20.0f)) {
                        int p0 = chatActivityEnterView2.O3.p0();
                        int f4 = chatActivityEnterView2.O3.f();
                        if (f4 <= bm.M(20.0f)) {
                            p0 += f4;
                        }
                        if (chatActivityEnterView2.X0) {
                            p0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (p0 < bm.M(200.0f)) {
                            chatActivityEnterView2.v0 = new vw1(chatActivityEnterView2, (byte) 17);
                            chatActivityEnterView2.V();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.s() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        qy1 qy1Var = chatActivityEnterView2.r0;
                        if (qy1Var != null) {
                            qy1Var.e = false;
                            qy1Var.l(new nza[0]);
                            break;
                        } else {
                            mj7 s1 = mj7.s1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.Q7) {
                                peer = chatActivityEnterView2.O3.g();
                            } else {
                                mj7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? N0 = mj7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                                r14 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.s() != null && !chatActivityEnterView2.O3.s().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.s().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = bf2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.Q7) {
                            } else {
                                gw1Var.getParentLayout().getOverlayContainerView();
                            }
                            qy1 qy1Var2 = new qy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer2, chatActivityEnterView2.O3.s(), new cf(chatActivityEnterView2, r14, s1, b3), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = qy1Var2;
                            qy1Var2.e = true;
                            qy1Var2.c = (short) 220;
                            qy1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i9 = -bm.M(4.0f);
                            int[] iArr = new int[2];
                            if (!bm.R1() || gw1Var == null) {
                                i = i9;
                            } else {
                                gw1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i9;
                            }
                            int p02 = chatActivityEnterView2.O3.p0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int f5 = chatActivityEnterView2.O3.f();
                            if (f5 <= bm.M(20.0f)) {
                                p02 += f5;
                            }
                            if (chatActivityEnterView2.X0) {
                                p02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i9 << 1) + p02) - ((gw1Var == null || !gw1Var.isInBubbleMode()) ? bm.m : 0)) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i9) - bm.M(2.0f);
                            } else {
                                int i10 = (gw1Var == null || !gw1Var.isInBubbleMode()) ? bm.m : 0;
                                chatActivityEnterView2.r0.p.getLayoutParams().height = ((p02 - i10) - bm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i10;
                            }
                            final qy1 qy1Var3 = chatActivityEnterView2.r0;
                            View view2 = qy1Var3.v;
                            eg9 eg9Var = qy1Var3.w;
                            TLRPC.Peer peer3 = qy1Var3.s;
                            vga vgaVar = qy1Var3.p;
                            t86 t86Var = qy1Var3.u;
                            ArrayList arrayList = qy1Var3.A;
                            int size = arrayList.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList.get(i11);
                                i11++;
                                ((nza) obj).d();
                            }
                            arrayList.clear();
                            t86Var.setPivotX(bm.M(8.0f));
                            t86Var.setPivotY(t86Var.getMeasuredHeight() - bm.M(8.0f));
                            vgaVar.setPivotX(0.0f);
                            vgaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = qy1Var3.t.peers;
                            if (peer3 != null) {
                                int M = bm.M(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                r16 = 2;
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i12).peer;
                                    View view3 = view2;
                                    eg9 eg9Var2 = eg9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i12++;
                                                view2 = view3;
                                                eg9Var = eg9Var2;
                                            }
                                        }
                                    }
                                    qy1Var3.x.g1(i12, (size2 - ((arrayList2.size() - 2) * M)) + bm.M(7.0f) + ((i12 == arrayList2.size() + (-1) || eg9Var2.getMeasuredHeight() >= size2) ? 0 : eg9Var2.getMeasuredHeight() % M));
                                    if (eg9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                r17 = 3;
                                r16 = 2;
                            }
                            t86Var.setScaleX(0.25f);
                            t86Var.setScaleY(0.25f);
                            vgaVar.setAlpha(0.25f);
                            nza nzaVar = new nza(t86Var, nza.q);
                            nzaVar.m = ds1.n(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            nzaVar.b(new rv3() { // from class: tga
                                @Override // rv3
                                public final void a(nza nzaVar2, float f6, float f7) {
                                    byte b6 = b5;
                                    qy1 qy1Var4 = qy1Var3;
                                    switch (b6) {
                                        case 0:
                                            qy1Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            qy1Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            nza nzaVar2 = new nza(t86Var, nza.r);
                            nzaVar2.m = ds1.n(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            nzaVar2.b(new rv3() { // from class: tga
                                @Override // rv3
                                public final void a(nza nzaVar22, float f6, float f7) {
                                    byte b62 = b6;
                                    qy1 qy1Var4 = qy1Var3;
                                    switch (b62) {
                                        case 0:
                                            qy1Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            qy1Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            pv3 pv3Var = nza.v;
                            nza nzaVar3 = new nza(t86Var, pv3Var);
                            nzaVar3.m = ds1.n(1.0f, 750.0f, 1.0f);
                            nza nzaVar4 = new nza(vgaVar, pv3Var);
                            nzaVar4.m = ds1.n(1.0f, 750.0f, 1.0f);
                            nza[] nzaVarArr = new nza[4];
                            nzaVarArr[0] = nzaVar;
                            nzaVarArr[1] = nzaVar2;
                            nzaVarArr[r16] = nzaVar3;
                            nzaVarArr[r17] = nzaVar4;
                            for (nza nzaVar5 : Arrays.asList(nzaVarArr)) {
                                arrayList.add(nzaVar5);
                                nzaVar5.a(new g31(qy1Var3, nzaVar5, (byte) 6));
                                nzaVar5.h();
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
                    chatActivityEnterView2.s0 = new vw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.Q7) {
                        chatActivityEnterView2.N0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.N0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                int i13 = ChatActivityEnterView.U7;
                gw1 gw1Var2 = chatActivityEnterView.E3;
                by1 by1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.Y6 == null) {
                        chatActivityEnterView.Z6 = true;
                        float f6 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.Y6 = ofFloat;
                        ofFloat.addUpdateListener(new yn1(chatActivityEnterView, f6, b4));
                        chatActivityEnterView.Y6.addListener(new v7(chatActivityEnterView, f6, (byte) 3));
                        chatActivityEnterView.Y6.setDuration(180L);
                        chatActivityEnterView.Y6.setInterpolator(f73.i);
                        chatActivityEnterView.Y6.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.V;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (by1Var.x) {
                            t06 t06Var = chatActivityEnterView.u7;
                            if (t06Var != null) {
                                t06Var.v();
                                chatActivityEnterView.u7 = null;
                                break;
                            } else {
                                az1 az1Var3 = chatActivityEnterView.F0;
                                if (az1Var3 != null && gw1Var2 != null) {
                                    az1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    t06 t06Var2 = new t06(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, by1Var, false, false, true);
                                    t06Var2.p0 = bm.M(280.0f);
                                    gw1.D6(new g97(t06Var2, chatActivityEnterView.F0), gw1Var2.h, true, true, true, true);
                                    t06Var2.l0 = true;
                                    t06Var2.p = new hk1(chatActivityEnterView, t06Var2, (byte) 26);
                                    chatActivityEnterView.u7 = t06Var2;
                                    t06Var2.c0();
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
                                    tz1Var2.r(false);
                                }
                                az1 az1Var4 = chatActivityEnterView.F0;
                                if (az1Var4 != null) {
                                    az1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.o4) {
                                chatActivityEnterView.Z1(false, true, false, true);
                                chatActivityEnterView.a4 = true;
                                bm.g3(new nx1(chatActivityEnterView, (byte) 4), 200L);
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
                                vm5 vm5Var = gw1Var2.N1;
                                if (vm5Var != null) {
                                    if (vm5Var.W) {
                                        vm5Var.f(true);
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
                int i14 = ChatActivityEnterView.U7;
                kb kbVar3 = chatActivityEnterView.V;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.C1();
                    break;
                }
                break;
            case 5:
                int i15 = ChatActivityEnterView.U7;
                chatActivityEnterView.l1();
                break;
            case 6:
                int i16 = ChatActivityEnterView.U7;
                chatActivityEnterView.p1();
                break;
            case 7:
                int i17 = ChatActivityEnterView.U7;
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.S();
                    break;
                }
                break;
            case 8:
                int i18 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 >= 0) {
                        zz1 C = chatActivityEnterView.C();
                        chatActivityEnterView.R2 = C;
                        a61 d = a61.d(chatActivityEnterView.R);
                        String str = chatActivityEnterView.Q2.link;
                        String str2 = C.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                        nx1 nx1Var = new nx1(chatActivityEnterView, (byte) 5);
                        TL_account.TL_businessChatLink c = d.c(str);
                        if (c != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c.title;
                            d.b(c, tL_inputBusinessChatLink, nx1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            bm.D3(3.5f, numberTextView, null);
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
                int i19 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (az1Var = chatActivityEnterView.F0) == null || !az1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                chatActivityEnterView.V0.r(true);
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
                int i20 = ChatActivityEnterView.U7;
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
                            bm.g3(new nx1(chatActivityEnterView, (byte) 19), 275L);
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
                            cv cvVar = yy1Var2.c;
                            chatActivityEnterView.getContext();
                            cvVar.setLayoutManager(new ob6());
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
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, j3f.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            uo6 uo6Var = chatActivityEnterView.x7;
                            if (uo6Var != null) {
                                chatActivityEnterView.o0.E(uo6Var);
                            }
                            chatActivityEnterView.s2();
                        }
                        yy1 yy1Var3 = chatActivityEnterView.n0;
                        if (yy1Var3.getVisibility() != 0) {
                            yy1Var3.setVisibility(0);
                            yy1Var3.c.A0(0);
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
                int i21 = ChatActivityEnterView.U7;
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
                int i22 = ChatActivityEnterView.U7;
                cd7 cd7Var = chatActivityEnterView.M0;
                if (cd7Var == null || cd7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.D1();
                        break;
                    }
                }
                break;
            case 13:
                int i23 = ChatActivityEnterView.U7;
                chatActivityEnterView.p1();
                break;
            case 14:
                int i24 = ChatActivityEnterView.U7;
                vy1 vy1Var = chatActivityEnterView.O0;
                if (vy1Var != null && vy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new my1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 15:
                int i25 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                vy1 vy1Var2 = chatActivityEnterView3.O0;
                if (vy1Var2 != null && vy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                int i26 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                vy1 vy1Var3 = chatActivityEnterView4.O0;
                if (vy1Var3 != null && vy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                break;
            case 17:
                int i27 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.S7 == 3 && (e02Var = chatActivityEnterView.O3) != null) {
                    e02Var.V0();
                    break;
                }
                break;
            case 18:
                int i28 = ChatActivityEnterView.U7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (ye9Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || ye9Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (hb9Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.A1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        hb9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - bm.M(3.0f);
                        chatActivityEnterView.y7 = SystemClock.uptimeMillis() + 380;
                        dy1 dy1Var = chatActivityEnterView.g2;
                        if (dy1Var != null) {
                            dy1Var.invalidate();
                        }
                        bm.g3(new hk1(chatActivityEnterView, tL_document, (byte) 24), 100L);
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
                        chatActivityEnterView.F5.setInterpolator(f73.g);
                        chatActivityEnterView.F5.addUpdateListener(new zw1(chatActivityEnterView, r3 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        hyc hycVar = chatActivityEnterView.r1;
                        if (hycVar != null && (yxcVar = hycVar.O) != null && yxcVar.Q) {
                            yxcVar.Q = false;
                            yxcVar.e0 = -1;
                            yxcVar.invalidate();
                        }
                        ye9 ye9Var2 = chatActivityEnterView.i1;
                        py1 py1Var = new py1(chatActivityEnterView);
                        RectF rectF = ye9Var2.f0;
                        i5b i5bVar = ye9Var2.I0;
                        if (ye9Var2.S0 == null && !ye9Var2.W0) {
                            int width2 = ye9Var2.getWidth();
                            int height2 = ye9Var2.getHeight();
                            if (!ye9Var2.d0 || width2 <= 0 || height2 <= 0) {
                                py1Var.a();
                                break;
                            } else {
                                ye9Var2.setPlaying(false);
                                ye9Var2.p0 = false;
                                ye9Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f7 = width2;
                                    rectF.set(0.0f, 0.0f, f7, height2);
                                    ye9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i29 = width2;
                                    int i30 = height2;
                                    ye9Var2.Z0 = ye9Var2.f();
                                    ye9Var2.Y0 = width < f7 / 2.0f;
                                    int max = Math.max(1, Math.round(bm.p * 0.75f));
                                    int i31 = 0;
                                    for (int i32 = 0; i32 < i30; i32 += max) {
                                        for (int i33 = 0; i33 < i29; i33 += max) {
                                            int i34 = iArr4[(i32 * i29) + i33];
                                            if ((i34 >>> 24) > 60) {
                                                if (ye9Var2.e(i34)) {
                                                    i31++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f8 = i31 > 1100 ? 1100.0f / i31 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    i5bVar.a();
                                    i5bVar.T = 0.0f;
                                    i5bVar.S = 0.0f;
                                    i5bVar.e(ye9Var2.Z0);
                                    i5bVar.b = i5b.l(eyb.u0(eyb.Je, ye9Var2.a), ye9Var2.Z0);
                                    float f9 = bm.p;
                                    int i35 = 0;
                                    int i36 = 0;
                                    int i37 = 0;
                                    while (i35 < i30) {
                                        int i38 = 0;
                                        while (i38 < i29) {
                                            int i39 = iArr4[(i35 * i29) + i38];
                                            int i40 = i29;
                                            int i41 = i30;
                                            if ((i39 >>> 24) > 60) {
                                                i37++;
                                                int i42 = i37 * 7;
                                                if (ye9.c(i42 + 3) <= (ye9Var2.e(i39) ? f8 : min)) {
                                                    float f10 = ye9Var2.Y0 ? i38 / f7 : 1.0f - (i38 / f7);
                                                    float c2 = (((ye9.c(i42 + 13) * 0.04f) + (0.42f * f10)) * 760.0f) / 1000.0f;
                                                    float c3 = ye9.c(i42 + 11);
                                                    float c4 = ye9.c(i42 + 12);
                                                    float f11 = c3 - 0.5f;
                                                    f2 = f8;
                                                    float f12 = max;
                                                    i3 = max;
                                                    float f13 = (f11 * f12) + i38;
                                                    float f14 = i35;
                                                    i4 = i35;
                                                    float f15 = c4 - 0.5f;
                                                    float f16 = (f15 * f12) + f14;
                                                    f3 = min;
                                                    float j4 = ds1.j(c3, 0.25f, 0.25f, width - f13, f13);
                                                    f = height;
                                                    ye9Var2.I0.j(f13, f16, j4, Math.min(f16, f) - (((ye9.c(i42 + 14) * 9.0f) + 3.0f) * f9), o40.y(f15, 4.0f, f9, width), o40.y(f11, 4.0f, f9, f), l4c.f(f10, 0.3f, 0.8f, (ye9.c(i42 + 15) * 0.2f) + 0.45f), c2);
                                                    i36++;
                                                    i38 += i3;
                                                    height = f;
                                                    min = f3;
                                                    i29 = i40;
                                                    i30 = i41;
                                                    f8 = f2;
                                                    max = i3;
                                                    i35 = i4;
                                                }
                                            }
                                            f = height;
                                            i3 = max;
                                            i4 = i35;
                                            f2 = f8;
                                            f3 = min;
                                            i38 += i3;
                                            height = f;
                                            min = f3;
                                            i29 = i40;
                                            i30 = i41;
                                            f8 = f2;
                                            max = i3;
                                            i35 = i4;
                                        }
                                        i35 += max;
                                        i30 = i30;
                                    }
                                    ye9Var2.S0 = createBitmap;
                                    ye9Var2.T0 = i36;
                                    ye9Var2.V0 = py1Var;
                                    ye9Var2.U0 = SystemClock.uptimeMillis();
                                    ye9Var2.invalidate();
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
                int i43 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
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
                int i44 = ChatActivityEnterView.U7;
                e02 e02Var3 = chatActivityEnterView.O3;
                if (e02Var3 != null && !e02Var3.e()) {
                    ?? r02 = chatActivityEnterView.O3;
                    j02 j02Var = chatActivityEnterView.G0;
                    r02.S0(j02Var, ((wva) j02Var.c).getText(), true);
                    break;
                }
                break;
            case 21:
                a(view);
                break;
            default:
                int i45 = ChatActivityEnterView.U7;
                chatActivityEnterView.v0();
                break;
        }
    }
}
