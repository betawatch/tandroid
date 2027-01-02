// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x71 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x71(d13 d13Var, qe9 qe9Var, e61 e61Var) {
        this.a = (byte) 25;
        this.b = qe9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        hm5 hm5Var;
        hm5 hm5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                b81 b81Var = (b81) ((z71) obj).f;
                b81Var.P = !b81Var.P;
                b81Var.I0(true);
                b81Var.G0();
                break;
            case 1:
                p81 p81Var = (p81) obj;
                switch (p81Var.f) {
                    case 0:
                        ((q81) p81Var.h).r.J.r(null, (e81) p81Var.getTag(), true);
                        break;
                    default:
                        ((v81) p81Var.h).n.J.r(null, (e81) p81Var.getTag(), true);
                        break;
                }
            case 2:
                ((ce7) obj).run();
                break;
            case 3:
                p39 p39Var = (p39) ((up0) obj).e;
                if (!p39Var.b()) {
                    p39Var.setProgress(0.0f);
                    p39Var.d();
                    break;
                }
                break;
            case 4:
                hb1 hb1Var = (hb1) obj;
                CameraView cameraView = hb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) hb1Var.w.getBackground();
                    AnimatorSet animatorSet = hb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        hb1Var.x = null;
                    }
                    hb1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, hp.e, hb1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new ab1(hb1Var, b4));
                    hb1Var.x.playTogether(ofInt);
                    hb1Var.x.setDuration(200L);
                    hb1Var.x.setInterpolator(q33.f);
                    hb1Var.x.addListener(new cz0(hb1Var, b2));
                    hb1Var.x.start();
                    Object tag = hb1Var.w.getTag();
                    ImageView imageView = hb1Var.w;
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
                kc1 kc1Var = (kc1) obj;
                fc1 fc1Var = kc1Var.f;
                fc1Var.l();
                fc1Var.m(true);
                dc1 dc1Var = kc1Var.g0;
                pm.r(dc1Var);
                dc1Var.run();
                break;
            case 6:
                oc1 oc1Var = (oc1) obj;
                rd7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(oc1Var.getContext(), new e53());
                a1Var.l1(oc1Var.f.getText());
                a1Var.d2 = new fe2(oc1Var, (byte) 11);
                a1Var.j1(0L, true, new rz1(oc1Var, b2));
                a1Var.show();
                break;
            case 7:
                ((v8b) obj).B();
                break;
            case 8:
                ((v97) obj).run();
                break;
            case 9:
                ((mi1) obj).I0();
                break;
            case 10:
                ku1 ku1Var = (ku1) ((wq1) obj).c;
                ku1Var.n0.p();
                f51 f51Var = ku1Var.c2;
                if (f51Var != null) {
                    f51Var.U0(0, null);
                }
                ku1Var.xa();
                break;
            case 11:
                ku1 ku1Var2 = ((wt1) obj).a;
                hm5Var = ((e) ku1Var2).parentLayout;
                if (hm5Var != null) {
                    hm5Var2 = ((e) ku1Var2).parentLayout;
                    ((ActionBarLayout) hm5Var2).p();
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((qv1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 13:
                ((k42) obj).N.V(null, null);
                break;
            case 14:
                k72 k72Var = (k72) obj;
                k72Var.W(true, 0, 0, 0L, false);
                h77 h77Var = k72Var.o0;
                if (h77Var != null) {
                    h77Var.f(true);
                    k72Var.o0 = null;
                    break;
                }
                break;
            case 15:
                q92 q92Var = (q92) obj;
                q92Var.w.setProgress(0.0f);
                q92Var.w.d();
                break;
            case 16:
                ((hd2) ((gd2) obj).f).w0(true);
                break;
            case 17:
                ki2 ki2Var = (ki2) obj;
                if (!ki2Var.t1) {
                    int i = ki2Var.s1;
                    if (i != ki2Var.r1) {
                        ki2Var.t1 = true;
                        int i2 = 70;
                        if (i == 3) {
                            b3 = 2678400;
                        } else if (i == 2) {
                            b3 = 604800;
                        } else if (i == 1) {
                            b3 = 86400;
                        } else {
                            i2 = 71;
                        }
                        int i3 = i2;
                        pg1 pg1Var = (pg1) ki2Var.u1.a;
                        rd7 messagesController = pg1Var.getMessagesController();
                        jlb jlbVar = pg1Var.f;
                        messagesController.a5(b3, -jlbVar.id);
                        nlb P0 = pg1Var.getMessagesController().P0(jlbVar.id);
                        if (P0 != null) {
                            pg1Var.x.k(-jlbVar.id, i3, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (!ki2Var.t1) {
                        ki2Var.dismiss();
                        break;
                    } else {
                        pm.i3(new w82(ki2Var, (byte) 9), 200L);
                        break;
                    }
                }
                break;
            case 18:
                ((gm2) obj).dismiss();
                break;
            case 19:
                kn2 kn2Var = (kn2) obj;
                jlb jlbVar2 = kn2Var.M;
                if (jlbVar2 != null && !jlbVar2.title.equals(((yc) kn2Var.r.b).getText().toString())) {
                    kn2Var.getMessagesController().A(kn2Var.M.id, ((yc) kn2Var.r.b).getText().toString(), new fn2(kn2Var, b4));
                }
                jlb jlbVar3 = kn2Var.M;
                if (jlbVar3 != null && kn2Var.n != kn2Var.h) {
                    if (jlbVar3.default_banned_rights == null) {
                        jlbVar3.default_banned_rights = new mlb();
                    }
                    kn2Var.M.default_banned_rights.manage_linked_peers = !kn2Var.n;
                    kn2Var.getMessagesController().Z4(kn2Var.c, kn2Var.M.default_banned_rights, false, kn2Var);
                }
                kn2Var.finishFragment();
                break;
            case 20:
                ((ln2) obj).dismiss();
                break;
            case 21:
                ((do2) obj).n.m1.E(0);
                break;
            case 22:
                jo2 jo2Var = ((eo2) obj).r;
                if (!lc2.w(27, jo2Var.o1)) {
                    jo2Var.dismiss();
                    break;
                } else {
                    e61 e61Var = jo2Var.q1;
                    if (!e61Var.U) {
                        e61Var.setLoading(true);
                        rd7 w1 = rd7.w1(jo2Var.a);
                        yn2 yn2Var = new yn2(jo2Var, b2);
                        u2e u2eVar = new u2e();
                        u2eVar.for_community_peer = true;
                        w1.getConnectionsManager().sendRequestTyped(u2eVar, new mc(b3), new de2((Object) w1, (Object) yn2Var, (byte) 29));
                        break;
                    }
                }
                break;
            case 23:
                ((ContactsActivity) obj).t0();
                break;
            case 24:
                ((yz2) obj).run();
                break;
            case 25:
                qe9 qe9Var = (qe9) obj;
                e7b e7bVar = (e7b) qe9Var.b;
                d13[] d13VarArr = (d13[]) qe9Var.c;
                e7bVar.d0.z1 = true;
                d13VarArr[0].dismiss();
                e7bVar.h(true);
                break;
            case 26:
                j43 j43Var = (j43) obj;
                if (j43Var.k) {
                    j43Var.d();
                    break;
                }
                break;
            case 27:
                ((ase[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 28:
                ((ny0) ((t25) obj).a).z0.run();
                break;
            default:
                dja.r(3, (e) obj);
                break;
        }
    }

    public /* synthetic */ x71(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
