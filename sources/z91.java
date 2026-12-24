// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z91(y63 y63Var, vh9 vh9Var, f81 f81Var) {
        this.a = (byte) 25;
        this.b = vh9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        hx5 hx5Var;
        hx5 hx5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        byte b4 = 0;
        byte b5 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                da1 da1Var = (da1) ((ba1) obj).f;
                da1Var.P = !da1Var.P;
                da1Var.I0(true);
                da1Var.G0();
                break;
            case 1:
                ra1 ra1Var = (ra1) obj;
                switch (ra1Var.f) {
                    case 0:
                        ((sa1) ra1Var.h).r.J.h(null, (ga1) ra1Var.getTag(), true);
                        break;
                    default:
                        ((xa1) ra1Var.h).n.J.h(null, (ga1) ra1Var.getTag(), true);
                        break;
                }
            case 2:
                ((us7) obj).run();
                break;
            case 3:
                yj9 yj9Var = (yj9) ((ir0) obj).e;
                if (!yj9Var.b()) {
                    yj9Var.setProgress(0.0f);
                    yj9Var.d();
                    break;
                }
                break;
            case 4:
                pd1 pd1Var = (pd1) obj;
                CameraView cameraView = pd1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) pd1Var.w.getBackground();
                    AnimatorSet animatorSet = pd1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        pd1Var.x = null;
                    }
                    pd1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, up.e, pd1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new id1(pd1Var, b5));
                    pd1Var.x.playTogether(ofInt);
                    pd1Var.x.setDuration(200L);
                    pd1Var.x.setInterpolator(m93.f);
                    pd1Var.x.addListener(new q01(pd1Var, b3));
                    pd1Var.x.start();
                    Object tag = pd1Var.w.getTag();
                    ImageView imageView = pd1Var.w;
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
            case 5:
                te1 te1Var = (te1) obj;
                ne1 ne1Var = te1Var.f;
                ne1Var.l();
                ne1Var.m(true);
                le1 le1Var = te1Var.g0;
                cn.r(le1Var);
                le1Var.run();
                break;
            case 6:
                xe1 xe1Var = (xe1) obj;
                pq7.f1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(xe1Var.getContext(), new cb3());
                a1Var.l1(xe1Var.f.getText());
                a1Var.d2 = new hj2(xe1Var, (byte) 11);
                a1Var.j1(0L, true, new j32(xe1Var, b2));
                a1Var.show();
                break;
            case 7:
                ((jvb) obj).B();
                break;
            case 8:
                ((om7) obj).run();
                break;
            case 9:
                ((al1) obj).I0();
                break;
            case 10:
                yx1 yx1Var = ((ot1) obj).b;
                yx1Var.n0.p();
                f71 f71Var = yx1Var.c2;
                if (f71Var != null) {
                    f71Var.U0(0, null);
                }
                yx1Var.ta();
                break;
            case 11:
                yx1 yx1Var2 = ((ix1) obj).a;
                hx5Var = ((e) yx1Var2).parentLayout;
                if (hx5Var != null) {
                    hx5Var2 = ((e) yx1Var2).parentLayout;
                    ((ActionBarLayout) hx5Var2).p();
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((fz1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 13:
                ((h82) obj).N.U(null, null);
                break;
            case 14:
                qb2 qb2Var = (qb2) obj;
                qb2Var.W(true, 0, 0, 0L, false);
                fk7 fk7Var = qb2Var.o0;
                if (fk7Var != null) {
                    fk7Var.f(true);
                    qb2Var.o0 = null;
                    break;
                }
                break;
            case 15:
                de2 de2Var = (de2) obj;
                de2Var.w.setProgress(0.0f);
                de2Var.w.d();
                break;
            case 16:
                ((ci2) obj).e.w0(true);
                break;
            case 17:
                pn2 pn2Var = (pn2) obj;
                if (!pn2Var.t1) {
                    int i = pn2Var.s1;
                    if (i != pn2Var.r1) {
                        pn2Var.t1 = true;
                        int i2 = 70;
                        if (i == 3) {
                            b4 = 2678400;
                        } else if (i == 2) {
                            b4 = 604800;
                        } else if (i == 1) {
                            b4 = 86400;
                        } else {
                            i2 = 71;
                        }
                        int i3 = i2;
                        aj1 aj1Var = pn2Var.u1.a;
                        pq7 messagesController = aj1Var.getMessagesController();
                        TLRPC.Chat chat = aj1Var.f;
                        messagesController.a5(b4, -chat.id);
                        TLRPC.ChatFull O0 = aj1Var.getMessagesController().O0(chat.id);
                        if (O0 != null) {
                            aj1Var.x.k(-chat.id, i3, null, Integer.valueOf(O0.ttl_period), null, null);
                        }
                    }
                    if (!pn2Var.t1) {
                        pn2Var.dismiss();
                        break;
                    } else {
                        cn.h3(new mg2(pn2Var, (byte) 8), 200L);
                        break;
                    }
                }
                break;
            case 18:
                ((mr2) obj).dismiss();
                break;
            case 19:
                qs2 qs2Var = (qs2) obj;
                TLRPC.Chat chat2 = qs2Var.M;
                if (chat2 != null && !chat2.title.equals(((ad) qs2Var.r.b).getText().toString())) {
                    qs2Var.getMessagesController().A(qs2Var.M.id, ((ad) qs2Var.r.b).getText().toString(), new ls2(qs2Var, b5));
                }
                TLRPC.Chat chat3 = qs2Var.M;
                if (chat3 != null && qs2Var.n != qs2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    qs2Var.M.default_banned_rights.manage_linked_peers = !qs2Var.n;
                    qs2Var.getMessagesController().Z4(qs2Var.c, qs2Var.M.default_banned_rights, false, qs2Var);
                }
                qs2Var.finishFragment();
                break;
            case 20:
                ((rs2) obj).dismiss();
                break;
            case 21:
                ((kt2) obj).n.m1.E(0);
                break;
            case 22:
                qt2 qt2Var = ((lt2) obj).r;
                if (!hh2.w(27, qt2Var.o1)) {
                    qt2Var.dismiss();
                    break;
                } else {
                    f81 f81Var = qt2Var.q1;
                    if (!f81Var.U) {
                        f81Var.setLoading(true);
                        pq7 v1 = pq7.v1(qt2Var.a);
                        ft2 ft2Var = new ft2(qt2Var, b2);
                        TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
                        tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
                        v1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new oc(b4), new ej2((Object) v1, (Object) ft2Var, (byte) 29));
                        break;
                    }
                }
                break;
            case 23:
                ((ContactsActivity) obj).s0();
                break;
            case 24:
                ((p53) obj).run();
                break;
            case 25:
                vh9 vh9Var = (vh9) obj;
                rtb rtbVar = (rtb) vh9Var.b;
                y63[] y63VarArr = (y63[]) vh9Var.c;
                rtbVar.d0.z1 = true;
                y63VarArr[0].dismiss();
                rtbVar.h(true);
                break;
            case 26:
                ga3 ga3Var = (ga3) obj;
                if (ga3Var.k) {
                    ga3Var.d();
                    break;
                }
                break;
            case 27:
                ((g5c[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 28:
                ((i01) ((fxd) obj).b).z0.run();
                break;
            default:
                xyb.s(3, (e) obj);
                break;
        }
    }

    public /* synthetic */ z91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
