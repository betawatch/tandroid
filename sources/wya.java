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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    public /* synthetic */ wya(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0277, code lost:
    
        if (ai3.n(r15) == uic.h(r0.a).e()) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x03ed, code lost:
    
        if (r2 != null) goto L226;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        long j;
        boolean z;
        boolean z2;
        TL_stars.TL_starGiftUnique v1;
        boolean z3;
        boolean z4;
        boolean z5;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        TLRPC.Message message;
        long n;
        Object[] objArr;
        ArrayList<TL_stars.StarsAmount> arrayList;
        long n2;
        String y;
        int i;
        TLRPC.Message message2;
        TLRPC.Message message3;
        byte b = this.a;
        int i2 = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        final m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.H1();
                break;
            case 1:
                m2bVar.onBackPressed();
                break;
            case 2:
                y1b y1bVar = m2bVar.G2;
                y1bVar.h.e();
                y1bVar.i.e();
                y1bVar.j.e();
                y1bVar.k.e();
                break;
            case 3:
                m2bVar.M1();
                break;
            case 4:
                gyc gycVar = m2bVar.Y2;
                if (gycVar != null) {
                    m2bVar.dismiss();
                    ul.f3(new kna((Object) gycVar, (byte) 13), 250L);
                    break;
                }
                break;
            case 5:
                m2bVar.a2();
                break;
            case 6:
                m2bVar.M1();
                break;
            case 7:
                if (m2bVar.v1() != null && m2bVar.v1().host_id != null) {
                    m2bVar.N1();
                    break;
                } else {
                    gu2.u(null, 2131749771, m2bVar.j(), R.raw.info, 36);
                    break;
                }
            case 8:
                m2bVar.P2 = true;
                m2bVar.v2(false);
                break;
            case 9:
                m2bVar.P2 = true;
                m2bVar.v2(false);
                break;
            case 10:
                m2bVar.onBackPressed();
                break;
            case 11:
                m2bVar.g1();
                break;
            case 12:
                m2bVar.H1();
                break;
            case 13:
                m2bVar.onBackPressed();
                break;
            case 14:
                m2bVar.Y1();
                break;
            case 15:
                m2bVar.onBackPressed();
                break;
            case 16:
                m2bVar.O1(true);
                break;
            case 17:
                m2bVar.dismiss();
                break;
            case 18:
                m2bVar.Y1();
                break;
            case 19:
                if (view.getAlpha() >= 1.0f) {
                    g61 g61Var = m2bVar.b2;
                    g61Var.i(fg6.M0(2131749726, null), true, true);
                    g61Var.g(null, true);
                    g61Var.setOnClickListener(new o0b(m2bVar, (byte) 2));
                    m2bVar.W1.i(3, fg6.M0(2131749718, null), fg6.M0(2131749719, null), null);
                    m2bVar.u2(3, true, null);
                    break;
                }
                break;
            case 20:
                if (!m2bVar.b2.R) {
                    m2bVar.n2.a(!r0.a.q, true);
                    break;
                }
                break;
            case 21:
                final TL_stars.TL_starGiftUnique v12 = m2bVar.v1();
                if (v12 != null && !TextUtils.isEmpty(v12.slug)) {
                    final boolean z6 = v12.host_id == null;
                    if (m2bVar.q3 == null) {
                        m2bVar.q3 = Boolean.valueOf(!z6);
                    }
                    m2bVar.l2(v12, z6);
                    final int i3 = m2bVar.p3 + 1;
                    m2bVar.p3 = i3;
                    TL_stars.displayStarGift displaystargift = new TL_stars.displayStarGift();
                    displaystargift.peer = z6 ? qh7.s1(m2bVar.a).j1(uic.h(m2bVar.a).e()) : null;
                    displaystargift.slug = v12.slug;
                    ConnectionsManager.getInstance(m2bVar.a).sendRequestTyped(displaystargift, new sc(objArr2 == true ? 1 : 0), new fkc() { // from class: cza
                        @Override // fkc
                        public final void a(Object obj, Object obj2) {
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            boolean z7 = ((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue;
                            m2b m2bVar2 = m2b.this;
                            if (z7) {
                                m2bVar2.q3 = Boolean.valueOf(z6);
                                return;
                            }
                            if (i3 != m2bVar2.p3) {
                                return;
                            }
                            m2bVar2.l2(v12, m2bVar2.q3.booleanValue());
                            m2bVar2.j().f0(tL_error != null ? tL_error.text : "NULL_ERROR", false);
                        }
                    });
                    break;
                }
                break;
            case 22:
                String q1 = m2bVar.q1();
                TL_stars.TL_starGiftUnique v13 = m2bVar.v1();
                m2bVar.P1.getLocationInWindow(new int[2]);
                sy5 I = sy5.I(m2bVar.P1, m2bVar.H0, view);
                boolean z7 = (m2bVar.v1() == null || !m2b.B1(m2bVar.a, ai3.n(m2bVar.v1().owner_id)) || !(m2bVar.x2 instanceof o4b) || m2bVar.w2 == null || m2bVar.p1() == null) ? false : true;
                TL_stars.SavedStarGift savedStarGift = m2bVar.w2;
                I.l((savedStarGift == null || !savedStarGift.pinned_to_top) ? R.drawable.msg_pin : R.drawable.msg_unpin, fg6.M0((savedStarGift == null || !savedStarGift.pinned_to_top) ? 2131750029 : 2131749823, null), new yya(m2bVar, (byte) 17), z7);
                I.l(R.drawable.outline_craft, fg6.M0(2131749740, null), new yya(m2bVar, (byte) 24), m2bVar.a1());
                I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 25), (m2bVar.v1() == null || !m2b.B1(m2bVar.a, ai3.n(m2bVar.v1().owner_id)) || m2bVar.v1().resell_amount == null || wz7.z(m2bVar.v1())) ? false : true);
                I.l(R.drawable.msg_link, fg6.M0(2131751720, null), new iza(m2bVar, q1, (byte) 5), q1 != null);
                I.l(R.drawable.msg_share, fg6.M0(2131745132, null), new yya(m2bVar, (byte) 26), q1 != null);
                if (m2bVar.Z2 == null) {
                    int i4 = m2bVar.a;
                    TL_stars.TL_starGiftUnique v14 = m2bVar.v1();
                    if (m2bVar.W2 != null || m2bVar.z1(m2bVar.v1())) {
                        j = 0;
                    } else {
                        TL_stars.TL_starGiftUnique v15 = m2bVar.v1();
                        if (v15 != null && (r15 = v15.host_id) != null) {
                            j = 0;
                            break;
                        } else {
                            j = 0;
                        }
                        objArr = false;
                        HashMap hashMap = jz7.a;
                        if (v14 != null && !TextUtils.isEmpty(v14.gift_address) && !TextUtils.isEmpty(v14.owner_address) && !TextUtils.isEmpty(v14.slug) && objArr == false && v14.offer_min_amount > j && (((arrayList = v14.resell_amount) == null || arrayList.isEmpty()) && qh7.s1(i4).n4.x0.f)) {
                            n2 = ai3.n(v14.owner_id);
                            if ((n2 != j || n2 != uic.h(i4).e()) && (TextUtils.isEmpty(v14.owner_address) || (y = c.D(i4).y()) == null || !c.b(v14.owner_address, y))) {
                                z = true;
                                I.l(R.drawable.input_suggest_paid_24, fg6.M0(2131749625, null), new yya(m2bVar, (byte) 27), z);
                                if (m2bVar.Z2 == null) {
                                    HashMap hashMap2 = jz7.a;
                                    if (v13 != null && TextUtils.isEmpty(v13.owner_address) && v13.offer_min_stars > 0 && v13.owner_id != null) {
                                        z2 = true;
                                        I.l(R.drawable.input_suggest_paid_24, fg6.M0(2131749625, null), new yya(m2bVar, (byte) 28), z2);
                                        v1 = m2bVar.v1();
                                        if (v1 != null && v1.theme_available) {
                                            n = ai3.n(v1.owner_id);
                                            long n3 = ai3.n(v1.host_id);
                                            if ((n > j && m2b.B1(m2bVar.a, n)) || (n3 > j && m2b.B1(m2bVar.a, n3))) {
                                                z3 = true;
                                                I.l(R.drawable.msg_colors, fg6.M0(2131749360, null), new yya(m2bVar, (byte) 29), z3);
                                                boolean z8 = m2bVar.W2 != null && m2bVar.v2 && m2bVar.w2 != null && m2b.A1(m2bVar.a, m2bVar.O1);
                                                TL_stars.SavedStarGift savedStarGift2 = m2bVar.w2;
                                                I.l((savedStarGift2 != null || savedStarGift2.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fg6.M0((savedStarGift2 != null || savedStarGift2.unsaved) ? 2131749919 : 2131750140, null), new yya(m2bVar, (byte) 12), z8);
                                                if (m2bVar.W2 == null) {
                                                    if (m2bVar.p1() != null) {
                                                        k97 k97Var = m2bVar.y2;
                                                        if (k97Var != null && (message = k97Var.k) != null) {
                                                            TLRPC.MessageAction messageAction = message.action;
                                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                                                                if ((tL_messageActionStarGiftUnique.flags & 16) != 0) {
                                                                    TL_stars.StarGift starGift = tL_messageActionStarGiftUnique.gift;
                                                                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                                                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                                                        z5 = m2b.B1(m2bVar.a, ai3.n(tL_starGiftUnique.owner_id));
                                                                        if (z5 && !wz7.o(v13)) {
                                                                            z4 = true;
                                                                            I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                                                                            I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                                                                            I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                                                                            I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                                                                            I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                                                                            I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                                                                            I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                                                                            I.t = false;
                                                                            I.q0 = true;
                                                                            I.s = (short) 0;
                                                                            I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                                                                            m2bVar.w0(view, I, false);
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        TL_stars.SavedStarGift savedStarGift3 = m2bVar.w2;
                                                        if (savedStarGift3 != null) {
                                                            TL_stars.StarGift starGift2 = savedStarGift3.gift;
                                                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                                                z5 = m2b.B1(m2bVar.a, ai3.n(tL_starGiftUnique.owner_id));
                                                                if (z5) {
                                                                    z4 = true;
                                                                    I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                                                                    I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                                                                    I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                                                                    I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                                                                    I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                                                                    I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                                                                    I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                                                                    I.t = false;
                                                                    I.q0 = true;
                                                                    I.s = (short) 0;
                                                                    I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                                                                    m2bVar.w0(view, I, false);
                                                                }
                                                            }
                                                        }
                                                        tL_starGiftUnique = m2bVar.A2;
                                                        break;
                                                    }
                                                    z5 = false;
                                                    if (z5) {
                                                    }
                                                }
                                                z4 = false;
                                                I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                                                I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                                                I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                                                I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                                                I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                                                I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                                                I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                                                I.t = false;
                                                I.q0 = true;
                                                I.s = (short) 0;
                                                I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                                                m2bVar.w0(view, I, false);
                                            }
                                        }
                                        z3 = false;
                                        I.l(R.drawable.msg_colors, fg6.M0(2131749360, null), new yya(m2bVar, (byte) 29), z3);
                                        if (m2bVar.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift22 = m2bVar.w2;
                                        I.l((savedStarGift22 != null || savedStarGift22.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fg6.M0((savedStarGift22 != null || savedStarGift22.unsaved) ? 2131749919 : 2131750140, null), new yya(m2bVar, (byte) 12), z8);
                                        if (m2bVar.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                                        I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                                        I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                                        I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                                        I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                                        m2bVar.w0(view, I, false);
                                    }
                                }
                                z2 = false;
                                I.l(R.drawable.input_suggest_paid_24, fg6.M0(2131749625, null), new yya(m2bVar, (byte) 28), z2);
                                v1 = m2bVar.v1();
                                if (v1 != null) {
                                    n = ai3.n(v1.owner_id);
                                    long n32 = ai3.n(v1.host_id);
                                    if (n > j) {
                                        z3 = true;
                                        I.l(R.drawable.msg_colors, fg6.M0(2131749360, null), new yya(m2bVar, (byte) 29), z3);
                                        if (m2bVar.W2 != null) {
                                        }
                                        TL_stars.SavedStarGift savedStarGift222 = m2bVar.w2;
                                        I.l((savedStarGift222 != null || savedStarGift222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fg6.M0((savedStarGift222 != null || savedStarGift222.unsaved) ? 2131749919 : 2131750140, null), new yya(m2bVar, (byte) 12), z8);
                                        if (m2bVar.W2 == null) {
                                        }
                                        z4 = false;
                                        I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                                        I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                                        I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                                        I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                                        I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                                        I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                                        I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                                        I.t = false;
                                        I.q0 = true;
                                        I.s = (short) 0;
                                        I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                                        m2bVar.w0(view, I, false);
                                    }
                                    z3 = true;
                                    I.l(R.drawable.msg_colors, fg6.M0(2131749360, null), new yya(m2bVar, (byte) 29), z3);
                                    if (m2bVar.W2 != null) {
                                    }
                                    TL_stars.SavedStarGift savedStarGift2222 = m2bVar.w2;
                                    I.l((savedStarGift2222 != null || savedStarGift2222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fg6.M0((savedStarGift2222 != null || savedStarGift2222.unsaved) ? 2131749919 : 2131750140, null), new yya(m2bVar, (byte) 12), z8);
                                    if (m2bVar.W2 == null) {
                                    }
                                    z4 = false;
                                    I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                                    I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                                    I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                                    I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                                    I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                                    I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                                    I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                                    I.t = false;
                                    I.q0 = true;
                                    I.s = (short) 0;
                                    I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                                    m2bVar.w0(view, I, false);
                                }
                                z3 = false;
                                I.l(R.drawable.msg_colors, fg6.M0(2131749360, null), new yya(m2bVar, (byte) 29), z3);
                                if (m2bVar.W2 != null) {
                                }
                                TL_stars.SavedStarGift savedStarGift22222 = m2bVar.w2;
                                I.l((savedStarGift22222 != null || savedStarGift22222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fg6.M0((savedStarGift22222 != null || savedStarGift22222.unsaved) ? 2131749919 : 2131750140, null), new yya(m2bVar, (byte) 12), z8);
                                if (m2bVar.W2 == null) {
                                }
                                z4 = false;
                                I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                                I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                                I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                                I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                                I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                                I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                                I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                                I.t = false;
                                I.q0 = true;
                                I.s = (short) 0;
                                I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                                m2bVar.w0(view, I, false);
                            }
                        }
                    }
                    objArr = true;
                    HashMap hashMap3 = jz7.a;
                    if (v14 != null) {
                        n2 = ai3.n(v14.owner_id);
                        if (n2 != j) {
                        }
                        z = true;
                        I.l(R.drawable.input_suggest_paid_24, fg6.M0(2131749625, null), new yya(m2bVar, (byte) 27), z);
                        if (m2bVar.Z2 == null) {
                        }
                        z2 = false;
                        I.l(R.drawable.input_suggest_paid_24, fg6.M0(2131749625, null), new yya(m2bVar, (byte) 28), z2);
                        v1 = m2bVar.v1();
                        if (v1 != null) {
                        }
                        z3 = false;
                        I.l(R.drawable.msg_colors, fg6.M0(2131749360, null), new yya(m2bVar, (byte) 29), z3);
                        if (m2bVar.W2 != null) {
                        }
                        TL_stars.SavedStarGift savedStarGift222222 = m2bVar.w2;
                        I.l((savedStarGift222222 != null || savedStarGift222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fg6.M0((savedStarGift222222 != null || savedStarGift222222.unsaved) ? 2131749919 : 2131750140, null), new yya(m2bVar, (byte) 12), z8);
                        if (m2bVar.W2 == null) {
                        }
                        z4 = false;
                        I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                        I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                        I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                        I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                        I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                        I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                        I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                        I.t = false;
                        I.q0 = true;
                        I.s = (short) 0;
                        I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                        m2bVar.w0(view, I, false);
                    }
                } else {
                    j = 0;
                }
                z = false;
                I.l(R.drawable.input_suggest_paid_24, fg6.M0(2131749625, null), new yya(m2bVar, (byte) 27), z);
                if (m2bVar.Z2 == null) {
                }
                z2 = false;
                I.l(R.drawable.input_suggest_paid_24, fg6.M0(2131749625, null), new yya(m2bVar, (byte) 28), z2);
                v1 = m2bVar.v1();
                if (v1 != null) {
                }
                z3 = false;
                I.l(R.drawable.msg_colors, fg6.M0(2131749360, null), new yya(m2bVar, (byte) 29), z3);
                if (m2bVar.W2 != null) {
                }
                TL_stars.SavedStarGift savedStarGift2222222 = m2bVar.w2;
                I.l((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? R.drawable.menu_show_on_profile : R.drawable.menu_hide_from_profile, fg6.M0((savedStarGift2222222 != null || savedStarGift2222222.unsaved) ? 2131749919 : 2131750140, null), new yya(m2bVar, (byte) 12), z8);
                if (m2bVar.W2 == null) {
                }
                z4 = false;
                I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new i0b(m2bVar, objArr3 == true ? 1 : 0), z4);
                I.l(R.drawable.menu_transfer, fg6.M0(2131749857, null), new yya(m2bVar, (byte) 18), m2bVar.W2 == null || (m2bVar.Z2 == null && (m2bVar.s2(v13) || m2bVar.C1(v13))));
                I.l(R.drawable.menu_feature_paid, fg6.M0(2131749479, null), new yya(m2bVar, (byte) 19), (m2bVar.c1() || wz7.o(v13)) ? false : true);
                I.l(R.drawable.menu_edit_price, fg6.M0(2131750216, null), new yya(m2bVar, (byte) 20), !m2bVar.c1() && wz7.o(v13));
                I.l(R.drawable.msg_delete, fg6.M0(2131750386, null), new yya(m2bVar, (byte) 21), !m2bVar.c1() && wz7.o(v13));
                I.l(R.drawable.msg_view_file, fg6.M0(2131749785, null), new yya(m2bVar, (byte) 22), (m2bVar.w2 == null || m2bVar.l1() == j) ? false : true);
                I.m(R.drawable.msg_delete, new yya(m2bVar, (byte) 23), fg6.M0(2131750170, null), m2bVar.b1(), true);
                I.t = false;
                I.q0 = true;
                I.s = (short) 0;
                I.d0(r3[0] + m2bVar.s0, -ul.M(2.0f));
                m2bVar.w0(view, I, false);
                break;
            case 23:
                m2bVar.O1(true);
                break;
            case 24:
                if (!m2bVar.r2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (m2bVar.W2 != null || !m2bVar.s2(m2bVar.v1())) {
                            m2bVar.V1();
                            break;
                        } else {
                            m2bVar.a2();
                            break;
                        }
                    } else {
                        m2bVar.d1();
                        break;
                    }
                }
                break;
            case 25:
                m2bVar.N1();
                break;
            case 26:
                m2bVar.I1();
                break;
            case 27:
                TL_stars.TL_starGiftUnique v16 = m2bVar.v1();
                if (wz7.z(v16)) {
                    if (!m2bVar.c1()) {
                        wz7.u(m2bVar.getContext(), m2bVar.a, m2bVar.H0, m2bVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(v16.fixed_sale));
                        break;
                    } else if (!wz7.o(v16)) {
                        m2bVar.R1();
                        break;
                    } else {
                        m2bVar.S1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    m2bVar.d1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique v17 = m2bVar.v1();
                    if (v17 != null) {
                        if (v17.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                            alertDialog$Builder.a.S = fg6.a0(null, null, 2131749825, m2bVar.n1());
                            alertDialog$Builder.a.U = fg6.M0(2131749826, null);
                            alertDialog$Builder.j(fg6.M0(2131750386, null), new j0b(m2bVar, v17, objArr5 == true ? 1 : 0));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), new dma((byte) 0));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            k97 k97Var2 = m2bVar.y2;
                            if (k97Var2 != null && (message3 = k97Var2.k) != null) {
                                TLRPC.MessageAction messageAction2 = message3.action;
                                if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(m2bVar.a).getCurrentTime()) {
                                        c7b.j1(m2bVar.getContext(), m2bVar.a, null, new k0b(m2bVar, v17, objArr4 == true ? 1 : 0), m2bVar.H0);
                                        break;
                                    } else {
                                        Context context = m2bVar.getContext();
                                        k97 k97Var3 = m2bVar.y2;
                                        if (k97Var3 != null && (message2 = k97Var3.k) != null) {
                                            TLRPC.MessageAction messageAction3 = message2.action;
                                            if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction3).can_resell_at;
                                                m2bVar.q2(i2 - ConnectionsManager.getInstance(m2bVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift4 = m2bVar.w2;
                                        if (savedStarGift4 != null) {
                                            i2 = savedStarGift4.can_resell_at;
                                        }
                                        m2bVar.q2(i2 - ConnectionsManager.getInstance(m2bVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift5 = m2bVar.w2;
                            i = savedStarGift5 != null ? savedStarGift5.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(m2bVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 28:
                m2bVar.L1();
                break;
            default:
                m2bVar.Y1();
                break;
        }
    }
}
