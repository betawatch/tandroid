// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x91(a43 a43Var, iy9 iy9Var, g61 g61Var) {
        this.a = (byte) 23;
        this.b = iy9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        fp5 fp5Var;
        fp5 fp5Var2;
        byte b = this.a;
        byte b2 = 2;
        final byte b3 = 0;
        final byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wj7) obj).run();
                break;
            case 1:
                g99 g99Var = (g99) ((mp0) obj).e;
                if (!g99Var.b()) {
                    g99Var.setProgress(0.0f);
                    g99Var.d();
                    break;
                }
                break;
            case 2:
                rb1 rb1Var = (rb1) obj;
                CameraView cameraView = rb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) rb1Var.w.getBackground();
                    AnimatorSet animatorSet = rb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        rb1Var.x = null;
                    }
                    rb1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, lo.e, rb1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new kb1(rb1Var, b4));
                    rb1Var.x.playTogether(ofInt);
                    rb1Var.x.setDuration(200L);
                    rb1Var.x.setInterpolator(n63.f);
                    rb1Var.x.addListener(new f91(rb1Var, b4));
                    rb1Var.x.start();
                    Object tag = rb1Var.w.getTag();
                    ImageView imageView = rb1Var.w;
                    if (tag != null) {
                        imageView.setTag(null);
                        cameraSession.setCurrentFlashMode("off");
                        break;
                    } else {
                        imageView.setTag(1);
                        cameraSession.setCurrentFlashMode("torch");
                        break;
                    }
                }
                break;
            case 3:
                vc1 vc1Var = (vc1) obj;
                pc1 pc1Var = vc1Var.f;
                pc1Var.l();
                pc1Var.m(true);
                nc1 nc1Var = vc1Var.d0;
                ul.r(nc1Var);
                nc1Var.run();
                break;
            case 4:
                zc1 zc1Var = (zc1) obj;
                qh7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(zc1Var.getContext(), new b83());
                b1Var.k1(zc1Var.f.getText());
                b1Var.a2 = new og2(zc1Var, (byte) 12);
                b1Var.i1(0L, true, new k12(zc1Var, b2));
                b1Var.show();
                break;
            case 5:
                ((ajb) obj).B();
                break;
            case 6:
                ((ie7) obj).run();
                break;
            case 7:
                ((dj1) obj).A0();
                break;
            case 8:
                gw1 gw1Var = ((vr1) obj).b;
                gw1Var.j0.p();
                j51 j51Var = gw1Var.Y1;
                if (j51Var != null) {
                    j51Var.U0(0, null);
                }
                gw1Var.ma();
                break;
            case 9:
                gw1 gw1Var2 = ((qv1) obj).a;
                fp5Var = ((e) gw1Var2).parentLayout;
                if (fp5Var != null) {
                    fp5Var2 = ((e) gw1Var2).parentLayout;
                    ((ActionBarLayout) fp5Var2).p();
                    break;
                }
                break;
            case 10:
                int i = ChatActivityEnterView.W7;
                ((ix1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 11:
                ((h62) obj).K.U(null, null);
                break;
            case 12:
                o92 o92Var = (o92) obj;
                o92Var.W(true, 0, 0, 0L, false);
                kb7 kb7Var = o92Var.l0;
                if (kb7Var != null) {
                    kb7Var.f(true);
                    o92Var.l0 = null;
                    break;
                }
                break;
            case 13:
                sb2 sb2Var = (sb2) obj;
                sb2Var.w.setProgress(0.0f);
                sb2Var.w.d();
                break;
            case 14:
                ((kf2) obj).e.o0(true);
                break;
            case 15:
                tk2 tk2Var = (tk2) obj;
                if (!tk2Var.q1) {
                    int i2 = tk2Var.p1;
                    if (i2 != tk2Var.o1) {
                        tk2Var.q1 = true;
                        int i3 = 70;
                        if (i2 == 3) {
                            b3 = 2678400;
                        } else if (i2 == 2) {
                            b3 = 604800;
                        } else if (i2 == 1) {
                            b3 = 86400;
                        } else {
                            i3 = 71;
                        }
                        int i4 = i3;
                        dh1 dh1Var = tk2Var.r1.a;
                        qh7 messagesController = dh1Var.getMessagesController();
                        TLRPC.Chat chat = dh1Var.f;
                        messagesController.W4(b3, -chat.id);
                        TLRPC.ChatFull N0 = dh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            dh1Var.x.k(-chat.id, i4, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (!tk2Var.q1) {
                        tk2Var.dismiss();
                        break;
                    } else {
                        ul.f3(new ge2(tk2Var, (byte) 7), 200L);
                        break;
                    }
                }
                break;
            case 16:
                ((oo2) obj).dismiss();
                break;
            case 17:
                sp2 sp2Var = (sp2) obj;
                TLRPC.Chat chat2 = sp2Var.J;
                if (chat2 != null && !chat2.title.equals(((bu0) sp2Var.r.b).getText().toString())) {
                    sp2Var.getMessagesController().A(sp2Var.J.id, ((bu0) sp2Var.r.b).getText().toString(), new np2(sp2Var, b4));
                }
                TLRPC.Chat chat3 = sp2Var.J;
                if (chat3 != null && sp2Var.n != sp2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    sp2Var.J.default_banned_rights.manage_linked_peers = !sp2Var.n;
                    sp2Var.getMessagesController().V4(sp2Var.c, sp2Var.J.default_banned_rights, false, sp2Var);
                }
                sp2Var.finishFragment();
                break;
            case 18:
                ((tp2) obj).dismiss();
                break;
            case 19:
                ((mq2) obj).n.j1.E(0);
                break;
            case 20:
                sq2 sq2Var = ((nq2) obj).r;
                if (!se2.w(27, sq2Var.l1)) {
                    sq2Var.dismiss();
                    break;
                } else {
                    g61 g61Var = sq2Var.n1;
                    if (!g61Var.R) {
                        g61Var.setLoading(true);
                        qh7 s1 = qh7.s1(sq2Var.a);
                        gq2 gq2Var = new gq2(sq2Var, b2);
                        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                        tL_channels_getAdminedPublicChannels.for_community_peer = true;
                        s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new sc(b3), new lg2((Object) s1, (Object) gq2Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 21:
                ((ContactsActivity) obj).l0();
                break;
            case 22:
                ((r23) obj).run();
                break;
            case 23:
                iy9 iy9Var = (iy9) obj;
                jhb jhbVar = (jhb) iy9Var.b;
                a43[] a43VarArr = (a43[]) iy9Var.c;
                jhbVar.a0.w1 = true;
                a43VarArr[0].dismiss();
                jhbVar.h(true);
                break;
            case 24:
                h73 h73Var = (h73) obj;
                if (h73Var.k) {
                    h73Var.d();
                    break;
                }
                break;
            case 25:
                ((osb[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 26:
                ((qy0) ((in6) obj).a).w0.run();
                break;
            case 27:
                to9.o(3, (e) obj);
                break;
            case 28:
                ((rg3) obj).Y0(true);
                break;
            default:
                final hh3 hh3Var = (hh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh3Var.getContext());
                String M0 = fg6.M0(2131752056, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131752054, null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), new td() { // from class: fh3
                    @Override // td
                    public final void r(wd wdVar2, int i5) {
                        byte b5 = b3;
                        hh3 hh3Var2 = hh3Var;
                        switch (b5) {
                            case 0:
                                hh3Var2.dismiss();
                                break;
                            default:
                                hh3Var2.dismiss();
                                e27 e27Var = hh3Var2.Q1;
                                ((d81) e27Var.c).f0(hh3Var2.P1, hh3Var2.S1, hh3Var2.X1);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(fg6.M0(2131752059, null), new td() { // from class: fh3
                    @Override // td
                    public final void r(wd wdVar2, int i5) {
                        byte b5 = b4;
                        hh3 hh3Var2 = hh3Var;
                        switch (b5) {
                            case 0:
                                hh3Var2.dismiss();
                                break;
                            default:
                                hh3Var2.dismiss();
                                e27 e27Var = hh3Var2.Q1;
                                ((d81) e27Var.c).f0(hh3Var2.P1, hh3Var2.S1, hh3Var2.X1);
                                break;
                        }
                    }
                });
                wdVar.show();
                wdVar.k();
                break;
        }
    }

    public /* synthetic */ x91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
