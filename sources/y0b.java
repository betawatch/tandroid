// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    public /* synthetic */ y0b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x02e2, code lost:
    
        if (r2 != null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016e, code lost:
    
        if (si3.n(r15) == dlc.h(r0.a).e()) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique x1;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        long n;
        boolean z6;
        ArrayList<TL_stars.StarsAmount> arrayList;
        long n2;
        String y;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 0;
        byte b4 = 1;
        final s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.onBackPressed();
                break;
            case 1:
                s4bVar.U1();
                break;
            case 2:
                s4bVar.J1(s4bVar.w1());
                break;
            case 3:
                s4bVar.onBackPressed();
                break;
            case 4:
                d4b d4bVar = s4bVar.J2;
                d4bVar.h.e();
                d4bVar.i.e();
                d4bVar.j.e();
                d4bVar.k.e();
                break;
            case 5:
                s4bVar.O1();
                break;
            case 6:
                s0d s0dVar = s4bVar.c3;
                if (s0dVar != null) {
                    s4bVar.dismiss();
                    bm.g3(new zea(s0dVar, b2), 250L);
                    break;
                }
                break;
            case 7:
                s4bVar.c2();
                break;
            case 8:
                s4bVar.O1();
                break;
            case 9:
                if (s4bVar.x1() != null && s4bVar.x1().host_id != null) {
                    s4bVar.P1();
                    break;
                } else {
                    zu2.u(null, 2131749769, s4bVar.j(), R.raw.info, 36);
                    break;
                }
            case 10:
                s4bVar.T2 = true;
                s4bVar.x2(false);
                break;
            case 11:
                s4bVar.T2 = true;
                s4bVar.x2(false);
                break;
            case 12:
                s4bVar.h1();
                break;
            case 13:
                s4bVar.onBackPressed();
                break;
            case 14:
                db9 y2 = s4bVar.W1.d[0].getImageReceiver().y();
                if (y2 != null && !y2.l0) {
                    y2.J(0, false, false);
                    y2.D(false);
                    break;
                }
                break;
            case 15:
                s4bVar.J1(s4bVar.w1());
                break;
            case 16:
                s4bVar.onBackPressed();
                break;
            case 17:
                s4bVar.a2();
                break;
            case 18:
                s4bVar.onBackPressed();
                break;
            case 19:
                s4bVar.Q1(true);
                break;
            case 20:
                s4bVar.dismiss();
                break;
            case 21:
                s4bVar.a2();
                break;
            case 22:
                if (view.getAlpha() >= 1.0f) {
                    o61 o61Var = s4bVar.b2;
                    o61Var.i(hi6.M0(2131749724, null), true, true);
                    o61Var.g(null, true);
                    o61Var.setOnClickListener(new j2b(s4bVar, (byte) 6));
                    s4bVar.W1.i(3, hi6.M0(2131749716, null), hi6.M0(2131749717, null), null);
                    s4bVar.w2(3, true, null);
                    break;
                }
                break;
            case 23:
                if (!s4bVar.b2.R && s4bVar.d1()) {
                    t25 t25Var = s4bVar.e2;
                    if (t25Var == null || !t25Var.isShowing()) {
                        if (v18.p(s4bVar.x1()) && !lj7.s1(s4bVar.a).n4.w0.f) {
                            s4bVar.J1(s4bVar.w1());
                            break;
                        } else {
                            r25 r25Var = new r25();
                            r25Var.a = hi6.M0(2131749684, null);
                            r25Var.e = new l2b(s4bVar, r1, b3);
                            Context context = s4bVar.getContext();
                            int i = s4bVar.a;
                            t25 t25Var2 = new t25(context, i, false, zk0.a(i).b(), null, r25Var, s4bVar.H0);
                            t25[] t25VarArr = {t25Var2};
                            s4bVar.e2 = t25Var2;
                            t25Var2.show();
                            break;
                        }
                    }
                }
                break;
            case 24:
                if (!s4bVar.b2.R) {
                    s4bVar.q2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 25:
                final TL_stars.TL_starGiftUnique x12 = s4bVar.x1();
                if (x12 != null && !TextUtils.isEmpty(x12.slug)) {
                    final boolean z7 = x12.host_id == null;
                    if (s4bVar.u3 == null) {
                        s4bVar.u3 = Boolean.valueOf(!z7);
                    }
                    s4bVar.n2(x12, z7);
                    final int i2 = s4bVar.t3 + 1;
                    s4bVar.t3 = i2;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z7 ? lj7.s1(s4bVar.a).j1(dlc.h(s4bVar.a).e()) : null;
                    displaystargift.slug = x12.slug;
                    ConnectionsManager.getInstance(s4bVar.a).sendRequestTyped(displaystargift, new tc(b3), new qmc() { // from class: e1b
                        @Override // qmc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z8 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            s4b s4bVar2 = s4b.this;
                            if (z8) {
                                s4bVar2.u3 = Boolean.valueOf(z7);
                                return;
                            }
                            if (i2 != s4bVar2.t3) {
                                return;
                            }
                            s4bVar2.n2(x12, s4bVar2.u3.booleanValue());
                            s4bVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 26:
                String r1 = s4bVar.r1();
                TL_stars.TL_starGiftUnique x13 = s4bVar.x1();
                s4bVar.P1.getLocationInWindow(new int[2]);
                s06 I = s06.I(s4bVar.P1, s4bVar.H0, view);
                boolean z8 = (s4bVar.x1() == null || !s4b.D1(s4bVar.a, si3.n(s4bVar.x1().owner_id)) || !(s4bVar.A2 instanceof u6b) || s4bVar.z2 == null || s4bVar.q1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = s4bVar.z2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, hi6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750026 : 2131749821, null), new a1b(s4bVar, (byte) 18), z8);
                I.l(R.drawable.outline_craft, hi6.M0(2131749738, null), new a1b(s4bVar, (byte) 25), s4bVar.a1());
                I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 26), (s4bVar.x1() == null || !s4b.D1(s4bVar.a, si3.n(s4bVar.x1().owner_id)) || s4bVar.x1().resell_amount == null || v18.A(s4bVar.x1())) ? false : true);
                I.l(R.drawable.msg_link, hi6.M0(2131751721, null), new k1b(s4bVar, r1, (byte) 5), r1 != null);
                I.l(R.drawable.msg_share, hi6.M0(2131745093, null), new a1b(s4bVar, (byte) 27), r1 != null);
                if (s4bVar.d3 == null) {
                    int i3 = s4bVar.a;
                    TL_stars.TL_starGiftUnique x14 = s4bVar.x1();
                    if (s4bVar.a3 != null || s4bVar.B1(s4bVar.x1())) {
                        j = 0;
                    } else {
                        TL_stars.TL_starGiftUnique x15 = s4bVar.x1();
                        if (x15 != null && (r15 = x15.host_id) != null) {
                            j = 0;
                            break;
                        } else {
                            j = 0;
                        }
                        z6 = false;
                        HashMap hashMap = d18.a;
                        if (x14 != null && !TextUtils.isEmpty(x14.gift_address) && !TextUtils.isEmpty(x14.owner_address) && !TextUtils.isEmpty(x14.slug) && !z6 && x14.offer_min_amount > j && (((arrayList = x14.resell_amount) == null || arrayList.isEmpty()) && lj7.s1(i3).n4.w0.f)) {
                            n2 = si3.n(x14.owner_id);
                            if ((n2 != j || n2 != dlc.h(i3).e()) && (TextUtils.isEmpty(x14.owner_address) || (y = c.D(i3).y()) == null || !c.b(x14.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, hi6.M0(2131749602, null), new a1b(s4bVar, (byte) 28), z);
                                if (s4bVar.d3 == null) {
                                    HashMap hashMap2 = d18.a;
                                    if (x13 != null && TextUtils.isEmpty(x13.owner_address) && x13.offer_min_stars > 0 && x13.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, hi6.M0(2131749602, null), new a1b(s4bVar, (byte) 29), z2);
                                        x1 = s4bVar.x1();
                                        if (x1 != null && x1.theme_available) {
                                            n = si3.n(x1.owner_id);
                                            long n3 = si3.n(x1.host_id);
                                            if ((n > j && s4b.D1(s4bVar.a, n)) || (n3 > j && s4b.D1(s4bVar.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, hi6.M0(2131749334, null), new k2b(s4bVar, b3), z3);
                                                boolean z9 = s4bVar.a3 != null && s4bVar.y2 && s4bVar.z2 != null && s4b.C1(s4bVar.a, s4bVar.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = s4bVar.z2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, hi6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749917 : 2131750137, null), new a1b(s4bVar, (byte) 12), z9);
                                                if (s4bVar.a3 == null) {
                                                    if (s4bVar.q1() != null) {
                                                        ab7 ab7Var = s4bVar.B2;
                                                        if (ab7Var != null && (message = ab7Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = s4b.D1(s4bVar.a, si3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !v18.p(x13)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                                                                            I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                                                                            I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                                                                            I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                                                                            I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                                                                            I.t = false;
                                                                            I.q0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                                                                            s4bVar.w0(view, I, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = s4bVar.z2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = s4b.D1(s4bVar.a, si3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                                                                    I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                                                                    I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                                                                    I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                                                                    I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                                                                    I.t = false;
                                                                    I.q0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                                                                    s4bVar.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = s4bVar.D2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                                                I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                                                I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                                                I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                                                I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                                                I.t = false;
                                                I.q0 = true;
                                                I.s = (short) 0;
                                                I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                                                s4bVar.w0(view, I, false);
                                            }
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, hi6.M0(2131749334, null), new k2b(s4bVar, b3), z3);
                                        if (s4bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = s4bVar.z2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, hi6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749917 : 2131750137, null), new a1b(s4bVar, (byte) 12), z9);
                                        if (s4bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                                        I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                                        I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                                        I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                                        I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                                        s4bVar.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, hi6.M0(2131749602, null), new a1b(s4bVar, (byte) 29), z2);
                                x1 = s4bVar.x1();
                                if (x1 != null) {
                                    n = si3.n(x1.owner_id);
                                    long n32 = si3.n(x1.host_id);
                                    if (n > j) {
                                        z3 = true;
                                        I.l(R.drawable.msg_colors, hi6.M0(2131749334, null), new k2b(s4bVar, b3), z3);
                                        if (s4bVar.a3 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift222 = s4bVar.z2;
                                        I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, hi6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749917 : 2131750137, null), new a1b(s4bVar, (byte) 12), z9);
                                        if (s4bVar.a3 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                                        I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                                        I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                                        I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                                        I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                                        s4bVar.w0(view, I, false);
                                    }
                                    z3 = true;
                                    I.l(R.drawable.msg_colors, hi6.M0(2131749334, null), new k2b(s4bVar, b3), z3);
                                    if (s4bVar.a3 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift2222 = s4bVar.z2;
                                    I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, hi6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749917 : 2131750137, null), new a1b(s4bVar, (byte) 12), z9);
                                    if (s4bVar.a3 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                                    I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                                    I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                                    I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                                    I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                                    I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                                    I.t = false;
                                    I.q0 = true;
                                    I.s = (short) 0;
                                    I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                                    s4bVar.w0(view, I, false);
                                }
                                z3 = false;
                                I.l(R.drawable.msg_colors, hi6.M0(2131749334, null), new k2b(s4bVar, b3), z3);
                                if (s4bVar.a3 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift22222 = s4bVar.z2;
                                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, hi6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749917 : 2131750137, null), new a1b(s4bVar, (byte) 12), z9);
                                if (s4bVar.a3 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                                I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                                I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                                I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                                I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                                s4bVar.w0(view, I, false);
                            }
                        }
                    }
                    z6 = true;
                    HashMap hashMap3 = d18.a;
                    if (x14 != null) {
                        n2 = si3.n(x14.owner_id);
                        if (n2 != j) {
                        }
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, hi6.M0(2131749602, null), new a1b(s4bVar, (byte) 28), z);
                        if (s4bVar.d3 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, hi6.M0(2131749602, null), new a1b(s4bVar, (byte) 29), z2);
                        x1 = s4bVar.x1();
                        if (x1 != null) {
                        }
                        z3 = false;
                        I.l(R.drawable.msg_colors, hi6.M0(2131749334, null), new k2b(s4bVar, b3), z3);
                        if (s4bVar.a3 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift222222 = s4bVar.z2;
                        I.l((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, hi6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749917 : 2131750137, null), new a1b(s4bVar, (byte) 12), z9);
                        if (s4bVar.a3 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                        I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                        I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                        I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                        I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                        s4bVar.w0(view, I, false);
                    }
                } else {
                    j = 0;
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, hi6.M0(2131749602, null), new a1b(s4bVar, (byte) 28), z);
                if (s4bVar.d3 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, hi6.M0(2131749602, null), new a1b(s4bVar, (byte) 29), z2);
                x1 = s4bVar.x1();
                if (x1 != null) {
                }
                z3 = false;
                I.l(R.drawable.msg_colors, hi6.M0(2131749334, null), new k2b(s4bVar, b3), z3);
                if (s4bVar.a3 != null) {
                }
                TL_stars.SavedStarGift savedStarGift2222222 = s4bVar.z2;
                I.l((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, hi6.M0((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? 2131749917 : 2131750137, null), new a1b(s4bVar, (byte) 12), z9);
                if (s4bVar.a3 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new k2b(s4bVar, b4), z4);
                I.l(R.drawable.menu_transfer, hi6.M0(2131749855, null), new a1b(s4bVar, (byte) 19), s4bVar.a3 == null || (s4bVar.d3 == null && (s4bVar.u2(x13) || s4bVar.E1(x13))));
                I.l(R.drawable.menu_feature_paid, hi6.M0(2131749453, null), new a1b(s4bVar, b2), (s4bVar.c1() || v18.p(x13)) ? false : true);
                I.l(R.drawable.menu_edit_price, hi6.M0(2131750213, null), new a1b(s4bVar, (byte) 21), !s4bVar.c1() && v18.p(x13));
                I.l(R.drawable.msg_delete, hi6.M0(2131750383, null), new a1b(s4bVar, (byte) 22), !s4bVar.c1() && v18.p(x13));
                I.l(R.drawable.msg_view_file, hi6.M0(2131749783, null), new a1b(s4bVar, (byte) 23), (s4bVar.z2 == null || s4bVar.m1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new a1b(s4bVar, (byte) 24), hi6.M0(2131750167, null), s4bVar.b1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r8[0] + s4bVar.s0, -bm.M(2.0f));
                s4bVar.w0(view, I, false);
                break;
            case 27:
                s4bVar.Q1(true);
                break;
            case 28:
                if (!s4bVar.t2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (s4bVar.a3 != null || !s4bVar.u2(s4bVar.x1())) {
                            s4bVar.X1();
                            break;
                        } else {
                            s4bVar.c2();
                            break;
                        }
                    } else {
                        s4bVar.e1();
                        break;
                    }
                }
                break;
            default:
                s4bVar.P1();
                break;
        }
    }
}
