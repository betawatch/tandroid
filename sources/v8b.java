// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v8b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ v8b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0235, code lost:
    
        if (r2 != null) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0201  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        TL_stars.TL_starGiftUnique y1;
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 0;
        byte b4 = 1;
        final pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.onBackPressed();
                break;
            case 1:
                pcbVar.V1();
                break;
            case 2:
                pcbVar.K1(pcbVar.x1());
                break;
            case 3:
                if (!pcbVar.c1()) {
                    pcbVar.s2();
                    break;
                } else {
                    pcbVar.u2();
                    break;
                }
            case 4:
                pcbVar.onBackPressed();
                break;
            case 5:
                pcbVar.P1();
                break;
            case 6:
                bcb bcbVar = pcbVar.M2;
                bcbVar.h.e();
                bcbVar.i.e();
                bcbVar.j.e();
                bcbVar.k.e();
                break;
            case 7:
                fbd fbdVar = pcbVar.g3;
                if (fbdVar != null) {
                    pcbVar.dismiss();
                    cm.g3(new cla(fbdVar, (byte) 26), 250L);
                    break;
                }
                break;
            case 8:
                pcbVar.d2();
                break;
            case 9:
                pcbVar.P1();
                break;
            case 10:
                if (pcbVar.y1() != null && pcbVar.y1().host_id != null) {
                    pcbVar.Q1();
                    break;
                } else {
                    xv2.v(null, 2131749745, pcbVar.j(), R.raw.info, 36);
                    break;
                }
            case 11:
                pcbVar.X2 = true;
                pcbVar.A2(false);
                break;
            case 12:
                pcbVar.X2 = true;
                pcbVar.A2(false);
                break;
            case 13:
                pcbVar.onBackPressed();
                break;
            case 14:
                pcbVar.i1();
                break;
            case 15:
                bi9 x = pcbVar.Z1.d[0].getImageReceiver().x();
                if (x != null && !x.m0) {
                    x.J(0, false, false);
                    x.D(false);
                    break;
                }
                break;
            case 16:
                pcbVar.K1(pcbVar.x1());
                break;
            case 17:
                pcbVar.onBackPressed();
                break;
            case 18:
                pcbVar.b2();
                break;
            case 19:
                pcbVar.onBackPressed();
                break;
            case 20:
                pcbVar.R1(true);
                break;
            case 21:
                pcbVar.dismiss();
                break;
            case 22:
                pcbVar.b2();
                break;
            case 23:
                if (view.getAlpha() >= 1.0f) {
                    f71 f71Var = pcbVar.e2;
                    f71Var.i(on6.M0(2131749700, null), true, true);
                    f71Var.g(null, true);
                    f71Var.setOnClickListener(new hab(pcbVar, (byte) 7));
                    pcbVar.Z1.i(3, on6.M0(2131749692, null), on6.M0(2131749693, null), null);
                    pcbVar.z2(3, true, null);
                    break;
                }
                break;
            case 24:
                if (!pcbVar.e2.U && pcbVar.e1()) {
                    y65 y65Var = pcbVar.h2;
                    if (y65Var == null || !y65Var.isShowing()) {
                        if (j88.p(pcbVar.y1()) && !ep7.s1(pcbVar.a).q4.x0.f) {
                            pcbVar.K1(pcbVar.x1());
                            break;
                        } else {
                            w65 w65Var = new w65();
                            w65Var.a = on6.M0(2131749660, null);
                            w65Var.e = new kab(pcbVar, r1, b3);
                            Context context = pcbVar.getContext();
                            int i = pcbVar.a;
                            y65 y65Var2 = new y65(context, i, false, kl0.a(i).b(), null, w65Var, pcbVar.K0);
                            y65[] y65VarArr = {y65Var2};
                            pcbVar.h2 = y65Var2;
                            y65Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 25:
                if (!pcbVar.e2.U) {
                    pcbVar.t2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 26:
                final TL_stars.TL_starGiftUnique y12 = pcbVar.y1();
                if (y12 != null && !TextUtils.isEmpty(y12.slug)) {
                    final boolean z5 = y12.host_id == null;
                    if (pcbVar.y3 == null) {
                        pcbVar.y3 = Boolean.valueOf(!z5);
                    }
                    pcbVar.o2(y12, z5);
                    final int i2 = pcbVar.x3 + 1;
                    pcbVar.x3 = i2;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z5 ? ep7.s1(pcbVar.a).j1(ztc.h(pcbVar.a).e()) : null;
                    displaystargift.slug = y12.slug;
                    ConnectionsManager.getInstance(pcbVar.a).sendRequestTyped(displaystargift, new tc(b3), new rvc() { // from class: a9b
                        @Override // rvc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z6 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            pcb pcbVar2 = pcb.this;
                            if (z6) {
                                pcbVar2.y3 = Boolean.valueOf(z5);
                                return;
                            }
                            if (i2 != pcbVar2.x3) {
                                return;
                            }
                            pcbVar2.o2(y12, pcbVar2.y3.booleanValue());
                            pcbVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 27:
                String s1 = pcbVar.s1();
                TL_stars.TL_starGiftUnique y13 = pcbVar.y1();
                abb abbVar = pcbVar.S1;
                abbVar.getLocationInWindow(new int[2]);
                y56 I = y56.I(abbVar, pcbVar.K0, view);
                boolean z6 = (pcbVar.y1() == null || !pcb.E1(pcbVar.a, gl3.n(pcbVar.y1().owner_id)) || !(pcbVar.D2 instanceof reb) || pcbVar.C2 == null || pcbVar.r1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = pcbVar.C2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, on6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750002 : 2131749797, null), new u8b(pcbVar, (byte) 18), z6);
                I.l(R.drawable.outline_craft, on6.M0(2131749714, null), new u8b(pcbVar, (byte) 25), pcbVar.a1());
                I.l(R.drawable.menu_edit_price, on6.M0(2131750189, null), new u8b(pcbVar, b2), (pcbVar.y1() == null || !pcb.E1(pcbVar.a, gl3.n(pcbVar.y1().owner_id)) || pcbVar.y1().resell_amount == null || j88.A(pcbVar.y1())) ? false : true);
                I.l(R.drawable.msg_link, on6.M0(2131751721, null), new f9b(pcbVar, s1, (byte) 5), s1 != null);
                I.l(R.drawable.msg_share, on6.M0(2131745057, null), new u8b(pcbVar, (byte) 27), s1 != null);
                I.l(R.drawable.input_suggest_paid_24, on6.M0(2131749578, null), new u8b(pcbVar, (byte) 28), pcbVar.c1());
                if (pcbVar.h3 == null) {
                    HashMap hashMap = r78.a;
                    if (y13 != null && TextUtils.isEmpty(y13.owner_address) && y13.offer_min_stars > 0 && y13.owner_id != null) {
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, on6.M0(2131749578, null), new u8b(pcbVar, (byte) 29), z);
                        y1 = pcbVar.y1();
                        if (y1 == null && y1.theme_available) {
                            long n = gl3.n(y1.owner_id);
                            j = 0;
                            long n2 = gl3.n(y1.host_id);
                            if ((n > 0 && pcb.E1(pcbVar.a, n)) || (n2 > 0 && pcb.E1(pcbVar.a, n2))) {
                                z2 = true;
                                I.l(R.drawable.msg_colors, on6.M0(2131749310, null), new jab(pcbVar, b3), z2);
                                boolean z7 = pcbVar.e3 != null && pcbVar.B2 && pcbVar.C2 != null && pcb.D1(pcbVar.a, pcbVar.R1);
                                TL_stars.SavedStarGift savedStarGift2 = pcbVar.C2;
                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, on6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749893 : 2131750113, null), new u8b(pcbVar, (byte) 13), z7);
                                if (pcbVar.e3 == null) {
                                    if (pcbVar.r1() != null) {
                                        ug7 ug7Var = pcbVar.E2;
                                        if (ug7Var != null && (message = ug7Var.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                        z4 = pcb.E1(pcbVar.a, gl3.n(tL_starGiftUnique.owner_id));
                                                        if (z4 && !j88.p(y13)) {
                                                            z3 = true;
                                                            I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new jab(pcbVar, b4), z3);
                                                            I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new u8b(pcbVar, (byte) 19), pcbVar.e3 == null || (pcbVar.h3 == null && (pcbVar.x2(y13) || pcbVar.F1(y13))));
                                                            I.l(R.drawable.menu_feature_paid, on6.M0(2131749429, null), new u8b(pcbVar, (byte) 20), (pcbVar.d1() || j88.p(y13)) ? false : true);
                                                            I.l(R.drawable.menu_edit_price, on6.M0(2131750189, null), new u8b(pcbVar, (byte) 21), !pcbVar.d1() && j88.p(y13));
                                                            I.l(R.drawable.msg_delete, on6.M0(2131750359, null), new u8b(pcbVar, (byte) 22), !pcbVar.d1() && j88.p(y13));
                                                            I.l(R.drawable.msg_view_file, on6.M0(2131749759, null), new u8b(pcbVar, (byte) 23), (pcbVar.C2 == null || pcbVar.n1() == j) ? false : true);
                                                            I.m(R.drawable.msg_delete, new u8b(pcbVar, (byte) 24), on6.M0(2131750143, null), pcbVar.b1(), true);
                                                            I.t = false;
                                                            I.q0 = true;
                                                            I.s = (short) 0;
                                                            I.d0(r8[0] + pcbVar.v0, -cm.M(2.0f));
                                                            pcbVar.v0(view, I, false);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift3 = pcbVar.C2;
                                        if (savedStarGift3 != null) {
                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                z4 = pcb.E1(pcbVar.a, gl3.n(tL_starGiftUnique.owner_id));
                                                if (z4) {
                                                    z3 = true;
                                                    I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new jab(pcbVar, b4), z3);
                                                    I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new u8b(pcbVar, (byte) 19), pcbVar.e3 == null || (pcbVar.h3 == null && (pcbVar.x2(y13) || pcbVar.F1(y13))));
                                                    I.l(R.drawable.menu_feature_paid, on6.M0(2131749429, null), new u8b(pcbVar, (byte) 20), (pcbVar.d1() || j88.p(y13)) ? false : true);
                                                    I.l(R.drawable.menu_edit_price, on6.M0(2131750189, null), new u8b(pcbVar, (byte) 21), !pcbVar.d1() && j88.p(y13));
                                                    I.l(R.drawable.msg_delete, on6.M0(2131750359, null), new u8b(pcbVar, (byte) 22), !pcbVar.d1() && j88.p(y13));
                                                    I.l(R.drawable.msg_view_file, on6.M0(2131749759, null), new u8b(pcbVar, (byte) 23), (pcbVar.C2 == null || pcbVar.n1() == j) ? false : true);
                                                    I.m(R.drawable.msg_delete, new u8b(pcbVar, (byte) 24), on6.M0(2131750143, null), pcbVar.b1(), true);
                                                    I.t = false;
                                                    I.q0 = true;
                                                    I.s = (short) 0;
                                                    I.d0(r8[0] + pcbVar.v0, -cm.M(2.0f));
                                                    pcbVar.v0(view, I, false);
                                                }
                                            }
                                        }
                                        tL_starGiftUnique = pcbVar.G2;
                                        break;
                                    }
                                    z4 = false;
                                    if (z4) {
                                    }
                                }
                                z3 = false;
                                I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new jab(pcbVar, b4), z3);
                                I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new u8b(pcbVar, (byte) 19), pcbVar.e3 == null || (pcbVar.h3 == null && (pcbVar.x2(y13) || pcbVar.F1(y13))));
                                I.l(R.drawable.menu_feature_paid, on6.M0(2131749429, null), new u8b(pcbVar, (byte) 20), (pcbVar.d1() || j88.p(y13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, on6.M0(2131750189, null), new u8b(pcbVar, (byte) 21), !pcbVar.d1() && j88.p(y13));
                                I.l(R.drawable.msg_delete, on6.M0(2131750359, null), new u8b(pcbVar, (byte) 22), !pcbVar.d1() && j88.p(y13));
                                I.l(R.drawable.msg_view_file, on6.M0(2131749759, null), new u8b(pcbVar, (byte) 23), (pcbVar.C2 == null || pcbVar.n1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new u8b(pcbVar, (byte) 24), on6.M0(2131750143, null), pcbVar.b1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + pcbVar.v0, -cm.M(2.0f));
                                pcbVar.v0(view, I, false);
                            }
                        } else {
                            j = 0;
                        }
                        z2 = false;
                        I.l(R.drawable.msg_colors, on6.M0(2131749310, null), new jab(pcbVar, b3), z2);
                        if (pcbVar.e3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift22 = pcbVar.C2;
                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, on6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749893 : 2131750113, null), new u8b(pcbVar, (byte) 13), z7);
                        if (pcbVar.e3 == null) {
                        }
                        z3 = false;
                        I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new jab(pcbVar, b4), z3);
                        I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new u8b(pcbVar, (byte) 19), pcbVar.e3 == null || (pcbVar.h3 == null && (pcbVar.x2(y13) || pcbVar.F1(y13))));
                        I.l(R.drawable.menu_feature_paid, on6.M0(2131749429, null), new u8b(pcbVar, (byte) 20), (pcbVar.d1() || j88.p(y13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, on6.M0(2131750189, null), new u8b(pcbVar, (byte) 21), !pcbVar.d1() && j88.p(y13));
                        I.l(R.drawable.msg_delete, on6.M0(2131750359, null), new u8b(pcbVar, (byte) 22), !pcbVar.d1() && j88.p(y13));
                        I.l(R.drawable.msg_view_file, on6.M0(2131749759, null), new u8b(pcbVar, (byte) 23), (pcbVar.C2 == null || pcbVar.n1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new u8b(pcbVar, (byte) 24), on6.M0(2131750143, null), pcbVar.b1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + pcbVar.v0, -cm.M(2.0f));
                        pcbVar.v0(view, I, false);
                    }
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, on6.M0(2131749578, null), new u8b(pcbVar, (byte) 29), z);
                y1 = pcbVar.y1();
                if (y1 == null) {
                }
                j = 0;
                z2 = false;
                I.l(R.drawable.msg_colors, on6.M0(2131749310, null), new jab(pcbVar, b3), z2);
                if (pcbVar.e3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift222 = pcbVar.C2;
                I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, on6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749893 : 2131750113, null), new u8b(pcbVar, (byte) 13), z7);
                if (pcbVar.e3 == null) {
                }
                z3 = false;
                I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new jab(pcbVar, b4), z3);
                I.l(R.drawable.menu_transfer, on6.M0(2131749831, null), new u8b(pcbVar, (byte) 19), pcbVar.e3 == null || (pcbVar.h3 == null && (pcbVar.x2(y13) || pcbVar.F1(y13))));
                I.l(R.drawable.menu_feature_paid, on6.M0(2131749429, null), new u8b(pcbVar, (byte) 20), (pcbVar.d1() || j88.p(y13)) ? false : true);
                I.l(R.drawable.menu_edit_price, on6.M0(2131750189, null), new u8b(pcbVar, (byte) 21), !pcbVar.d1() && j88.p(y13));
                I.l(R.drawable.msg_delete, on6.M0(2131750359, null), new u8b(pcbVar, (byte) 22), !pcbVar.d1() && j88.p(y13));
                I.l(R.drawable.msg_view_file, on6.M0(2131749759, null), new u8b(pcbVar, (byte) 23), (pcbVar.C2 == null || pcbVar.n1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new u8b(pcbVar, (byte) 24), on6.M0(2131750143, null), pcbVar.b1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + pcbVar.v0, -cm.M(2.0f));
                pcbVar.v0(view, I, false);
                break;
            case 28:
                pcbVar.R1(true);
                break;
            default:
                if (!pcbVar.w2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (pcbVar.e3 != null || !pcbVar.x2(pcbVar.y1())) {
                            pcbVar.Y1();
                            break;
                        } else {
                            pcbVar.d2();
                            break;
                        }
                    } else {
                        pcbVar.f1();
                        break;
                    }
                }
                break;
        }
    }
}
