// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.z;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xc1(z33 z33Var, Context context, usb usbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = usbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int b;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        View view3;
        byte b2 = this.a;
        byte b3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                zc1 zc1Var = (zc1) obj2;
                z zVar = (z) obj;
                sy5 sy5Var = zc1Var.X0;
                if (sy5Var != null && sy5Var.G()) {
                    zc1Var.X0.v();
                    zc1Var.X0 = null;
                    return;
                }
                zc1Var.d1.f(true);
                sy5 I = sy5.I(zVar, new b83(), zc1Var.V0);
                zc1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, ul.M(200.0f), fg6.M0(2131743730, null));
                zc1Var.X0.k();
                int[] iArr = zc1Var.c1;
                int length = iArr.length;
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    zc1Var.X0.b(0, i2 == 0 ? fg6.M0(2131743731, null) : i2 == Integer.MAX_VALUE ? fg6.M0(2131743729, null) : fg6.G(i2, "Seconds", new Object[0]), new ne((Object) zc1Var, i2, (byte) 10), false);
                    if (zc1Var.b1 == i2) {
                        zc1Var.X0.O();
                    }
                }
                zc1Var.X0.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((qy0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.a3(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                z00 z00Var = (z00) obj2;
                Runnable runnable = (Runnable) obj;
                jta jtaVar = (jta) z00Var.d;
                if (jtaVar.I) {
                    z00Var.w = runnable;
                    jtaVar.a(true);
                    return;
                }
                return;
            case 3:
                pk1 pk1Var = (pk1) obj2;
                l9b l9bVar = (l9b) obj;
                g61 g61Var = pk1Var.A0;
                if (!view.isEnabled() || g61Var.R) {
                    return;
                }
                ek1 ek1Var = pk1Var.G0;
                if (ek1Var == null || !ek1Var.R) {
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    wj1 wj1Var = new wj1(pk1Var, twoStepVerificationActivity, b3);
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = wj1Var;
                    g61Var.setLoading(true);
                    twoStepVerificationActivity.x0(new xj1(pk1Var, l9bVar, twoStepVerificationActivity, b3));
                    return;
                }
                return;
            case 4:
                q11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((gw1) obj2).K9((String) obj);
                return;
            case 6:
                ((gw1) obj2).L9((sy5) obj);
                return;
            case 7:
                ni2 ni2Var = (ni2) obj2;
                boolean z2 = !ni2Var.b();
                ni2Var.c(z2, true);
                ((AtomicBoolean) obj).set(z2);
                return;
            case 8:
                gw1 gw1Var = (gw1) obj2;
                yw6 mediaDataController = gw1Var.getMediaDataController();
                TLRPC.Document F0 = ((k97) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > qh7.s1(mediaDataController.currentAccount).n4.c1.f()) {
                            yt7.e().k(yt7.U4, 4, fg6.a0("TooLargeError", null, 2131743638, new Object[0]), fg6.a0("ErrorRingtoneSizeTooBig", null, 2131751060, Integer.valueOf(qh7.s1(uic.t0).n4.c1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > qh7.s1(mediaDataController.currentAccount).n4.d1.f()) {
                                    yt7.e().k(yt7.U4, 4, fg6.a0("TooLongError", null, 2131743637, new Object[0]), fg6.a0("ErrorRingtoneDurationTooLong", null, 2131751062, Integer.valueOf(qh7.s1(uic.t0).n4.d1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new vy3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    b3 = 1;
                }
                if (b3 != 0) {
                    gw1Var.i6();
                    UndoView undoView = gw1Var.N3;
                    if (undoView != null) {
                        long j = gw1Var.l6;
                        int i4 = UndoView.j0;
                        undoView.j(83, j, new zx(gw1Var, (byte) 1));
                    }
                }
                gw1Var.M5(true);
                return;
            case 9:
                ((gw1) obj2).Q8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.W7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (nvb) obj, chatActivityEnterView.getContext());
                String M0 = fg6.M0(2131754021, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131754022, null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new lx1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((h62) obj2).k0((nvb) obj);
                return;
            case 12:
                t82 t82Var = (t82) ((v30) obj2).e;
                iwb iwbVar = t82Var.L;
                View G = iwbVar.G((r82) obj);
                ef9 U = G != null ? iwbVar.U(G) : null;
                if (U == null || (b = U.b() - t82Var.F0) < 0 || b >= t82Var.W.length) {
                    return;
                }
                t82Var.s0(b);
                return;
            case 13:
                y92 y92Var = (y92) obj2;
                nvb nvbVar = (nvb) obj;
                gw1 gw1Var2 = y92Var.H;
                if (y92Var.U) {
                    gw1Var2.showDialog(xj.S(y92Var.getContext(), gw1Var2.h, nvbVar).a);
                    return;
                }
                u92 u92Var = y92Var.e;
                if (gw1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = gw1Var2.e;
                    if (chat != null && !se2.y(13, chat)) {
                        if (!y92Var.a.f || gw1Var2.getParentActivity() == null || gw1Var2.fragmentView == null || gw1Var2.s8 == null) {
                            return;
                        }
                        if (gw1Var2.D2 == null) {
                            uk5 x4 = gw1Var2.x4(310.0f, 1, -1, false);
                            gw1Var2.D2 = x4;
                            x4.d = 4000L;
                        }
                        int i6 = gw1Var2.s8.ttl_period;
                        gw1Var2.D2.u(fg6.a0("AutoDeleteSetInfo", null, 2131753829, i6 > 86400 ? fg6.G(i6 / 86400, "Days", new Object[0]) : i6 >= 3600 ? fg6.G(i6 / 3600, "Hours", new Object[0]) : i6 >= 60 ? fg6.G(i6 / 60, "Minutes", new Object[0]) : fg6.G(i6, "Seconds", new Object[0])));
                        gw1Var2.D2.y(gw1Var2.p1.getTimeItem(), true);
                        return;
                    }
                    TLRPC.ChatFull chatFull = gw1Var2.s8;
                    TLRPC.UserFull userFull = gw1Var2.t8;
                    int i7 = userFull != null ? userFull.ttl_period : chatFull != null ? chatFull.ttl_period : 0;
                    d80 d80Var = new d80(y92Var.getContext(), null, new v92(y92Var, r4), true, 0, y92Var.e0);
                    d80Var.u(i7);
                    w92 w92Var = new w92(y92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) d80Var.b);
                    o8[] o8VarArr = {w92Var};
                    w92Var.e = true;
                    w92Var.c = (short) 220;
                    w92Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(R.style.PopupContextAnimation);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) d80Var.b).measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(u92Var, 0, (int) (y92Var.getX() + u92Var.getX()), (int) u92Var.getY());
                    gw1Var2.y6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                ba2 ba2Var = ((ca2) obj2).w;
                if (ba2Var != null) {
                    dp0 dp0Var = ((vo0) ba2Var).a;
                    dp0Var.T1.remove(chat2);
                    dp0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                za2 za2Var = (za2) obj2;
                Context context = (Context) obj;
                in6 in6Var = new in6(context, null);
                ((qy0) in6Var.a).t0 = false;
                LinearLayout j2 = to9.j(context, 1);
                vj5 vj5Var = new vj5(context, svb.n5, 23, 15, false, null);
                vj5Var.setHeight(47);
                vj5Var.setText(fg6.M0(2131752191, "ChatHistory"));
                j2.addView(vj5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, n0f.o(-1, -2));
                j99[] j99VarArr = new j99[2];
                int i8 = 0;
                for (int i9 = 2; i8 < i9; i9 = 2) {
                    j99 j99Var = new j99(context, true);
                    j99VarArr[i8] = j99Var;
                    j99Var.setTag(Integer.valueOf(i8));
                    qwb.R(j99VarArr[i8], svb.M0(false), null, qwb.M(svb.i6), null);
                    if (i8 == 0) {
                        j99VarArr[i8].b(fg6.M0(2131752186, "ChatHistoryVisible"), fg6.M0(2131752185, "ChatHistoryVisibleInfo"), true, !za2Var.K0);
                    } else if (se2.T(za2Var.x0)) {
                        j99VarArr[i8].b(fg6.M0(2131752190, "ChatHistoryHidden"), fg6.M0(2131752189, "ChatHistoryHiddenInfo"), false, za2Var.K0);
                    } else {
                        j99VarArr[i8].b(fg6.M0(2131752190, "ChatHistoryHidden"), fg6.M0(2131752188, "ChatHistoryHiddenInfo2"), false, za2Var.K0);
                    }
                    linearLayout.addView(j99VarArr[i8], n0f.o(-1, -2));
                    j99VarArr[i8].setOnClickListener(new c0(za2Var, j99VarArr, in6Var, (byte) 22));
                    i8++;
                }
                qy0 qy0Var = (qy0) in6Var.a;
                qy0Var.N = j2;
                za2Var.showDialog(qy0Var);
                return;
            case 16:
                ((za2) obj2).h0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                rb2 rb2Var = ((sb2) obj2).d;
                if (rb2Var != null) {
                    rb2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                rb2 rb2Var2 = ((f51) obj2).d;
                if (rb2Var2 != null) {
                    rb2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((lf2) obj2).h0((in6) obj, view);
                return;
            case 20:
                jg2 jg2Var = (jg2) obj2;
                gw1 gw1Var3 = (gw1) obj;
                if (jg2Var.l1 == null) {
                    jg2Var.dismiss();
                    return;
                }
                jg2Var.l1 = null;
                jg2Var.dismiss();
                vg2.e(jg2Var.a).a(gw1Var3.a(), true, false);
                return;
            case 21:
                yh2 yh2Var = (yh2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                y51 y51Var = yh2Var.Q1;
                g61 g61Var2 = yh2Var.U1;
                if (g61Var2.R) {
                    return;
                }
                g61Var2.setLoading(true);
                TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                updateconnectedbot.bot = qh7.s1(yh2Var.a).o1(tL_connectedBot.bot_id);
                updateconnectedbot.recipients = y51Var.b();
                ConnectionsManager.getInstance(yh2Var.a).sendRequest(updateconnectedbot, new io0((Object) yh2Var, (Object) tL_connectedBot, (Object) y51Var.c(), (byte) 19));
                return;
            case 22:
                oo2 oo2Var = (oo2) obj2;
                Context context2 = (Context) obj;
                jy jyVar = oo2Var.n1;
                switch (jyVar.a) {
                    case 6:
                        z = jyVar.b;
                        break;
                    default:
                        z = jyVar.b;
                        break;
                }
                if (z) {
                    return;
                }
                jy jyVar2 = oo2Var.n1;
                switch (jyVar2.a) {
                    case 6:
                        view2 = (zi8) jyVar2.d;
                        break;
                    default:
                        view2 = (oib) jyVar2.d;
                        break;
                }
                Bitmap J3 = ul.J3(view2);
                Bitmap createBitmap = Bitmap.createBitmap(J3.getWidth(), J3.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(-16777216);
                jy jyVar3 = oo2Var.n1;
                switch (jyVar3.a) {
                    case 6:
                        b36 b36Var = ((zi8) jyVar3.d).w0;
                        Matrix matrix = b36Var.getMatrix();
                        canvas.save();
                        canvas.translate(b36Var.getX(), b36Var.getY());
                        canvas.concat(matrix);
                        float width = b36Var.getWidth();
                        Bitmap bitmap = (Bitmap) jyVar3.c;
                        canvas.scale(width / bitmap.getWidth(), b36Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                        canvas.restore();
                        canvas.drawBitmap(J3, 0.0f, 0.0f, (Paint) null);
                        J3.recycle();
                        do2 do2Var = new do2(oo2Var, context2, createBitmap);
                        jy jyVar4 = oo2Var.n1;
                        switch (jyVar4.a) {
                            case 6:
                                frameLayout = ((zi8) jyVar4.d).E0;
                                break;
                            default:
                                frameLayout = ((oib) jyVar4.d).v0;
                                break;
                        }
                        frameLayout.addView(do2Var, n0f.c(-1.0f, -1));
                        jy jyVar5 = oo2Var.n1;
                        Objects.requireNonNull(jyVar5);
                        do2Var.setColorListener(new yw(jyVar5, (byte) 7));
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                        duration.setInterpolator(n63.f);
                        duration.addUpdateListener(new ud6(do2Var, (byte) 18));
                        duration.start();
                        jy jyVar6 = oo2Var.n1;
                        switch (jyVar6.a) {
                            case 6:
                                jyVar6.b = true;
                                break;
                            default:
                                jyVar6.b = true;
                                break;
                        }
                        oo2Var.dismiss();
                        return;
                    default:
                        k38 k38Var = ((oib) jyVar3.d).o0;
                        Matrix matrix2 = k38Var.getMatrix();
                        canvas.save();
                        canvas.translate(k38Var.getX(), k38Var.getY());
                        canvas.concat(matrix2);
                        k38Var.getWidth();
                        throw null;
                }
            case 23:
                ((Runnable) obj).run();
                ((tp2) obj2).dismiss();
                return;
            case 24:
                dw2 dw2Var = (dw2) obj2;
                dw2Var.showDialog((qy0) xj.l(dw2Var.getParentActivity(), fg6.a0(null, null, 2131743273, ijc.l((TLRPC.User) obj)), fg6.M0(2131743274, null), null, new og2(dw2Var, (byte) 27), null, false, false, dw2Var.r).a);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                ty2 ty2Var = ((py2) obj2).a;
                if (ty2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        ry2 ry2Var = ty2Var.l;
                        Object obj3 = ty2Var.W;
                        if (obj3 == null) {
                            obj3 = ty2Var.Z;
                        }
                        ry2Var.u(obj3, ty2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        ry2 ry2Var2 = ty2Var.l;
                        Object obj4 = ty2Var.W;
                        if (obj4 == null) {
                            obj4 = ty2Var.Z;
                        }
                        ry2Var2.u(obj4, ty2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        yw6 d0 = yw6.d0(ty2Var.r);
                        TLRPC.Document document3 = ty2Var.W;
                        int size = d0.j0.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                if (((TLRPC.Document) d0.j0.get(i10)).id == document3.id) {
                                    d0.j0.remove(i10);
                                } else {
                                    i10++;
                                }
                            }
                        }
                        TLRPC.TL_messages_saveGif tL_messages_saveGif = new TLRPC.TL_messages_saveGif();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_messages_saveGif.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tL_messages_saveGif.unsave = true;
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new vy3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.b(new au6(d0, document3, b3));
                        ty2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        yw6.d0(ty2Var.r).c(ty2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        qh7.s1(ty2Var.r).F4("gif", ty2Var.W);
                        ty2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = ty2Var.W;
                        TLRPC.BotInlineResult botInlineResult = ty2Var.Z;
                        Object obj5 = ty2Var.b0;
                        ry2 ry2Var3 = ty2Var.l;
                        xj.I(ty2Var.w, ry2Var3.a(), new gu((Object) ry2Var3, (Object) document4, (Object) botInlineResult, obj5, (byte) 7), ty2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        ry2 ry2Var4 = ty2Var.l;
                        Object obj6 = ty2Var.W;
                        if (obj6 == null) {
                            obj6 = ty2Var.Z;
                        }
                        ry2Var4.K(obj6, ty2Var.b0);
                    }
                    ty2Var.d();
                    return;
                }
                return;
            case 26:
                a43 a43Var = (a43) obj2;
                a43Var.Q1 = qh7.s1(a43Var.a).j1(k97.C1((TLRPC.Peer) obj));
                a43Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                ul.g(((usb) obj).a.getText().toString());
                if (ul.E3()) {
                    Toast.makeText(context3, fg6.M0(2131743789, null), 0).show();
                    return;
                }
                return;
            case 28:
                n73 n73Var = (n73) obj2;
                String str = (String) obj;
                if (n73Var.b == null && (view3 = n73Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        n73Var.b = (EditText) findFocus;
                    }
                }
                if (n73Var.b != null) {
                    try {
                        n73Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = n73Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = n73Var.b.getText();
                    int length2 = n73Var.b.getSelectionEnd() == n73Var.b.length() ? -1 : str.length() + n73Var.b.getSelectionStart();
                    if (n73Var.b.getSelectionStart() == -1 || n73Var.b.getSelectionEnd() == -1) {
                        n73Var.b.setText(str);
                        EditText editText2 = n73Var.b;
                        editText2.setSelection(editText2.length());
                    } else {
                        EditText editText3 = n73Var.b;
                        editText3.setText(text.replace(editText3.getSelectionStart(), n73Var.b.getSelectionEnd(), str));
                        EditText editText4 = n73Var.b;
                        if (length2 == -1) {
                            length2 = editText4.length();
                        }
                        editText4.setSelection(length2);
                    }
                    EditText editText5 = n73Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                rg3 rg3Var = (rg3) obj2;
                qg3 qg3Var = (qg3) obj;
                rg3Var.N0();
                qg3Var.f = !qg3Var.f;
                qg3Var.j.O1.O(true);
                rg3Var.y0();
                return;
        }
    }

    public /* synthetic */ xc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
